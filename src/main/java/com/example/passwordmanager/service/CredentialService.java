package com.example.passwordmanager.service;

import com.example.passwordmanager.model.Credential;
import com.example.passwordmanager.model.User;
import com.example.passwordmanager.repository.CredentialRepository;
import com.example.passwordmanager.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CredentialService {

    @Autowired
    private CredentialRepository credentialRepository;

    @Autowired
    private UserRepository userRepository;

    public String saveCredential(Long userId, Credential credential){
        User user = userRepository.findById(userId).orElse(null);
        if (user == null){
            return "User not found";
        }
        credential.setUser(user);
        credentialRepository.save(credential);
        return "Credential " + credential.getSite() + " saved successfully.";
    }

    public List<Credential> getCredentialsForUser(Long userId){
        User user = userRepository.findById(userId).orElse(null);
        if (user == null){
            return null;
        }
        return credentialRepository.findByUser(user);
    }
}
