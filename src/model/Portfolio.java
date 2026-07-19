package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// The Portfolio class manages what a user currently owns.
// It keeps track of the active stocks (holdings) and the history of their trades.
public class Portfolio implements Serializable {
    private static final long serialVersionUID = 1L;

    // We store the ticker and how many shares the user holds right now
    private Map<String, Integer> holdings;
    // A list of all past buys and sells
    private List<Transaction> transactions;

    public Portfolio() {
        this.holdings = new HashMap<>();
        this.transactions = new ArrayList<>();
    }

    public Map<String, Integer> getHoldings() {
        return holdings;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    // Called when the user buys some stock. We update the holdings and log the transaction.
    public void addStock(String ticker, int quantity, double price) {
        holdings.put(ticker, holdings.getOrDefault(ticker, 0) + quantity);
        transactions.add(new Transaction(ticker, quantity, price, Transaction.Type.BUY));
    }

    // Called when the user sells some stock. It removes the shares and logs it.
    public void removeStock(String ticker, int quantity, double price) {
        int currentQuantity = holdings.getOrDefault(ticker, 0);
        if (currentQuantity == quantity) {
            // They sold everything, so let's just remove the entry entirely.
            holdings.remove(ticker);
        } else {
            // Just subtract what they sold.
            holdings.put(ticker, currentQuantity - quantity);
        }
        transactions.add(new Transaction(ticker, quantity, price, Transaction.Type.SELL));
    }

    // Figures out how much the user's current stock collection is worth based on live prices.
    public double calculateTotalValue(Map<String, Stock> marketStocks) {
        double total = 0;
        for (Map.Entry<String, Integer> entry : holdings.entrySet()) {
            Stock stock = marketStocks.get(entry.getKey());
            if (stock != null) {
                total += stock.getCurrentPrice() * entry.getValue();
            }
        }
        return total;
    }
}
