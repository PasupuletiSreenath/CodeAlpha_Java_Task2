package service;

import exception.StockNotFoundException;
import model.Stock;
import repository.FileDataRepository;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

// Think of this class as Wall Street. It holds all the stocks you can buy,
// and it's also responsible for making the prices jump up and down randomly over time.
public class StockMarket {
    private Map<String, Stock> availableStocks;
    private Random random;

    public StockMarket() {
        random = new Random();
        
        // Try to load the stock prices from the hard drive first
        availableStocks = FileDataRepository.loadStocks();
        
        // If this is our very first time running the app, we need to invent some stocks!
        if (availableStocks == null || availableStocks.isEmpty()) {
            initializeDefaultStocks();
        }
    }

    // This sets up the default companies that people can trade.
    private void initializeDefaultStocks() {
        availableStocks = new HashMap<>();
        availableStocks.put("AAPL", new Stock("AAPL", "Apple Inc.", 150.0));
        availableStocks.put("GOOGL", new Stock("GOOGL", "Alphabet Inc.", 2800.0));
        availableStocks.put("TSLA", new Stock("TSLA", "Tesla Inc.", 700.0));
        availableStocks.put("AMZN", new Stock("AMZN", "Amazon.com Inc.", 3300.0));
        availableStocks.put("MSFT", new Stock("MSFT", "Microsoft Corp.", 300.0));
    }

    // Prints out a nice table showing all the companies and their current prices.
    public void displayStocks() {
        System.out.println("\n--- The Stock Market ---");
        System.out.printf("%-6s | %-20s | %s\n", "Ticker", "Company Name", "Price");
        System.out.println("---------------------------------------------");
        for (Stock stock : availableStocks.values()) {
            System.out.println(stock);
        }
    }

    // We use this to quickly grab a specific stock by its ticker (like "AAPL").
    // If the user typed a bad ticker, we throw an error so the app knows what to do.
    public Stock getStock(String ticker) throws StockNotFoundException {
        Stock stock = availableStocks.get(ticker.toUpperCase());
        if (stock == null) {
            throw new StockNotFoundException("We couldn't find a stock with the ticker: " + ticker);
        }
        return stock;
    }

    public Map<String, Stock> getAvailableStocks() {
        return availableStocks;
    }

    // This is the fun part! Every time we call this, stock prices randomly go up or down 
    // by as much as 5%. It makes the market feel alive.
    public void updatePrices() {
        for (Stock stock : availableStocks.values()) {
            // Pick a random number between -5% and +5%
            double changePercent = (random.nextDouble() * 0.10) - 0.05; 
            
            // Apply the change to the current price
            double newPrice = stock.getCurrentPrice() * (1 + changePercent);
            
            // Round it to 2 decimal places so it looks like real money
            stock.setCurrentPrice(Math.round(newPrice * 100.0) / 100.0);
        }
        
        // Save the new prices to the file so we don't lose them!
        saveMarketData();
    }

    public void saveMarketData() {
        FileDataRepository.saveStocks(availableStocks);
    }
}
