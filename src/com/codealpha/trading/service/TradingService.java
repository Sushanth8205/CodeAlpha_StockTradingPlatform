package com.codealpha.trading.service;

import com.codealpha.trading.model.Stock;
import com.codealpha.trading.model.Transaction;
import com.codealpha.trading.model.User;
import com.codealpha.trading.repository.FileRepository;

import java.util.List;

public class TradingService {
    private List<Transaction> transactions;
    private final FileRepository<Transaction> transactionRepo;
    private final FileRepository<User> userRepo;

    public TradingService(FileRepository<Transaction> transactionRepo, FileRepository<User> userRepo) {
        this.transactionRepo = transactionRepo;
        this.userRepo = userRepo;
        this.transactions = transactionRepo.loadAll();
    }

    public void buyStock(User user, Stock stock, int quantity) {
        double totalCost = stock.getPrice() * quantity;
        if (user.deductMoney(totalCost)) {
            user.getPortfolio().buyStock(stock.getSymbol(), quantity);
            
            Transaction t = new Transaction("BUY", stock.getSymbol(), quantity, stock.getPrice());
            transactions.add(t);
            
            transactionRepo.saveAll(transactions);
            saveUser(user);
            System.out.println("Stock purchased successfully.");
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    public void sellStock(User user, Stock stock, int quantity) {
        boolean sold = user.getPortfolio().sellStock(stock.getSymbol(), quantity);
        if (sold) {
            double amount = stock.getPrice() * quantity;
            user.addMoney(amount);
            
            Transaction t = new Transaction("SELL", stock.getSymbol(), quantity, stock.getPrice());
            transactions.add(t);
            
            transactionRepo.saveAll(transactions);
            saveUser(user);
            System.out.println("Stock sold successfully.");
        } else {
            System.out.println("Insufficient stock quantity.");
        }
    }

    public void displayTransactions() {
        System.out.println("\n===== TRANSACTIONS =====");
        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }
        for (Transaction transaction : transactions) {
            transaction.displayTransaction();
        }
    }
    
    private void saveUser(User user) {
        List<User> users = userRepo.loadAll();
        java.util.Iterator<User> iterator = users.iterator();
        while (iterator.hasNext()) {
            User u = iterator.next();
            if (u.getUserId() == user.getUserId()) {
                iterator.remove();
            }
        }
        users.add(user);
        userRepo.saveAll(users);
    }
}
