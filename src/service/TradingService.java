package service;

import exception.InsufficientFundsException;
import exception.StockNotFoundException;
import model.Stock;
import model.User;

import java.util.Map;

// This service is the heart of the platform. It handles the actual buying and selling logic,
// making sure users have enough money or enough shares before letting a trade go through.
public class TradingService {

    // Attempts to buy some shares for the user.
    public void buyStock(User user, StockMarket market, String ticker, int quantity) 
            throws StockNotFoundException, InsufficientFundsException {
        
        // Let's find the stock first. If it doesn't exist, this throws an error.
        Stock stock = market.getStock(ticker);
        
        // Calculate how much this is going to cost the user.
        double totalCost = stock.getCurrentPrice() * quantity;
        
        // Wait, do they actually have enough cash for this?
        if (user.getBalance() < totalCost) {
            throw new InsufficientFundsException("Yikes, you don't have enough money for this! You need $" 
                + totalCost + ", but you only have $" + user.getBalance());
        }
        
        // Everything looks good! Take the money and add the shares to their portfolio.
        user.withdraw(totalCost);
        user.getPortfolio().addStock(ticker.toUpperCase(), quantity, stock.getCurrentPrice());
        System.out.printf("Awesome! You just bought %d shares of %s for $%.2f\n", quantity, ticker, totalCost);
    }

    // Attempts to sell some shares for the user.
    public void sellStock(User user, StockMarket market, String ticker, int quantity) 
            throws StockNotFoundException, IllegalArgumentException {
        
        // Look up the stock in the market.
        Stock stock = market.getStock(ticker);
        
        // Check how many shares the user actually owns right now.
        int owned = user.getPortfolio().getHoldings().getOrDefault(ticker.toUpperCase(), 0);
        
        // You can't sell what you don't have!
        if (owned < quantity) {
            throw new IllegalArgumentException("Hold on, you don't own that many shares! You only have " + owned);
        }
        
        // Calculate how much they're getting paid for these shares.
        double totalRevenue = stock.getCurrentPrice() * quantity;
        
        // Give them the cash and remove the shares from their portfolio.
        user.deposit(totalRevenue);
        user.getPortfolio().removeStock(ticker.toUpperCase(), quantity, stock.getCurrentPrice());
        System.out.printf("Nice! You just sold %d shares of %s for $%.2f\n", quantity, ticker, totalRevenue);
    }

    // Prints out a summary of everything the user currently owns and how much it's worth.
    public void displayPortfolio(User user, StockMarket market) {
        System.out.println("\n--- Your Portfolio ---");
        System.out.printf("Available Cash: $%.2f\n", user.getBalance());
        
        Map<String, Integer> holdings = user.getPortfolio().getHoldings();
        if (holdings.isEmpty()) {
            System.out.println("It looks like you haven't bought any stocks yet.");
        } else {
            System.out.printf("%-6s | %-10s | %-15s | %-15s\n", "Ticker", "Shares", "Current Price", "Total Value");
            System.out.println("---------------------------------------------------------");
            double totalPortfolioValue = 0;
            
            // Go through each stock they own and figure out what it's currently worth.
            for (Map.Entry<String, Integer> entry : holdings.entrySet()) {
                String ticker = entry.getKey();
                int qty = entry.getValue();
                try {
                    Stock stock = market.getStock(ticker);
                    double currentPrice = stock.getCurrentPrice();
                    double totalValue = currentPrice * qty;
                    totalPortfolioValue += totalValue;
                    
                    System.out.printf("%-6s | %-10d | $%-14.2f | $%-14.2f\n", ticker, qty, currentPrice, totalValue);
                } catch (StockNotFoundException ignored) {
                    // We just ignore this if a stock disappeared from the market somehow.
                }
            }
            
            // Print out the grand totals so they know how rich they are!
            System.out.printf("\nTotal Value of Stocks: $%.2f\n", totalPortfolioValue);
            System.out.printf("Total Account Value (Stocks + Cash): $%.2f\n", (totalPortfolioValue + user.getBalance()));
        }
    }
}
