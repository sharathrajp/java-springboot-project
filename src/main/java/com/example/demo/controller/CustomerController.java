package com.example.demo.controller;

import com.example.demo.controller.CustomerNotFoundException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    @GetMapping("/{id}")
    public String getCustomer(@PathVariable Long id) {
        if (id == 10L) {
            throw new CustomerNotFoundException("Customer " + id + " does not exist");
        }

        return "Customer found";
    }
}