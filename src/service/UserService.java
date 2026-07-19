package service;

import model.User;
import repository.FileDataRepository;

import java.util.Map;

// This service is in charge of handling the people using our app.
// It deals with creating new accounts and checking passwords when they log in.
public class UserService {
    // This map holds everyone who has registered on the platform
    private Map<String, User> users;

    public UserService() {
        // As soon as the app starts, we load up all the registered users from our file
        users = FileDataRepository.loadUsers();
    }

    // Tries to create a brand new account for someone.
    public boolean register(String username, String password) {
        // First check if somebody already took that name
        if (users.containsKey(username)) {
            System.out.println("Oops, that username is already taken! Try another one.");
            return false;
        }
        
        // Give new users a sweet $10,000 bonus to start trading with!
        users.put(username, new User(username, password, 10000.0)); 
        
        // Save them to the file immediately
        saveUsers();
        System.out.println("Awesome, you're registered! We've deposited $10,000 virtual cash into your account.");
        return true;
    }

    // Checks if the username exists and the password matches.
    public User login(String username, String password) {
        User user = users.get(username);
        if (user != null && user.getPassword().equals(password)) {
            // Password matches, log them in!
            return user;
        }
        // Something was wrong
        return null;
    }

    // We call this to backup the user data to the hard drive.
    public void saveUsers() {
        FileDataRepository.saveUsers(users);
    }
}
