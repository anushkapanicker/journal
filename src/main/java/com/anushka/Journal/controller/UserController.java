package com.anushka.Journal.controller;

import com.anushka.Journal.entity.JournalEntry;
import com.anushka.Journal.entity.Users;
import com.anushka.Journal.service.JournalEntryService;
import com.anushka.Journal.service.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping
    public List<Users> getAllUsers(){
        return userService.getAll();
    }

//    @GetMapping("/id/{id}")
//    public Optional<Users> getUserById(ObjectId id){
//        return userService.findById(id);
//    }

    @PostMapping
    public String createUser(@RequestBody Users user){
        userService.saveEntry(user);
        return "User saved successfully!";
    }

    @PutMapping("/{username}")
    public ResponseEntity<?> updateUser(@RequestBody Users user, @PathVariable String username){
        Users oldUser = userService.findByUsername(username);
        if(oldUser != null){
            oldUser.setUsername(user.getUsername());
            oldUser.setPassword(user.getPassword());
            userService.saveEntry(user);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }


    @DeleteMapping("/id/{id}")
    public String deleteUser(@PathVariable ObjectId id){
        userService.deleteById(id);
        return "User deleted Successfully!";
    }
}
