package com.payment.service.dao;

import com.payment.service.service.InMemoryBank;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

/**
 * CashDao implementation of PaymentDAO.
 * Applies an 18% tax/deduction as per requirement.
 */
@Repository("cash")
public class CashDao implements PaymentDAO {

    @Autowired
    private InMemoryBank bank;

    @Override
    public void acceptPayment(String accountHolderName, Double amountCredited) {
        // Apply 18% deduction for Cash payments
        Double netAmount = amountCredited * (1 - 0.18);
        bank.updateBalance(accountHolderName, netAmount);
        System.out.println("Processing Cash payment (18% tax) for: " + accountHolderName + " Net Amount: " + netAmount);
    }

    @Override
    public Double getBalance(String accountHolderName) {
        return bank.getBalance(accountHolderName);
    }
}
