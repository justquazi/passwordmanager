package com.example.passwordmanager.model;

//import jakarta.persistence.Entity;
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.GenerationType;
//import jakarta.persistence.Id;

import jakarta.persistence.*;

// database table creation
@Entity //  tells springboot to make a table in the database for this class
@Table(name = "app_user") // had to change it because it tweaked out
// naming the table 'user' caused recognition issues within H2 Database
// had to rename table to fix

public class User {
    @Id // primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // automatically create unique IDs

    // example of db table
    // ID       USER        PW
    // 1        test        123


    private Long id;

    private String username;
    private String password;

    public User() {}

    public User (String username, String password) {
        this.username = username;
        this.password = password;
    }

    // getters and setters

    public Long getId(){
        return id;
    }

    public String getUsername(){
        return username;
    }

    public String getPassword(){
        return password;
    }

    public void setPassword(String password){
        this.password = password;
    }

}
