package com.codealpha.trading.ui;

import com.codealpha.trading.model.Stock;
import com.codealpha.trading.model.User;
import com.codealpha.trading.service.MarketService;
import com.codealpha.trading.service.TradingService;

import java.util.Scanner;

public class TradingMenu {
    private final MarketService marketService;
    private final TradingService tradingService;
    private final User user;
    private final Scanner scanner;

    public TradingMenu(MarketService marketService, TradingService tradingService, User user, Scanner scanner) {
        this.marketService = marketService;
        this.tradingService = tradingService;
        this.user = user;
        this.scanner = scanner;
    }

    public void displayMenu() {
        while (true) {
            System.out.println("\n===== STOCK TRADING PLATFORM =====");
            System.out.println("1. View Market");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. View Transactions");
            System.out.println("6. View Balance");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    marketService.displayMarket();
                    break;
                case 2:
                    handleBuyStock();
                    break;
                case 3:
                    handleSellStock();
                    break;
                case 4:
                    user.getPortfolio().displayPortfolio();
                    break;
                case 5:
                    tradingService.displayTransactions();
                    break;
                case 6:
                    user.displayUser();
                    break;
                case 7:
                    System.out.println("Thank you for using the platform!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice. Please select from 1-7.");
            }
        }
    }

    private void handleBuyStock() {
        System.out.print("Enter stock symbol: ");
        String symbol = scanner.nextLine().trim();
        Stock stock = marketService.findStock(symbol);
        
        if (stock == null) {
            System.out.println("Stock not found in the market.");
            return;
        }

        System.out.print("Enter quantity to buy: ");
        try {
            int quantity = Integer.parseInt(scanner.nextLine().trim());
            if (quantity <= 0) {
                System.out.println("Quantity must be greater than 0.");
                return;
            }
            tradingService.buyStock(user, stock, quantity);
        } catch (NumberFormatException e) {
            System.out.println("Invalid quantity.");
        }
    }

    private void handleSellStock() {
        System.out.print("Enter stock symbol: ");
        String symbol = scanner.nextLine().trim();
        Stock stock = marketService.findStock(symbol);
        
        if (stock == null) {
            System.out.println("Stock not found in the market.");
            return;
        }

        System.out.print("Enter quantity to sell: ");
        try {
            int quantity = Integer.parseInt(scanner.nextLine().trim());
            if (quantity <= 0) {
                System.out.println("Quantity must be greater than 0.");
                return;
            }
            tradingService.sellStock(user, stock, quantity);
        } catch (NumberFormatException e) {
            System.out.println("Invalid quantity.");
        }
    }
}
