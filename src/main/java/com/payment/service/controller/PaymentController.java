package com.payment.service.controller;

import com.payment.service.service.PaymentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * PaymentController handles the routing of API requests.
 */
@RestController
@RequestMapping("/payment")
public class PaymentController {

    @Autowired
    private PaymentService service;

    /**
     * Endpoint to accept payments.
     * Expects a JSON body with accountHolderName, amountCredited, and
     * modeOfPayment.
     */
    @PostMapping("/accept")
    public String acceptPayment(@RequestBody Map<String, Object> payload) {
        String name = (String) payload.get("accountHolderName");
        Double amount = Double.valueOf(payload.get("amountCredited").toString());
        String mode = (String) payload.get("modeOfPayment");

        service.processPayment(name, amount, mode);
        return "Payment processed successfully via " + mode;
    }

    /**
     * Endpoint to get the balance for a specific user.
     */
    @GetMapping("/balance/{name}")
    public String getBalance(@PathVariable String name) {
        Double balance = service.checkBalance(name);
        return "Balance for " + name + " is: " + balance;
    }
}
