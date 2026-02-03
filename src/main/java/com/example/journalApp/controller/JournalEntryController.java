package com.example.journalApp.controller;

import com.example.journalApp.entity.JournalEntry;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {

    private Map<Long, JournalEntry> journalEntries = new HashMap<>();

    @GetMapping
    public List<JournalEntry> getAll() {   // localhost:8080/journal GET
        return new ArrayList<>(journalEntries.values());
    }

    @PostMapping
    public boolean createEntry(@RequestBody JournalEntry myEntry) {  // localhost:8080/journal POST(CREATE)

        journalEntries.put(myEntry.getId(),myEntry);
        return true;
    }
    @GetMapping("/id/{id}") //READ
    public JournalEntry getJournalEntryBYId(@PathVariable long id){
        return journalEntries.get(id);
    }

    @DeleteMapping("/id/{id}")
    public JournalEntry deleteMyEntry(@PathVariable long id){
        return journalEntries.remove(id);
    }

    @PutMapping("id/{id}") //UPDATE
    public JournalEntry updateJournalEntry(@PathVariable long id ,@RequestBody JournalEntry myEntry){
        return journalEntries.put(id,myEntry);
    }




}
