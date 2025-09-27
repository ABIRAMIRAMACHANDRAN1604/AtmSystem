package com.example.atm_system.model;

public class TransactionResult {
    private boolean success;
    private String message;
    private double newBalance;

    // Constructor
    public TransactionResult(boolean success, String message, double newBalance) {
        this.success = success;
        this.message = message;
        this.newBalance = newBalance;
    }

    // Static factory methods for convenience
    public static TransactionResult success(String message, double newBalance) {
        return new TransactionResult(true, message, newBalance);
    }

    public static TransactionResult failure(String message) {
        return new TransactionResult(false, message, 0.0);
    }

    // Getters
    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
    public double getNewBalance() { return newBalance; }
}
