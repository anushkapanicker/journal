//package com.anushka.Journal.controller;
//
//import com.anushka.Journal.entry.JournalEntry;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//
//@RestController
//@RequestMapping("/_journal")
//public class JournalEntryController {
//
//    private Map<String, JournalEntry> journalEntities = new HashMap<>();
//
//    @GetMapping
//    public List<JournalEntry> getAll(){
//        return new ArrayList<>(journalEntities.values());
//    }
//
//    @PostMapping
//    public String createEntity(@RequestBody JournalEntry eachEntity){
//        journalEntities.put(eachEntity.getId(), eachEntity);
//        return "Entity added successfully!";
//    }
//
//    @GetMapping("/id/{myId}")
//    public JournalEntry getJournalById(@PathVariable String myId){
//        return journalEntities.get(myId);
//    }
//
//    @DeleteMapping("/id/{myId}")
//    public JournalEntry deleteJournalById(@PathVariable String myId){
//        return journalEntities.remove(myId);
//    }
//
//    @PutMapping("/id/{id}")
//    public JournalEntry updateJournalById(@PathVariable String id, @RequestBody JournalEntry entity){
//        return journalEntities.put(id, entity);
//    }
//}
