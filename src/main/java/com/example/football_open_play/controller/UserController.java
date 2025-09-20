package com.example.football_open_play.controller;


import com.example.football_open_play.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/users")
@CrossOrigin
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }
@PostMapping("/register")
    public String register(@RequestBody Map<String, String> body) {
        String username = body.get("username");

        if (userService.userExists(username)) {
            return "User already exists. Please try again.";
        } else {
            userService.registerUser(username);
            return "Welcome to Kampilan, " + username + "!";
        }
    }
}
