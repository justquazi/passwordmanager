package com.example.passwordmanager.service;

import com.example.passwordmanager.model.User;
import com.example.passwordmanager.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

// Contains the business logic like validation and decisions
@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public String registerUser(User user){
        if (userRepository.findByUsername(user.getUsername()) != null){
            return "Username already exists!";
        }

        userRepository.save(user);
        return "User registered successfully!";
    }

    public String loginUser(String username, String password){
        User existingUser = userRepository.findByUsername(username);
        if (existingUser == null){
            return "User " + username + " does not exist.";
        }

        if (!existingUser.getPassword().equals(password)){
            return "Password is incorrect!";
        }
        return "Login Successful!";
    }
}
