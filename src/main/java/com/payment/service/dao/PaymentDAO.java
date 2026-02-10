package com.payment.service.dao;

/**
 * PaymentDAO interface for handling payment operations.
 */
public interface PaymentDAO {
    /**
     * Accepts a payment and updates the balance.
     * 
     * @param accountHolderName Name of the account holder
     * @param amountCredited    Amount to be credited
     */
    void acceptPayment(String accountHolderName, Double amountCredited);

    /**
     * Retrieves the current balance for an account.
     * 
     * @param accountHolderName Name of the account holder
     * @return Current balance
     */
    Double getBalance(String accountHolderName);
}
