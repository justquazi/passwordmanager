package com.example.passwordmanager.repository;


import com.example.passwordmanager.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// talks to the database; saving, finding deleting users
// CRUD operations
public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username); // checking if username already exists
    // the extension gives us all the basic database operations. which is how I am able to use them
    // in the rest of my program (Class Inheritence)
}
