package com.payment.service.dao;

import com.payment.service.service.InMemoryBank;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

/**
 * UpiDao implementation of PaymentDAO.
 * Marked as @Repository to indicate it's a DAO component.
 */
@Repository("upi")
public class UpiDao implements PaymentDAO {

    @Autowired
    private InMemoryBank bank;

    @Override
    public void acceptPayment(String accountHolderName, Double amountCredited) {
        // UPI payments are credited as-is
        bank.updateBalance(accountHolderName, amountCredited);
        System.out.println("Processing UPI payment for: " + accountHolderName + " Amount: " + amountCredited);
    }

    @Override
    public Double getBalance(String accountHolderName) {
        return bank.getBalance(accountHolderName);
    }
}
