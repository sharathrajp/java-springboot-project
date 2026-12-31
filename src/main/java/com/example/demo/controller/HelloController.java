package com.example.demo.controller;

import com.example.demo.dto.CreateProductRequest;
import com.example.demo.dto.GreetingResponse;
import com.example.demo.model.Product;
import com.example.demo.service.GreetingService;
import com.example.demo.service.ProductService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.net.URI;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/hellow")
public class HelloController {

    private final Map<Long, Product> productStore = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(0);

    @GetMapping("/greetings")
    public String sayHello(){
        return "Welcome to SpringBoot Session";
    }

    private final GreetingService greetingService;
    private final ProductService productService;

    // Constructor injection is recommended for required dependencies
    public HelloController(GreetingService greetingService, ProductService productService) {
        this.greetingService = greetingService;
        this.productService = productService;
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

    /*private final List<Product> products = List.of(
            new Product(1L, "Laptop", new BigDecimal("999.99")),
            new Product(2L, "Mouse", new BigDecimal("29.99")),
            new Product(3L, "Keyboard", new BigDecimal("79.99"))
    );*/

    @GetMapping
    public List<Product> getAll() {
        return productService.findAll();
    }

    @GetMapping("/{id}")
    public Product getById(@PathVariable Long id) {
        return productService.findById(id);
    }

    @PostMapping
    public ResponseEntity<Product> create(@Valid @RequestBody CreateProductRequest request) {
        Product saved = productService.create(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .location(URI.create("/api/products/" + saved.getId()))
                .body(saved);
    }

    // Create a logger for this class
    private static final Logger log = LoggerFactory.getLogger(HelloController.class);

}
