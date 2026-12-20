package com.example.demo.service;

import com.example.demo.dto.ExternalPost;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class ExternalApiService {

    private final RestClient restClient;

    public ExternalApiService(RestClient restClient) {
        this.restClient = restClient;
    }

    public ExternalPost fetchPost(Long id) {
        String url = "https://jsonplaceholder.typicode.com/posts/" + id;
        return restClient.get().uri(url).retrieve().body(ExternalPost.class);
    }
}