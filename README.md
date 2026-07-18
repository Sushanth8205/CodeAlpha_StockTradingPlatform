# CodeAlpha Stock Trading Platform

This is a Java console-based application that simulates a stock trading platform. It allows users to view market data, buy and sell stocks, manage their portfolio, and track transaction history. The application uses object-oriented programming concepts and persists data using File I/O.

## Features
- View simulated real-time market data
- Buy and sell stocks using a virtual balance
- Track portfolio holdings dynamically
- View a detailed history of all transactions (BUY/SELL)
- User profile, portfolio, and transaction history are saved in the `data/` directory.

## How to Run

1. Compile the project from the root directory:
   ```bash
   javac -d bin src/com/codealpha/trading/**/*.java src/com/codealpha/trading/*.java
   ```
2. Run the application:
   ```bash
   java -cp bin com.codealpha.trading.Main
   ```
