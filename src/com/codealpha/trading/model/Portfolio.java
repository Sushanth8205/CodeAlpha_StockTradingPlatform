package com.codealpha.trading.model;

import java.io.Serializable;
import java.util.HashMap;

public class Portfolio implements Serializable {
    private static final long serialVersionUID = 1L;
    private HashMap<String, Integer> holdings = new HashMap<>();

    public void buyStock(String symbol, int quantity) {
        int current = 0;
        if (holdings.containsKey(symbol)) {
            current = holdings.get(symbol);
        }
        holdings.put(symbol, current + quantity);
    }

    public boolean sellStock(String symbol, int quantity) {
        if (!holdings.containsKey(symbol)) {
            return false;
        }
        int currentQuantity = holdings.get(symbol);
        if (currentQuantity < quantity) {
            return false;
        }
        if (currentQuantity == quantity) {
            holdings.remove(symbol);
        } else {
            holdings.put(symbol, currentQuantity - quantity);
        }
        return true;
    }

    public void displayPortfolio() {
        System.out.println("\n===== MY PORTFOLIO =====");
        if (holdings.isEmpty()) {
            System.out.println("Portfolio is empty.");
            return;
        }
        for (String stock : holdings.keySet()) {
            System.out.printf("Stock: %-5s | Quantity: %d\n", stock, holdings.get(stock));
        }
    }

    public HashMap<String, Integer> getHoldings() {
        return holdings;
    }
}
