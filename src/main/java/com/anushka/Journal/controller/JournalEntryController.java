package com.anushka.Journal.controller;

import com.anushka.Journal.entity.JournalEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {

    private Map<Long, JournalEntity> journalEntities = new HashMap<>();

    @GetMapping
    public List<JournalEntity> getAll(){
        return new ArrayList<>(journalEntities.values());
    }

    @PostMapping
    public String createEntity(@RequestBody JournalEntity eachEntity){
        journalEntities.put(eachEntity.getId(), eachEntity);
        return "Entity added successfully!";
    }

    @GetMapping("/id/{myId}")
    public JournalEntity getJournalById(@PathVariable Long myId){
        return journalEntities.get(myId);
    }

    @DeleteMapping("/id/{myId}")
    public JournalEntity deleteJournalById(@PathVariable Long myId){
        return journalEntities.remove(myId);
    }

    @PutMapping("/id/{id}")
    public JournalEntity updateJournalById(@PathVariable Long id, @RequestBody JournalEntity entity){
        return journalEntities.put(id, entity);
    }
}
