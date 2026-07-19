package model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

// We use this class to keep a record of every time a user buys or sells a stock.
// It acts like a receipt for the transaction history.
public class Transaction implements Serializable {
    private static final long serialVersionUID = 1L;

    public enum Type { BUY, SELL }

    private String transactionId;
    private String ticker;
    private int quantity;
    private double price;
    private Type type;
    private LocalDateTime timestamp;

    public Transaction(String ticker, int quantity, double price, Type type) {
        // Generate a short random ID for the receipt
        this.transactionId = UUID.randomUUID().toString().substring(0, 8);
        this.ticker = ticker;
        this.quantity = quantity;
        this.price = price;
        this.type = type;
        this.timestamp = LocalDateTime.now();
    }

    public String getTicker() { return ticker; }
    public int getQuantity() { return quantity; }
    public double getPrice() { return price; }
    public Type getType() { return type; }
    public LocalDateTime getTimestamp() { return timestamp; }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return String.format("[%s] %s: %s | Qty: %d | Price: $%.2f | Total: $%.2f",
                timestamp.format(formatter), transactionId, type, quantity, price, (quantity * price));
    }
}
