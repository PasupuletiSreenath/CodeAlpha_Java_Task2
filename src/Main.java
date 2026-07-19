import exception.InsufficientFundsException;
import exception.StockNotFoundException;
import model.Transaction;
import model.User;
import service.StockMarket;
import service.TradingService;
import service.UserService;
import util.InputValidator;

import java.util.Scanner;

// This is the main entry point where our whole trading platform starts.
// We handle all the menus and user interactions from here.
public class Main {
    private static Scanner scanner = new Scanner(System.in);
    
    // We set up our main services here
    private static UserService userService = new UserService();
    private static StockMarket market = new StockMarket();
    private static TradingService tradingService = new TradingService();
    
    // We keep track of who is currently logged in. If it's null, nobody is logged in.
    private static User loggedInUser = null;

    public static void main(String[] args) {
        boolean running = true;
        
        // This is our main game loop! It keeps running until the user decides to exit.
        while (running) {
            if (loggedInUser == null) {
                // Show the login screen if they aren't logged in
                running = showAuthMenu();
            } else {
                // Show the trading dashboard if they are logged in
                running = showMainMenu();
            }
        }
        System.out.println("Thanks for trading with us today! See you next time.");
        scanner.close();
    }

    // Handles logging in, registering, or quitting the app entirely.
    private static boolean showAuthMenu() {
        System.out.println("\n--- Welcome to the Stock Trading Platform ---");
        System.out.println("1. Create a New Account");
        System.out.println("2. Log In");
        System.out.println("3. Exit");
        
        int choice = InputValidator.readInt(scanner, "What would you like to do? ");
        switch (choice) {
            case 1 -> {
                System.out.print("Pick a username: ");
                String user = scanner.nextLine();
                System.out.print("Pick a password: ");
                String pass = scanner.nextLine();
                userService.register(user, pass);
            }
            case 2 -> {
                System.out.print("Username: ");
                String user = scanner.nextLine();
                System.out.print("Password: ");
                String pass = scanner.nextLine();
                loggedInUser = userService.login(user, pass);
                if (loggedInUser == null) {
                    System.out.println("Uh oh, wrong username or password. Try again!");
                } else {
                    System.out.println("Login successful! Welcome back, " + loggedInUser.getUsername() + "!");
                }
            }
            case 3 -> { return false; }
            default -> System.out.println("That wasn't one of the options.");
        }
        return true;
    }

    // The main dashboard where the user can actually trade.
    private static boolean showMainMenu() {
        // Every time they look at the menu, we simulate the market moving a bit.
        // It makes things exciting!
        market.updatePrices();
        
        System.out.println("\n--- Trading Dashboard ---");
        System.out.println("1. See What Stocks are Available");
        System.out.println("2. Buy Some Shares");
        System.out.println("3. Sell Some Shares");
        System.out.println("4. Check My Portfolio & Total Value");
        System.out.println("5. Look at My Trade History");
        System.out.println("6. Search for a Specific Stock");
        System.out.println("7. Log Out");
        
        int choice = InputValidator.readInt(scanner, "What's your next move? ");
        switch (choice) {
            case 1 -> market.displayStocks();
            case 2 -> buyStock();
            case 3 -> sellStock();
            case 4 -> tradingService.displayPortfolio(loggedInUser, market);
            case 5 -> viewTransactions();
            case 6 -> searchStock();
            case 7 -> {
                // Make sure we save everything before they leave
                userService.saveUsers();
                loggedInUser = null;
                System.out.println("You have been logged out. Your data is saved!");
            }
            default -> System.out.println("Please pick a valid option between 1 and 7.");
        }
        return true;
    }

    // Guides the user through buying shares
    private static void buyStock() {
        market.displayStocks();
        System.out.print("Which stock ticker do you want to buy? ");
        String ticker = scanner.nextLine();
        int qty = InputValidator.readInt(scanner, "How many shares? ");
        
        try {
            tradingService.buyStock(loggedInUser, market, ticker, qty);
            userService.saveUsers();
        } catch (StockNotFoundException | InsufficientFundsException e) {
            System.out.println("Uh oh! " + e.getMessage());
        }
    }

    // Guides the user through selling shares
    private static void sellStock() {
        tradingService.displayPortfolio(loggedInUser, market);
        System.out.print("Which stock ticker do you want to sell? ");
        String ticker = scanner.nextLine();
        int qty = InputValidator.readInt(scanner, "How many shares? ");
        
        try {
            tradingService.sellStock(loggedInUser, market, ticker, qty);
            userService.saveUsers();
        } catch (StockNotFoundException | IllegalArgumentException e) {
            System.out.println("Uh oh! " + e.getMessage());
        }
    }

    // Prints out every trade they've ever made
    private static void viewTransactions() {
        System.out.println("\n--- Your Trade History ---");
        if (loggedInUser.getPortfolio().getTransactions().isEmpty()) {
            System.out.println("Looks pretty empty in here. You haven't made any trades yet!");
        } else {
            for (Transaction t : loggedInUser.getPortfolio().getTransactions()) {
                System.out.println(t);
            }
        }
    }

    // Lets them look up the current price of a specific company
    private static void searchStock() {
        System.out.print("Type the ticker symbol you're looking for: ");
        String ticker = scanner.nextLine();
        try {
            System.out.println(market.getStock(ticker));
        } catch (StockNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
}
