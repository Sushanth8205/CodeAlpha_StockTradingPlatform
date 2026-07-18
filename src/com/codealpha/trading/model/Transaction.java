package com.codealpha.trading.model;

import java.io.Serializable;
import java.util.Date;
import java.text.SimpleDateFormat;

public class Transaction implements Serializable {
    private static final long serialVersionUID = 1L;
    private String type;
    private String stockSymbol;
    private int quantity;
    private double price;
    private Date date;

    public Transaction(String type, String stockSymbol, int quantity, double price) {
        this.type = type;
        this.stockSymbol = stockSymbol;
        this.quantity = quantity;
        this.price = price;
        this.date = new Date();
    }

    public void displayTransaction() {
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        System.out.printf("%-4s | %-5s | Qty: %-4d | Price: ₹%-8.2f | Date: %s\n", 
                type, stockSymbol, quantity, price, formatter.format(date));
    }
}
