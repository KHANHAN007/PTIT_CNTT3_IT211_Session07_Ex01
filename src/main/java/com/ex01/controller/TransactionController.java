package com.ex01.controller;

import com.ex01.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/transactions")
public class TransactionController {
    @Autowired
    private TransactionService transactionService;

    @PostMapping("/payment")
    public String processPayment(@RequestParam String accountNumber, @RequestParam double amount) {
        boolean result = transactionService.processPayment(accountNumber, amount);
        if (result) {
            return "Payment of $" + amount + " for account " + accountNumber + " processed successfully.";
        }
        return "Failed to process payment for account " + accountNumber;
    }
}
