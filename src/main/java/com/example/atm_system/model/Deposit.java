package com.example.atm_system.model;

public class Deposit extends Transaction {
    public Deposit(BankAccount account, double amount) {
        super(account, amount);
    }

    @Override
    public String executeTransaction() {
        try {
            account.deposit(amount); // ← calls BankAccount.deposit
            return "Deposit successful. New balance: " + account.getBalance();
        } catch (IllegalArgumentException e) {
            return "Error: " + e.getMessage();
        }
    }
}

