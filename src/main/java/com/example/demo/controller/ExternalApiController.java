package com.example.demo.controller;

import com.example.demo.dto.ExternalPost;
import com.example.demo.service.ExternalApiService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/external")
public class ExternalApiController {

    private final ExternalApiService externalApiService;

    public ExternalApiController(ExternalApiService externalApiService) {
        this.externalApiService = externalApiService;
    }

    @GetMapping("/posts/{id}")
    public ExternalPost getExternalPost(@PathVariable Long id) {
        return externalApiService.fetchPost(id);
    }
}