package com.codealpha.trading.ui;

import com.codealpha.trading.model.Stock;
import com.codealpha.trading.model.User;
import com.codealpha.trading.service.MarketService;
import com.codealpha.trading.service.TradingService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Map;

public class TradingGUI extends JFrame {
    private final MarketService marketService;
    private final TradingService tradingService;
    private final User user;

    private JLabel balanceLabel;
    private JTextArea displayArea;
    private JTextField symbolField;
    private JTextField quantityField;
    
    private final Color LIGHT_GREEN = new Color(220, 255, 220);

    public TradingGUI(MarketService marketService, TradingService tradingService, User user) {
        this.marketService = marketService;
        this.tradingService = tradingService;
        this.user = user;

        setTitle("Stock Trading Platform");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        getContentPane().setBackground(LIGHT_GREEN);

        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout(10, 10));

        // Top Panel: User info
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setBackground(LIGHT_GREEN);
        JLabel userLabel = new JLabel("User: " + user.getName());
        balanceLabel = new JLabel(" | Balance: ₹" + String.format("%.2f", user.getBalance()));
        userLabel.setFont(new Font("Arial", Font.BOLD, 14));
        balanceLabel.setFont(new Font("Arial", Font.BOLD, 14));
        topPanel.add(userLabel);
        topPanel.add(balanceLabel);
        add(topPanel, BorderLayout.NORTH);

        // Center Panel: Display Area
        displayArea = new JTextArea();
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(displayArea);
        add(scrollPane, BorderLayout.CENTER);

        // Right Panel: Action Buttons
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setBackground(LIGHT_GREEN);
        rightPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JButton viewMarketBtn = new JButton("View Market");
        JButton viewPortfolioBtn = new JButton("View Portfolio");
        JButton viewTransBtn = new JButton("Transactions");
        
        viewMarketBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showMarket();
            }
        });
        
        viewPortfolioBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showPortfolio();
            }
        });
        
        viewTransBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showTransactions();
            }
        });

        rightPanel.add(viewMarketBtn);
        rightPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        rightPanel.add(viewPortfolioBtn);
        rightPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        rightPanel.add(viewTransBtn);
        add(rightPanel, BorderLayout.EAST);

        // Bottom Panel: Trading Controls
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        bottomPanel.setBackground(LIGHT_GREEN);
        
        bottomPanel.add(new JLabel("Symbol:"));
        symbolField = new JTextField(5);
        bottomPanel.add(symbolField);
        
        bottomPanel.add(new JLabel("Qty:"));
        quantityField = new JTextField(5);
        bottomPanel.add(quantityField);
        
        JButton buyBtn = new JButton("Buy");
        JButton sellBtn = new JButton("Sell");
        
        buyBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleTrade(true);
            }
        });
        
        sellBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleTrade(false);
            }
        });
        
        bottomPanel.add(buyBtn);
        bottomPanel.add(sellBtn);
        add(bottomPanel, BorderLayout.SOUTH);
        
        showMarket(); // Show market by default
    }

    private void updateBalance() {
        balanceLabel.setText(" | Balance: ₹" + String.format("%.2f", user.getBalance()));
    }

    private void showMarket() {
        StringBuilder sb = new StringBuilder();
        sb.append("===== MARKET DATA =====\n");
        sb.append(String.format("%-5s | %-15s | %s\n", "SYM", "COMPANY", "PRICE"));
        sb.append("-----------------------------------\n");
        
        // This is a bit hacky to get the list, since MarketService only prints it.
        // We'll need to modify MarketService to return the list of stocks, 
        // or we can just capture standard output. 
        // For now, let's just use the findStock on a known list of symbols 
        // to populate the text area.
        String[] symbols = {"AAPL", "GOOG", "TSLA", "MSFT", "AMZN"};
        for (String sym : symbols) {
            Stock s = marketService.findStock(sym);
            if (s != null) {
                sb.append(String.format("%-5s | %-15s | ₹%.2f\n", s.getSymbol(), s.getCompanyName(), s.getPrice()));
            }
        }
        displayArea.setText(sb.toString());
    }

    private void showPortfolio() {
        StringBuilder sb = new StringBuilder();
        sb.append("===== MY PORTFOLIO =====\n");
        Map<String, Integer> holdings = user.getPortfolio().getHoldings();
        if (holdings.isEmpty()) {
            sb.append("Portfolio is empty.\n");
        } else {
            for (Map.Entry<String, Integer> entry : holdings.entrySet()) {
                sb.append(String.format("Stock: %-5s | Quantity: %d\n", entry.getKey(), entry.getValue()));
            }
        }
        displayArea.setText(sb.toString());
    }

    private void showTransactions() {
        // We can't directly get the list of transactions without modifying TradingService.
        // I will add a method to TradingService or capture standard out.
        displayArea.setText("Transactions printed to console (Check console output).\n(To view here, TradingService needs a getTransactions() method).");
        tradingService.displayTransactions(); 
    }

    private void handleTrade(boolean isBuy) {
        String symbol = symbolField.getText().trim().toUpperCase();
        if (symbol.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a symbol.");
            return;
        }
        
        Stock stock = marketService.findStock(symbol);
        if (stock == null) {
            JOptionPane.showMessageDialog(this, "Stock not found in market.");
            return;
        }
        
        int quantity;
        try {
            quantity = Integer.parseInt(quantityField.getText().trim());
            if (quantity <= 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid positive quantity.");
            return;
        }
        
        if (isBuy) {
            // Need to check balance manually to show message, since TradingService prints to console
            double cost = stock.getPrice() * quantity;
            if (user.getBalance() >= cost) {
                tradingService.buyStock(user, stock, quantity);
                JOptionPane.showMessageDialog(this, "Successfully bought " + quantity + " shares of " + symbol);
            } else {
                JOptionPane.showMessageDialog(this, "Insufficient balance.");
            }
        } else {
            // Check if user has enough stock
            Integer currentHoldings = user.getPortfolio().getHoldings().get(symbol);
            if (currentHoldings != null && currentHoldings >= quantity) {
                tradingService.sellStock(user, stock, quantity);
                JOptionPane.showMessageDialog(this, "Successfully sold " + quantity + " shares of " + symbol);
            } else {
                JOptionPane.showMessageDialog(this, "Insufficient stock quantity.");
            }
        }
        
        updateBalance();
        showPortfolio();
        symbolField.setText("");
        quantityField.setText("");
    }
}
