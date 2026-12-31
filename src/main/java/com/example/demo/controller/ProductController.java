package com.example.demo.controller;

import com.example.demo.exception.ProductNotFoundException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @GetMapping("/{id}")
    public String getProduct(@PathVariable Long id) {
        if (id == 404L) {
            throw new ProductNotFoundException("Product with id " + id + " was not found");
        }
        return "Laptop";
    }
}