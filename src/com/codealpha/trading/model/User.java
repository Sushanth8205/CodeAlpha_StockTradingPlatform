package com.codealpha.trading.model;

import java.io.Serializable;

public class User implements Serializable {
    private static final long serialVersionUID = 1L;
    private int userId;
    private String name;
    private double balance;
    private Portfolio portfolio;

    public User(int userId, String name, double balance) {
        this.userId = userId;
        this.name = name;
        this.balance = balance;
        this.portfolio = new Portfolio();
    }

    public int getUserId() {
        return userId;
    }
    
    public String getName() {
        return name;
    }

    public Portfolio getPortfolio() {
        return portfolio;
    }

    public double getBalance() {
        return balance;
    }

    public void addMoney(double amount) {
        balance += amount;
    }

    public boolean deductMoney(double amount) {
        if (balance >= amount) {
            balance -= amount;
            return true;
        }
        return false;
    }

    public void displayUser() {
        System.out.println("\nUser: " + name);
        System.out.printf("Balance: ₹%.2f\n", balance);
    }
}
