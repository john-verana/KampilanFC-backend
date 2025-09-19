package com.example.football_open_play.service;


import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;


@Service
public class UserService {

    private final Set<String> users = new HashSet<>();

    public boolean userExists(String username) {
        if (username == null) return false;
        String normalized = username.trim().toLowerCase();
        return users.contains(normalized);
    }

    public boolean registerUser(String username) {
        if (username == null) return false;
        String normalized = username.trim().toLowerCase();
        return users.add(normalized);
    }
}
