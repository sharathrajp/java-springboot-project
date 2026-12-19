package com.example.demo.service;

import org.springframework.stereotype.Service;

// Marks this class as a service component managed by Spring
@Service
public class GreetingService {

    public String buildMessage(String name) {
        if (name == null || name.isBlank()) {
            return "Hello, Guest!";
        }
        return "Hello, " + name + "!";
    }

    public String callSample(){
        return "sharath";
    }
}