package com.payment.service.service;

import org.springframework.stereotype.Component;
import java.util.HashMap;
import java.util.Map;

/**
 * InMemoryBank acts as a simple database for storing account balances.
 * Annotated with @Component to be managed by the Spring IoC container.
 */
@Component
public class InMemoryBank {
    // Map to store account holder name and their balance
    private final Map<String, Double> balances = new HashMap<>();

    public void updateBalance(String accountHolderName, Double amount) {
        balances.put(accountHolderName, balances.getOrDefault(accountHolderName, 0.0) + amount);
    }

    public Double getBalance(String accountHolderName) {
        return balances.getOrDefault(accountHolderName, 0.0);
    }
}