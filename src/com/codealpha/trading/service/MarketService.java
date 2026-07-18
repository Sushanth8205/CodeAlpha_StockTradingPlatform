package com.codealpha.trading.service;

import com.codealpha.trading.model.Stock;
import java.util.ArrayList;

public class MarketService {
    private ArrayList<Stock> stocks = new ArrayList<>();

    public MarketService() {
        stocks.add(new Stock("AAPL", "Apple Inc.", 180));
        stocks.add(new Stock("GOOG", "Alphabet Inc.", 150));
        stocks.add(new Stock("TSLA", "Tesla Inc.", 250));
        stocks.add(new Stock("MSFT", "Microsoft", 420));
        stocks.add(new Stock("AMZN", "Amazon", 130));
    }

    public void displayMarket() {
        System.out.println("\n===== MARKET DATA =====");
        System.out.printf("%-5s | %-15s | %s\n", "SYM", "COMPANY", "PRICE");
        System.out.println("-----------------------------------");
        for (Stock stock : stocks) {
            stock.displayStock();
        }
    }

    public Stock findStock(String symbol) {
        for (Stock stock : stocks) {
            if (stock.getSymbol().equalsIgnoreCase(symbol)) {
                return stock;
            }
        }
        return null;
    }
}
