package com.example.demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/books")
public class BookController {

    @GetMapping("/{id}")
    public String getBookById(@PathVariable Long id) {
        // Simulate a missing resource
        if (id == 99) {
            throw new BookNotFoundException("Book with id " + id + " was not found");
        }

        return "Clean Code";
    }

    // Local exception handler for this controller only
    @ExceptionHandler(BookNotFoundException.class)
    public ResponseEntity<String> handleBookNotFound(BookNotFoundException ex) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("ERROR: " + ex.getMessage());
    }
}