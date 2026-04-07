package org.example;

import java.util.ArrayList;
import java.util.List;

public class Wallet {

    private String owner;
    private Owner ownerData;
    private List<String> cards;
    private double cash;

    // Constructor
    public Wallet(String owner) {
        if (owner == null || owner.isEmpty()) {
            this.owner = "Unknown";
        } else {
            this.owner = owner;
        }
        this.cards = new ArrayList<>();
        this.cash = 0.0;
    }

    // Getter
    public String getOwner() {
        return owner;
    }

    public Owner getOwnerData() {
        return ownerData;
    }

    public List<String> getCards() {
        return cards;
    }

    public double getCash() {
        return cash;
    }

    // Setter
    public void setOwner(String owner) {
        if (owner != null && !owner.isEmpty()) {
            this.owner = owner;
        }
    }

    public void setOwner(Owner owner) {
        if (owner != null) {
            this.ownerData = owner;
        }
    }
    // Deposit money
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit harus lebih dari 0");
        }
        cash += amount;
    }

    // Withdraw money
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdraw harus lebih dari 0");
        }

        if (amount > cash) {
            throw new InsufficientFundsException("Saldo tidak mencukupi");
        }

        cash -= amount;
    }

    // Add card
    public void addCard(String bank, int accountNumber) {
        if (bank != null && !bank.isEmpty()) {
            cards.add(bank + " - " + accountNumber);
        }
    }

    // Remove card
    public String removeCard(int index) {
        if (index >= 0 && index < cards.size()) {
            return cards.remove(index);
        }
        return null;
    }

    // Show balance
    public double showBalance() {
        return cash;
    }
}