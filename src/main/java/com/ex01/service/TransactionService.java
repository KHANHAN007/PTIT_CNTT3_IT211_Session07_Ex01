package com.ex01.service;

import org.springframework.stereotype.Service;

@Service
public class TransactionService {
    public boolean processPayment(String accountNumber, double amount) {
        System.out.println("SERVICE: Processing payment of $" + amount + " for account " + accountNumber);
        try{
            Thread.sleep(150);
        }catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }
        return true;
    }
}
