package com.codealpha.trading;

import com.codealpha.trading.model.Transaction;
import com.codealpha.trading.model.User;
import com.codealpha.trading.repository.FileRepository;
import com.codealpha.trading.service.MarketService;
import com.codealpha.trading.service.TradingService;
import com.codealpha.trading.ui.TradingGUI;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        FileRepository<User> userRepo = new FileRepository<>("data/users.dat");
        FileRepository<Transaction> transRepo = new FileRepository<>("data/transactions.dat");
        
        List<User> users = userRepo.loadAll();
        final User currentUser;
        
        if (users.isEmpty()) {
            currentUser = new User(1, "Student Trader", 100000.0);
            users.add(currentUser);
            userRepo.saveAll(users);
        } else {
            currentUser = users.get(0);
        }

        final MarketService marketService = new MarketService();
        final TradingService tradingService = new TradingService(transRepo, userRepo);
        
        // Start GUI
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                TradingGUI gui = new TradingGUI(marketService, tradingService, currentUser);
                gui.setVisible(true);
            }
        });
    }
}
