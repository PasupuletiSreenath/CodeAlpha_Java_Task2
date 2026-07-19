package repository;

import model.Stock;
import model.User;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

// This class is basically our database. It saves everything to .dat files on the hard drive
// so that when you close the program and open it again tomorrow, all your money and stocks are still there!
public class FileDataRepository {
    // These are the actual files where we save the data.
    private static final String USERS_FILE = "../data/users.dat";
    private static final String STOCKS_FILE = "../data/stocks.dat";

    // Grab all the users and save them into the users file.
    public static void saveUsers(Map<String, User> users) {
        saveToFile(USERS_FILE, users);
    }

    // Read the users file and load it back into the program when it starts.
    @SuppressWarnings("unchecked")
    public static Map<String, User> loadUsers() {
        Object obj = loadFromFile(USERS_FILE);
        if (obj instanceof Map) {
            return (Map<String, User>) obj;
        }
        // If there's no file yet, just start fresh with a blank map.
        return new HashMap<>();
    }

    // Same thing as users, but for the stock market prices.
    public static void saveStocks(Map<String, Stock> stocks) {
        saveToFile(STOCKS_FILE, stocks);
    }

    // Load up the stock prices from the last time we played.
    @SuppressWarnings("unchecked")
    public static Map<String, Stock> loadStocks() {
        Object obj = loadFromFile(STOCKS_FILE);
        if (obj instanceof Map) {
            return (Map<String, Stock>) obj;
        }
        return null;
    }

    // A helper method that does the actual heavy lifting of saving objects to a file.
    private static void saveToFile(String filepath, Object data) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filepath))) {
            oos.writeObject(data);
        } catch (IOException e) {
            System.err.println("Yikes, couldn't save to " + filepath + "! Here's why: " + e.getMessage());
        }
    }

    // A helper method that reads the file back into objects we can use.
    private static Object loadFromFile(String filepath) {
        File file = new File(filepath);
        if (!file.exists()) return null;
        
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Uh oh, couldn't load from " + filepath + ". Error: " + e.getMessage());
        }
        return null;
    }
}
