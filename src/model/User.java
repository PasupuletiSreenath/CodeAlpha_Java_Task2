package model;

import java.io.Serializable;

// Represents someone using our trading platform.
// Each user has their own secure login info, cash balance, and a personal portfolio of stocks.
public class User implements Serializable {
    private static final long serialVersionUID = 1L;

    private String username;
    private String password;
    private double balance;
    
    // This holds all their purchased stocks and transaction receipts.
    private Portfolio portfolio;

    public User(String username, String password, double initialBalance) {
        this.username = username;
        this.password = password;
        this.balance = initialBalance;
        this.portfolio = new Portfolio();
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public double getBalance() {
        return balance;
    }

    public Portfolio getPortfolio() {
        return portfolio;
    }

    // Add money to the user's account when they sell a stock or just want to deposit cash.
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    // Take money out of the user's account when they buy a stock.
    // We make sure they don't try to withdraw more than they actually have.
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }
}
