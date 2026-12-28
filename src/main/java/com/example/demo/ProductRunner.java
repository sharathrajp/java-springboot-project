package com.example.demo;

import com.example.demo.entity.Product;
import com.example.demo.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class ProductRunner implements CommandLineRunner {

    private final ProductRepository productRepository;

    public ProductRunner(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... args) {
        // Create and save a new product
        Product product = new Product("Laptop", 799.99);
        Product product1 = new Product("Mouse", 100.99);
        productRepository.save(product);
        productRepository.save(product1);

        // Read all products from the database
        productRepository.findAll().forEach(p ->
                System.out.println(p.getId() + " - " + p.getName() + " - " + p.getPrice())
        );
    }
}