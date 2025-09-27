package com.example.atm_system.service;

import com.example.atm_system.model.*;
import com.example.atm_system.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class ATMService {
    private final BankAccountRepository accountRepo;
    private final CardRepository cardRepo;
    private final TransactionHistoryRepository historyRepo;

    public ATMService(BankAccountRepository accountRepo, CardRepository cardRepo,
                      TransactionHistoryRepository historyRepo) {
        this.accountRepo = accountRepo;
        this.cardRepo = cardRepo;
        this.historyRepo = historyRepo;
    }

    public BankAccount createAccount(BankAccount account) {
        if (account.getAccountNumber() == null || account.getAccountNumber().trim().isEmpty())
            throw new IllegalArgumentException("Account number cannot be empty");
        if (accountRepo.existsByAccountNumber(account.getAccountNumber()))
            throw new IllegalArgumentException("Account number already exists");
        if (account.getBalance() < 0)
            throw new IllegalArgumentException("Balance cannot be negative");
        return accountRepo.save(account);
    }

    public Card createCard(Long accountId, String cardNumber) {
        if (cardNumber == null || cardNumber.trim().isEmpty())
            throw new IllegalArgumentException("Card number cannot be empty");
        if (cardRepo.existsByCardNumber(cardNumber))
            throw new IllegalArgumentException("Card number already exists");

        BankAccount account = accountRepo.findById(accountId)
                .orElseThrow(() -> new IllegalArgumentException("Account not found"));

        Card card = new Card();
        card.setCardNumber(cardNumber);
        card.setAccount(account);
        return cardRepo.save(card);
    }

    public String deposit(String cardNumber, double amount) {
        Card card = getValidCard(cardNumber);
        BankAccount account = card.getAccount();
        account.deposit(amount);
        accountRepo.save(account);
        historyRepo.save(new TransactionHistory(account, TransactionHistory.TransactionType.DEPOSIT, amount));
        return "Deposit successful. New balance: " + account.getBalance();
    }

    public String withdraw(String cardNumber, double amount) {
        Card card = getValidCard(cardNumber);
        BankAccount account = card.getAccount();
        account.withdraw(amount);
        accountRepo.save(account);
        historyRepo.save(new TransactionHistory(account, TransactionHistory.TransactionType.WITHDRAWAL, amount));
        return "Withdrawal successful. New balance: " + account.getBalance();
    }

    public double checkBalance(String cardNumber) {
        Card card = getValidCard(cardNumber);
        return card.getAccount().getBalance();
    }

    public List<TransactionHistory> getLast5Transactions(String cardNumber) {
        Card card = getValidCard(cardNumber);
        return historyRepo.findTop5ByAccountOrderByTimestampDesc(card.getAccount());
    }

    private Card getValidCard(String cardNumber) {
        return cardRepo.findByCardNumber(cardNumber)
                .orElseThrow(() -> new IllegalArgumentException("Card not found: " + cardNumber));
    }
}
