package com.example.RedBusSpringBootProject.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.RedBusSpringBootProject.entity.User;
import com.example.RedBusSpringBootProject.service.AuthService;

@RestController
public class AuthController {
    
    @Autowired
    private AuthService auth;

    // 1 . register new User
    @PostMapping("/registerUser")
    public String register(@RequestBody User user){
        return auth.registerUser(user);
    }
    // http://localhost:8080/registerUser


    // ✅ REGISTER USER
    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody User user) {
        String response = auth.registerUser(user);
        return ResponseEntity.ok(response);
    }


    // 2 . login
    @PostMapping("/login")
    public String login(@RequestBody User user){
        return auth.login(user);
    }
    // http://localhost:8080/login

}
