package com.trust.journalapplication.schedulers;

import com.trust.journalapplication.cache.AppCache;
import com.trust.journalapplication.entities.JournalEntry;
import com.trust.journalapplication.entities.User;
import com.trust.journalapplication.enums.Sentiment;
import com.trust.journalapplication.model.SentimentData;
import com.trust.journalapplication.repositories.UserImplRepository;
import com.trust.journalapplication.repositories.UserRepository;
import com.trust.journalapplication.services.EmailService;
import com.trust.journalapplication.services.SentimentAnalysisService;
import com.trust.journalapplication.services.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@Component
public class UserScheduler {

    @Autowired
    private UserService userService;

    @Autowired
    private EmailService emailService;

    @Autowired
    private SentimentAnalysisService sentimentAnalysisService;

    @Autowired
    private AppCache appCache;

    @Autowired
    private KafkaTemplate<String, SentimentData> kafkaTemplate;

//    @Scheduled(cron = "0 0 9 * * SUN")
    @Scheduled(cron = "0 * * * * *")
    public void fetchUsersAndSendMail() {
        try {
            List<User> users = userService.findUserforSentiment();

            for (User user : users) {
                try {
                    List<JournalEntry> journalEntries = user.getJournalEntries();

                    if (journalEntries == null || journalEntries.isEmpty()) {
                        log.info("No journal entries for user: {}, skipping.", user.getUsername() + "Updateddate:", user.getUpdatedAt());
                        continue;
                    }

                    List<Sentiment> sentiments = journalEntries.stream()
                            .filter(x -> x.getUpdatedAt() != null &&
                                    x.getUpdatedAt().isAfter(LocalDateTime.now().minus(7, ChronoUnit.DAYS)))
                            .map(x -> x.getSentiment())
                            .filter(s -> s != null)   // skip null sentiments directly in stream
                            .collect(Collectors.toList());

                    if (sentiments.isEmpty()) {
                        log.info("No sentiment data for user: {}, skipping email.", user.getUsername() + "Updateddate:", user.getUpdatedAt() );
                        continue;
                    }

                    Map<Sentiment, Integer> sentimentCounts = new HashMap<>();
                    for (Sentiment s : sentiments) {
                        sentimentCounts.put(s, sentimentCounts.getOrDefault(s, 0) + 1);
                    }

                    Sentiment mostFrequentSentiment = null;
                    int maxCount = 0;
                    for (Map.Entry<Sentiment, Integer> entry : sentimentCounts.entrySet()) {
                        if (entry.getValue() > maxCount) {
                            maxCount = entry.getValue();
                            mostFrequentSentiment = entry.getKey();
                        }
                    }

                    // Fixed: was == null before (wrong), now != null (correct)
                    if (mostFrequentSentiment != null) {
                        SentimentData sentimentData = SentimentData.builder().email(user.getEmail()).sentiment("Sentiment Analysis for Last 7 Days" + mostFrequentSentiment).build();
                        try{
                            kafkaTemplate.send("weekly_sentiments", sentimentData.getEmail(), sentimentData);
                        }catch (Exception e){
                            emailService.sendEmail(sentimentData.getEmail(), "Sentiment for previous week", sentimentData.getSentiment());
                        }
                        log.info("Email sent to user: {}", user.getUsername());
                    } else {
                        log.info("Could not determine sentiment for user: {}, skipping.", user.getUsername());
                    }

                } catch (Exception e) {
                    // One user failing won't stop others from getting their email
                    log.error("Error processing user: {}, Error: {}", user.getUsername(), e.getMessage(), e);
                }
            }

        } catch (Exception e) {
            // Catches top-level failures (e.g., DB down, userService fails)
            log.error("Failed to fetch users for sentiment email job: {}", e.getMessage(), e);
        }
    }



    @Scheduled(cron = "0 */1 * * * *")
    public void clearAppCache(){
        appCache.init();
    }
}
