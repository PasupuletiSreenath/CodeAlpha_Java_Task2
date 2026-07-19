package util;

import java.util.InputMismatchException;
import java.util.Scanner;

// This is a little helper class so the app doesn't immediately crash if the user accidentally types 
// letters when they were supposed to type a number.
public class InputValidator {
    
    // Safely reads a whole number from the keyboard.
    public static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int val = scanner.nextInt();
                scanner.nextLine(); // Clear out the enter key
                return val;
            } catch (InputMismatchException e) {
                System.out.println("Oops, that doesn't look like a valid integer. Try again!");
                scanner.nextLine(); // Throw away the bad input
            }
        }
    }

    // Safely reads a decimal number (like for money) from the keyboard.
    public static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double val = scanner.nextDouble();
                scanner.nextLine(); // Clear out the enter key
                return val;
            } catch (InputMismatchException e) {
                System.out.println("Oops, that doesn't look like a valid number. Please try again!");
                scanner.nextLine(); // Throw away the bad input
            }
        }
    }
}
