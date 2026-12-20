package com.example.demo.service;

import com.example.demo.dto.CreateProductRequest;
import com.example.demo.model.Product;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

// Service contains business logic
@Service
public class ProductService {

    private final Map<Long, Product> store = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong();

    public Product create(CreateProductRequest request) {
        Long id = idGenerator.incrementAndGet();
        Product product = new Product(id, request.getName(), request.getPrice());
        store.put(id, product);
        return product;
    }

    public Product findById(Long id) {
        Product product = store.get(id);
        if (product == null) {
            throw new NoSuchElementException("Product not found: " + id);
        }
        return product;
    }

    public List<Product> findAll() {
        return new ArrayList<>(store.values());
    }
}