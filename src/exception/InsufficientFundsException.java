package exception;

// We throw this error whenever a user tries to buy something but they're broke!
// It stops the trade from happening so they don't go into negative balance.
public class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}
