package com.example.demo.controller;

import com.example.demo.dto.ExternalPost;
import com.example.demo.service.ExternalWebClientService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/webclient")
public class ExternalWebClientController {

    private final ExternalWebClientService externalWebClientService;

    public ExternalWebClientController(ExternalWebClientService externalWebClientService) {
        this.externalWebClientService = externalWebClientService;
    }

    @GetMapping("/posts/{id}")
    public Mono<ExternalPost> getPost(@PathVariable Long id) {
        return externalWebClientService.fetchPost(id);
    }
}