package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @GetMapping("/{id}")
    public Map<String, Object> getOrder(@PathVariable Long id) {
        if (id == 99) {
            throw new IllegalArgumentException("Invalid order id");
        }

        return Map.of(
                "id", id,
                "status", "CREATED",
                "amount", 149.99
        );
    }
}