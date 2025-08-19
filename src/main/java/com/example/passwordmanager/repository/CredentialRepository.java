package com.example.passwordmanager.repository;

import com.example.passwordmanager.model.Credential;
import com.example.passwordmanager.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CredentialRepository extends JpaRepository<Credential, Long> {
    // gets all the CRUD operations provided by spring boot without
    // having to write SQL queries
    List<Credential> findByUser(User user);
}
