package model;

// This class represents a single stock that we can buy or sell.
// It holds the basic details like the ticker symbol and its current price in the market.
public class Stock implements Tradeable {
    private static final long serialVersionUID = 1L;
    
    private String ticker;
    private String name;
    private double currentPrice;

    public Stock(String ticker, String name, double currentPrice) {
        this.ticker = ticker;
        this.name = name;
        this.currentPrice = currentPrice;
    }

    @Override
    public String getTicker() {
        return ticker;
    }

    public String getName() {
        return name;
    }

    @Override
    public double getCurrentPrice() {
        return currentPrice;
    }

    // This gets called when the market fluctuates to update the price.
    public void setCurrentPrice(double currentPrice) {
        this.currentPrice = currentPrice;
    }

    @Override
    public String toString() {
        return String.format("%-6s | %-20s | $%.2f", ticker, name, currentPrice);
    }
}
