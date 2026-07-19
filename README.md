# Stock Trading Platform

A professional Java console application simulating a stock market trading platform. Built using Java 17, SOLID principles, and Clean Architecture.

## Modules
- **User Management**: Register and login functionalities with isolated data per user.
- **Portfolio Management**: Tracks cash balance, active holdings, and calculates total portfolio value based on live fluctuating stock prices.
- **Stock Market**: Simulates market fluctuations. Provides searching and viewing stocks.
- **Transactions & History**: Keeps an exact log of all BUY/SELL events, including timestamps.

## Technical Details
- **Architecture**: `com.trading.model`, `com.trading.service`, `com.trading.repository`, `com.trading.exception`.
- **Persistence**: File I/O via Java's native Object Serialization (`.dat` files) mapped to the `data/` directory.
- **OOP Used**: Encapsulation, Interfaces (`Tradeable`), custom Exceptions (`StockNotFoundException`, `InsufficientFundsException`).

## How to Compile & Run
1. Navigate to the `task-2/src` folder.
2. Compile: `javac model/*.java exception/*.java util/*.java repository/*.java service/*.java Main.java`
3. Run: `java Main`

## Future Improvements
- **Live APIs**: Integrate with real-time APIs like Alpha Vantage or Yahoo Finance instead of simulating prices.
- **Database**: Migrate from `.dat` files to an SQL database (MySQL/PostgreSQL) using JDBC or Hibernate.
- **Security**: Hash user passwords before serializing them using BCrypt.
- **UI**: Build a Web UI (Spring Boot + React) or Desktop UI (JavaFX) over this core business logic.
