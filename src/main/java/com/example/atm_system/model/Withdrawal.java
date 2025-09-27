package com.example.atm_system.model;

public class Withdrawal extends Transaction {
    public Withdrawal(BankAccount account, double amount) {
        super(account, amount);
    }

    @Override
    public String executeTransaction() {
        try {
            account.withdraw(amount);
            return "Withdrawal successful. New balance: " + account.getBalance();
        } catch (IllegalArgumentException e) {
            return "Error: " + e.getMessage();
        }
    }
}
