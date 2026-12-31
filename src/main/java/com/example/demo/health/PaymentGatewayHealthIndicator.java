package com.example.demo.health;

import org.springframework.boot.health.contributor.Health;
import org.springframework.boot.health.contributor.HealthIndicator;
import org.springframework.stereotype.Component;

@Component
public class PaymentGatewayHealthIndicator implements HealthIndicator {

    @Override
    public Health health() {
        // In a real app, this might call a dependency or perform a lightweight ping
        boolean gatewayAvailable = checkGateway();

        if (gatewayAvailable) {
            return Health.up()
                    .withDetail("service", "payment-gateway")
                    .withDetail("message", "Gateway is reachable")
                    .build();
        }

        return Health.down()
                .withDetail("service", "payment-gateway")
                .withDetail("message", "Gateway is not reachable")
                .build();
    }

    private boolean checkGateway() {
        // Simulate dependency status
        return true;
    }
}