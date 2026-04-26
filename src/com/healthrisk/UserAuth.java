package com.healthrisk;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
/**
 * Module 1: User registration and login.
 * Stores registered users in an ArrayList and authenticates by email/password.
 */
public class UserAuth {
    private final List<User> users = new ArrayList<>();
    private final Scanner scanner;
    public UserAuth(Scanner scanner) {
        this.scanner = scanner;
    }
    /**
     * Registers a new user after reading name, age, gender, email, and password from the console.
     *
     * @return true if registration succeeded, false if email already exists or input is invalid
     */
    public boolean registerUser() {
        System.out.println("\n--- User Registration ---");
        System.out.print("Enter full name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter age: ");
        int age = readPositiveInt();
        if (age < 0) {
            System.out.println("Invalid age. Registration cancelled.");
            return false;
        }
        System.out.print("Enter gender (e.g. M/F/Other): ");
        String gender = scanner.nextLine().trim();
        System.out.print("Enter email: ");
        String email = scanner.nextLine().trim().toLowerCase();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
            System.out.println("Name, email, and password cannot be empty.");
            return false;
        }
        if (findUserByEmail(email) != null) {
            System.out.println("An account with this email already exists.");
            return false;
        }
        users.add(new User(name, age, gender, email, password));
        System.out.println("Registration successful. You can now log in.");
        return true;
    }
    /**
     * Authenticates a user by email and password.
     *
     * @return the logged-in User, or null if credentials are wrong
     */
    public User loginUser() {
        System.out.println("\n--- User Login ---");
        System.out.print("Enter email: ");
        String email = scanner.nextLine().trim().toLowerCase();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        User user = findUserByEmail(email);
        if (user != null && user.getPassword().equals(password)) {
            System.out.println("Login successful. Welcome, " + user.getName() + "!");
            return user;
        }
        System.out.println("Invalid email or password.");
        return null;
    }
    private User findUserByEmail(String email) {
        for (User u : users) {
            if (u.getEmail().equalsIgnoreCase(email)) {
                return u;
            }
        }
        return null;
    }
    private int readPositiveInt() {
        try {
            String line = scanner.nextLine().trim();
            int value = Integer.parseInt(line);
            return value;
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}