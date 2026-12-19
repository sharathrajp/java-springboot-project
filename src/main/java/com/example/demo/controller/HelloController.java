package com.example.demo.controller;

import com.example.demo.dto.GreetingResponse;
import com.example.demo.service.GreetingService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/greetings")
    public String sayHello(){
        return "Welcome to SpringBoot Session";
    }

    private final GreetingService greetingService;

    // Constructor injection is recommended for required dependencies
    public HelloController(GreetingService greetingService) {
        this.greetingService = greetingService;
    }

    @GetMapping("/api/greet")
    public GreetingResponse greet(@RequestParam(required = false) String name) {
        String message = greetingService.buildMessage(name);
        return new GreetingResponse(message, "greeting-service");
    }

    @GetMapping("/sample")
    public GreetingResponse sample(){
        String message=greetingService.callSample();
        return new GreetingResponse(message,"dummy service");
    }
}
