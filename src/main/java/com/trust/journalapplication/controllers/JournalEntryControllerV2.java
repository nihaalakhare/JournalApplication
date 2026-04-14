package com.trust.journalapplication.controllers;

import com.trust.journalapplication.entities.JournalEntry;
import io.swagger.v3.oas.annotations.Hidden;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Hidden
@RestController
@RequestMapping("/_journal")
public class JournalEntryControllerV2 {


    public Map<String, JournalEntry> journalEntries = new HashMap<>();

    @GetMapping("/getallentries")
    public List<JournalEntry> getJournalEntries() {
        return  new ArrayList<JournalEntry>(journalEntries.values());
    }

    @GetMapping("/id/{myId}")
    public JournalEntry getJournalEntry(@PathVariable String myId) {
        return journalEntries.get(myId);
    }


    @PostMapping("/post")
    public boolean createJournalEntry(@RequestBody JournalEntry journalEntry) {
        journalEntries.put(journalEntry.getId(), journalEntry);
        return true;
    }

    @DeleteMapping("/id/{myId}")
    public boolean deleteJournalEntry(@PathVariable String myId) {
        journalEntries.remove(myId);
        return true;
    }

    @PutMapping("/id/{myId}")
    public JournalEntry updateJournalEntry(@PathVariable String myId, @RequestBody JournalEntry journalEntry) {
       return journalEntries.put(myId, journalEntry);
    }
}
