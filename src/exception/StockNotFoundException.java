package exception;

// We throw this error if a user tries to search, buy, or sell a stock ticker that just doesn't exist.
// Like if they try to buy "FAKE_CORP" when it's not on the market.
public class StockNotFoundException extends Exception {
    public StockNotFoundException(String message) {
        super(message);
    }
}
