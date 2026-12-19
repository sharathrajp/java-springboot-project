package com.example.demo.dto;


// A Java record is concise and ideal for immutable response DTOs
public record GreetingResponse(String message, String application) { }

