package com.payment.service.service;

import com.payment.service.dao.PaymentDAO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

/**
 * PaymentService handles routing and validation logic.
 * Annotated with @Service for Spring service layer.
 */
@Service
public class PaymentService {

    @Autowired
    @Qualifier("upi")
    private PaymentDAO upiDao;

    @Autowired
    @Qualifier("cash")
    private PaymentDAO cashDao;

    public void processPayment(String name, Double amount, String mode) {
        // Validation logic
        if (amount == null || amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }

        if ("UPI".equalsIgnoreCase(mode)) {
            upiDao.acceptPayment(name, amount);
        } else if ("CASH".equalsIgnoreCase(mode)) {
            cashDao.acceptPayment(name, amount);
        } else {
            throw new IllegalArgumentException("Invalid payment mode: " + mode);
        }
    }

    public Double checkBalance(String name) {
        // Since both DAOs use the same bank, we can use either to fetch the balance
        return upiDao.getBalance(name);
    }
}
