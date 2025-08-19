package com.example.passwordmanager.model;

import jakarta.persistence.*;

@Entity
public class Credential {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String site;
    private String siteUsername;
    private String sitePassword;

    @ManyToOne
    @JoinColumn(name = "user_id")

    private User user; // for linking credential to user

    public Credential(){}

    public Credential(String site, String siteUsername, String sitePassword){
        this.site = site;
        this.sitePassword = sitePassword;
        this.siteUsername = siteUsername;
    }

    // Getters and Setters
    // ...


    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getSite(){
        return this.site;
    }
}
