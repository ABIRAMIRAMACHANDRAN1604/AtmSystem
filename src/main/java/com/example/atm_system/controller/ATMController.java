package com.example.atm_system.controller;

import com.example.atm_system.model.*;
import com.example.atm_system.service.ATMService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/atm")
public class ATMController {

    private final ATMService atmService;

    public ATMController(ATMService atmService) { this.atmService = atmService; }

    @PostMapping("/create-account")
    public String createAccount(@RequestParam String accountNumber, @RequestParam double initialBalance,
                                RedirectAttributes redirectAttributes) {
        try {
            BankAccount account = new BankAccount(accountNumber, initialBalance);
            atmService.createAccount(account);
            redirectAttributes.addFlashAttribute("message", "Account created successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/atm/";
    }

    @PostMapping("/create-card")
    public String createCard(@RequestParam Long accountId, @RequestParam String cardNumber,
                             RedirectAttributes redirectAttributes) {
        try {
            atmService.createCard(accountId, cardNumber);
            redirectAttributes.addFlashAttribute("message", "Card created successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/atm/";
    }

    @PostMapping("/deposit")
    public String deposit(@RequestParam String cardNumber, @RequestParam double amount,
                          RedirectAttributes redirectAttributes) {
        try {
            String msg = atmService.deposit(cardNumber, amount);
            redirectAttributes.addFlashAttribute("message", msg);
            redirectAttributes.addFlashAttribute("balance", atmService.checkBalance(cardNumber));
            redirectAttributes.addFlashAttribute("transactions", atmService.getLast5Transactions(cardNumber));
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/atm/";
    }

    @PostMapping("/withdraw")
    public String withdraw(@RequestParam String cardNumber, @RequestParam double amount,
                          RedirectAttributes redirectAttributes) {
        try {
            String msg = atmService.withdraw(cardNumber, amount);
            redirectAttributes.addFlashAttribute("message", msg);
            redirectAttributes.addFlashAttribute("balance", atmService.checkBalance(cardNumber));
            redirectAttributes.addFlashAttribute("transactions", atmService.getLast5Transactions(cardNumber));
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/atm/";
    }

    @PostMapping("/balance")
    public String checkBalance(@RequestParam String cardNumber, RedirectAttributes redirectAttributes) {
        try {
            redirectAttributes.addFlashAttribute("balance", atmService.checkBalance(cardNumber));
            redirectAttributes.addFlashAttribute("transactions", atmService.getLast5Transactions(cardNumber));
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/atm/";
    }

    @GetMapping("/")
    public String index() { return "index"; }
}
