package com.example.passwordmanager.controller;

import com.example.passwordmanager.model.User;
import com.example.passwordmanager.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

// This part handles HTTP requests and responses (API)
// API Layer, responds to HTTP requests with JSON data
@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public String registerUser(@RequestBody User user){ // handles the JSON from the request body and converts to
        // user object.
        return userService.registerUser(user);
    }

    @PostMapping("/login")
    public String loginUser(@RequestBody User user){
        return userService.loginUser(user.getUsername(), user.getPassword());
    }
}
