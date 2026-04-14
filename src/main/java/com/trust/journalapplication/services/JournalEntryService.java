package com.trust.journalapplication.services;

import com.trust.journalapplication.entities.JournalEntry;
import com.trust.journalapplication.entities.User;
import com.trust.journalapplication.repositories.JournalEntryRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JournalEntryService {

    @Autowired
    private JournalEntryRepository journalEntryRepository;

    @Autowired
    private UserService userService;

    public void savejournal(JournalEntry journalEntry) {
        journalEntryRepository.save(journalEntry);
    }

@Transactional
    public void savejournalofUser(JournalEntry journalEntry,  String username) {
        try {
            User user =  userService.findUserByUsername(username);
            journalEntry.setUser(user);
            JournalEntry saved = journalEntryRepository.save(journalEntry);
            user.getJournalEntries().add(saved);
            userService.save(user);
        }catch(Exception e) {
            throw new  RuntimeException("Error while saving journal entry",e);
        }
    }

    public JournalEntry getJournalEntryById(String id) {
        return journalEntryRepository.findById(id).orElse(null);
    }

    public List<JournalEntry> getAllJournalEntries() {
        return journalEntryRepository.findAll();
    }

    public boolean deleteJournalEntry(String id) {
        if (journalEntryRepository.existsById(id)) {
            journalEntryRepository.deleteById(id);
            return true;
        }
        return false;
    }

}
