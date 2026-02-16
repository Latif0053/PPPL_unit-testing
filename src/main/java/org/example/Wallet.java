package org.example;

import java.util.ArrayList;
import java.util.List;

public class Wallet {

    private String owner;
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

    // Deposit money
    public void deposit(double amount) {
        if (amount > 0) {
            cash += amount;
        }
    }

    // Withdraw money
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= cash) {
            cash -= amount;
            return true;
        }
        return false;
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
