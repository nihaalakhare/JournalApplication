package com.trust.journalapplication.controllers;

import com.trust.journalapplication.cache.AppCache;
import com.trust.journalapplication.entities.JournalEntry;
import com.trust.journalapplication.entities.User;
import com.trust.journalapplication.services.JournalEntryService;
import com.trust.journalapplication.services.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@Tag(name = "Admin Access", description = "Get All user and journals with their sentiments")
public class AdminController {

    @Autowired
    private UserService userService;

    @Autowired
    private JournalEntryService journalEntryService;

    @Autowired
    private AppCache appCache;

    @GetMapping("/all-users")
    @Operation(summary = "Get All users")
    public ResponseEntity<?> getallUsers() {
        List<User> users = userService.getAllUsers();

        if (!users.isEmpty() && users != null) {
            return new ResponseEntity<>(users, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }


    @GetMapping("/all-journals")
    @Operation(summary = "Get All Journals")
    public ResponseEntity<?> getAllJournalEntries() {
        List<JournalEntry> journalEntries = journalEntryService.getAllJournalEntries();

        if (!journalEntries.isEmpty() && journalEntries != null) {
            return new ResponseEntity<>(journalEntries, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PostMapping("/create-admin")
    @Operation(summary = "Create Admin")
    public ResponseEntity<User> createJournalEntry(@RequestBody User user) {
        try {
            userService.saveNewAdmin(user);
            return new ResponseEntity<>(user, HttpStatus.CREATED);
        }catch (Exception ex) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/clear-cache")
    @Operation(summary = "Clear Cache")
    public ResponseEntity<?> clearCache() {
        appCache.init();
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping("/sentiments")
    @Operation(summary = "Get List of Users whom Subsribed to Sentiments")
    public ResponseEntity<?> getSentimentData() {
        List<User> users = userService.findUserforSentiment();
        if (!users.isEmpty() && users != null) {
            return new ResponseEntity<>(users, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
