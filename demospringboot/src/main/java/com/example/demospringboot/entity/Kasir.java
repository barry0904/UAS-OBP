package com.example.demospringboot.entity;

import jakarta.persistence.*;

@Entity
public class Kasir {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String password;

    public Kasir() {}

    public Kasir(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public boolean login(String u, String p) {
        return this.username.equals(u) && this.password.equals(p);
    }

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
