package com.anushka.Journal.controller;

import com.anushka.Journal.entity.Users;
import com.anushka.Journal.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/public")
public class PublicController {

    @Autowired
    private UserService userService;

    @GetMapping("/health-check")
    public String healthCheck(){

        return "ok";
    }

    @PostMapping("/create-user")
    public String createUser(@RequestBody Users user){
        userService.saveNewEntry(user);
        return "User saved successfully!";
    }
}
