package com.preparation.demo.domain.model;

public class User {
    private Long id;
    private String username;
    private String password;


    public User(Long id, String username, String password) {
        this.id = id;
        this.username = username;
        this.password = password;
    }


    // Reglas
     public boolean passwordMatches(String pass){return this.password.equals(pass);}

    // getters

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
}
