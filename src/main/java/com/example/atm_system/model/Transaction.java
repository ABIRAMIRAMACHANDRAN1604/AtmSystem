package com.example.atm_system.model;

public abstract class Transaction {
    protected BankAccount account;
    protected double amount;

    public Transaction(BankAccount account, double amount) {
        if (account == null) {
            throw new IllegalArgumentException("Account cannot be null");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        this.account = account;
        this.amount = amount;
    }

    public abstract String executeTransaction();
    
    public BankAccount getAccount() {
        return account;
    }
    
    public double getAmount() {
        return amount;
    }
}