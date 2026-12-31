package com.example.demo.controller;

import com.example.demo.service.InventoryService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @PostMapping("/reserve")
    public Map<String, String> reserve(@RequestParam String sku, @RequestParam int quantity) {
        String result = inventoryService.reserveItem(sku, quantity);
        return Map.of("status", result);
    }
}