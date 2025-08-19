package com.example.passwordmanager.controller;

import com.example.passwordmanager.model.Credential;
import com.example.passwordmanager.service.CredentialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/credentials")
public class CredentialController {

    @Autowired
    private CredentialService credentialService;

    @PostMapping("/save/{userId}")
    public String saveCredential(@PathVariable Long userId, @RequestBody Credential credential) {
        return credentialService.saveCredential(userId, credential);
    }

    @GetMapping("/{userId}")
    public List<Credential> getCredentialsForUser(@PathVariable Long userId) {
        return credentialService.getCredentialsForUser(userId);
    }
}
