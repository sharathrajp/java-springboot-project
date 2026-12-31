package com.example.demo.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class InventoryService {

    private static final Logger log = LoggerFactory.getLogger(InventoryService.class);

    public String reserveItem(String sku, int quantity) {
        log.debug("Entering reserveItem with sku={} quantity={}", sku, quantity);

        if (quantity > 10) {
            log.warn("Large reservation request detected sku={} quantity={}", sku, quantity);
        }

        log.info("Inventory reserved for sku={} quantity={}", sku, quantity);
        return "RESERVED";
    }
}