package com.example.demo.controller;

import com.example.demo.dto.UserRegistrationRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @PostMapping("/register")
    public String register(@Valid @RequestBody UserRegistrationRequest request) {
        return "User registered successfully";
    }
}