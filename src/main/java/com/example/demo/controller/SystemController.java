package com.example.demo.controller;

import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class SystemController {

    private final Environment environment;

    public SystemController(Environment environment) {
        this.environment = environment;
    }

    @GetMapping("/api/system")
    public Map<String, Object> system() {
        return Map.of(
                "appName", environment.getProperty("spring.application.name"),
                "serverPort", environment.getProperty("server.port"),
                "profiles", environment.getActiveProfiles()
        );
    }
}