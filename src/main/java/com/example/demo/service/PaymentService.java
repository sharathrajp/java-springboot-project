package com.example.demo.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private static final Logger log = LoggerFactory.getLogger(PaymentService.class);

    public String processPayment(String accountId, double amount) {
        log.info("Processing payment for accountId={} amount={}", accountId, amount);

        // Simulate a business validation failure
        if (amount <= 0) {
            log.warn("Rejected payment because amount was invalid. accountId={} amount={}", accountId, amount);
            throw new IllegalArgumentException("Amount must be greater than zero");
        }

        // Simulate a downstream failure
        if ("FAIL-001".equals(accountId)) {
            RuntimeException ex = new RuntimeException("Payment gateway timeout");
            log.error("External payment gateway failed for accountId={}", accountId, ex);
            throw ex;
        }

        log.info("Payment processed successfully for accountId={}", accountId);
        return "PAYMENT_OK";
    }
}