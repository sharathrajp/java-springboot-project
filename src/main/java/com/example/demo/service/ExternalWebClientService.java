package com.example.demo.service;

import com.example.demo.dto.ExternalPost;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class ExternalWebClientService {

    private final WebClient webClient;

    public ExternalWebClientService(WebClient webClient) {
        this.webClient = webClient;
    }

    public Mono<ExternalPost> fetchPost(Long id) {
        return webClient.get()
                .uri("/posts/{id}", id)
                .retrieve()
                .bodyToMono(ExternalPost.class);
    }
}