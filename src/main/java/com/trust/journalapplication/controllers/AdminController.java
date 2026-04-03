package com.trust.journalapplication.controllers;

import com.trust.journalapplication.entities.JournalEntry;
import com.trust.journalapplication.entities.User;
import com.trust.journalapplication.services.JournalEntryService;
import com.trust.journalapplication.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UserService userService;

    @Autowired
    private JournalEntryService journalEntryService;

    @GetMapping("/all-users")
    public ResponseEntity<?> getallUsers() {
        List<User> users = userService.getAllUsers();

        if (!users.isEmpty() && users != null) {
            return new ResponseEntity<>(users, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }


    @GetMapping("/all-journals")
    public ResponseEntity<?> getAllJournalEntries() {
        List<JournalEntry> journalEntries = journalEntryService.getAllJournalEntries();

        if (!journalEntries.isEmpty() && journalEntries != null) {
            return new ResponseEntity<>(journalEntries, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PostMapping("/create-admin")
    public ResponseEntity<User> createJournalEntry(@RequestBody User user) {
        try {
            userService.saveNewAdmin(user);
            return new ResponseEntity<>(user, HttpStatus.CREATED);
        }catch (Exception ex) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
}
