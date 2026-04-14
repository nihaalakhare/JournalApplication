package com.trust.journalapplication.controllers;

import com.trust.journalapplication.entities.JournalEntry;
import com.trust.journalapplication.entities.User;
import com.trust.journalapplication.services.JournalEntryService;
import com.trust.journalapplication.services.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/journal")
@Tag(name = "Journal API's", description = "CRUD")
public class JournalEntryController {

    @Autowired
    private JournalEntryService journalEntryService;

    @Autowired
    private UserService userService;


    @GetMapping("/getjournals")
    @Operation(summary = "Get All Journals of User")
    public ResponseEntity<?> getAllJournalEntriesofUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username =  authentication.getName();
        User user = userService.findUserByUsername(username);
        List<JournalEntry> journalEntries = user.getJournalEntries();
        if (!journalEntries.isEmpty() && journalEntries != null) {
            return new ResponseEntity<>(journalEntries, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/{journal_id}")
    @Operation(summary = "Get Journal of User by Journal Id")
    public ResponseEntity<JournalEntry> getJournalOfUserById(@PathVariable String journal_id) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username =  authentication.getName();
        User user = userService.findUserByUsername(username);
        List<JournalEntry> collect = user.getJournalEntries().stream().filter(x -> x.getId().equals(journal_id)).collect(Collectors.toList());
        if (!collect.isEmpty()) {
            Optional<JournalEntry> journalEntry = Optional.ofNullable(journalEntryService.getJournalEntryById(journal_id));
            if (journalEntry.isPresent()) {
                return new ResponseEntity<>(journalEntry.get(), HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }


    @PostMapping("/post")
    @Operation(summary = "Create Journal Entry of User")
    public ResponseEntity<JournalEntry> createJournalEntry(@RequestBody JournalEntry journalEntry) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String username =  authentication.getName();
            journalEntryService.savejournalofUser(journalEntry, username);
            return new ResponseEntity<>(journalEntry, HttpStatus.OK);
        }catch (Exception ex) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/{journal_id}")
    @Operation(summary = "Delete Journal of User")
    public ResponseEntity<?> deleteJournalEntry(@PathVariable String journal_id) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username =  authentication.getName();
        User user = userService.findUserByUsername(username);
        List<JournalEntry> collect = user.getJournalEntries().stream().filter(x -> x.getId().equals(journal_id)).collect(Collectors.toList());
        if (!collect.isEmpty()) {
            boolean deleted = journalEntryService.deleteJournalEntry(journal_id);
            if (deleted) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
        }
         return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PutMapping("/update-journal/{journal_id}")
    @Operation(summary = "Update Journal of USer")
    public ResponseEntity<?> updateJournalEntry(
            @PathVariable String journal_id,
            @RequestBody JournalEntry newEntry) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username =  authentication.getName();
        User user = userService.findUserByUsername(username);
        List<JournalEntry> collect = user.getJournalEntries().stream().filter(x -> x.getId().equals(journal_id)).collect(Collectors.toList());
        if (!collect.isEmpty()) {
            Optional<JournalEntry> journalEntry = Optional.ofNullable(journalEntryService.getJournalEntryById(journal_id));
            if (journalEntry.isPresent()) {
                JournalEntry existingEntry = journalEntry.get();
                existingEntry.setTitle(newEntry.getTitle() != null && !newEntry.getTitle().equals("")? newEntry.getTitle() : existingEntry.getTitle());
                existingEntry.setContent(newEntry.getContent() != null && !newEntry.getContent().equals("") ? newEntry.getContent() : existingEntry.getContent());
                journalEntryService.savejournal(existingEntry);
                return new ResponseEntity<>(existingEntry, HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
