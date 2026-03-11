package managers;

import models.User;
import java.io.*;
import java.util.HashMap;
import java.util.Map;

/**
 * UserManager handles user registration, login, and persistence
 */
public class UserManager {
    private static final String USERS_FILE = "data/users.dat";
    private Map<String, User> users;
    private User currentUser;
    
    public UserManager() {
        users = new HashMap<>();
        loadUsers();
    }
    
    /**
     * Register a new user
     */
    public boolean registerUser(String username, String password, String email) {
        if (username == null || username.trim().isEmpty()) {
            return false;
        }
        
        if (password == null || password.length() < 4) {
            return false;
        }
        
        if (users.containsKey(username)) {
            return false; // Username already exists
        }
        
        User newUser = new User(username, password, email);
        users.put(username, newUser);
        saveUsers();
        return true;
    }
    
    /**
     * Login a user
     */
    public boolean loginUser(String username, String password) {
        User user = users.get(username);
        if (user != null && user.getPassword().equals(password)) {
            currentUser = user;
            return true;
        }
        return false;
    }
    
    /**
     * Logout current user
     */
    public void logoutUser() {
        currentUser = null;
    }
    
    /**
     * Get the currently logged in user
     */
    public User getCurrentUser() {
        return currentUser;
    }
    
    /**
     * Check if a user is logged in
     */
    public boolean isLoggedIn() {
        return currentUser != null;
    }
    
    /**
     * Save users to file
     */
    private void saveUsers() {
        try {
            File file = new File(USERS_FILE);
            file.getParentFile().mkdirs();
            
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
                oos.writeObject(users);
            }
        } catch (IOException e) {
            System.err.println("Error saving users: " + e.getMessage());
        }
    }
    
    /**
     * Load users from file
     */
    @SuppressWarnings("unchecked")
    private void loadUsers() {
        File file = new File(USERS_FILE);
        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                users = (Map<String, User>) ois.readObject();
            } catch (IOException | ClassNotFoundException e) {
                System.err.println("Error loading users: " + e.getMessage());
                users = new HashMap<>();
            }
        }
    }
    
    /**
     * Get total number of registered users
     */
    public int getUserCount() {
        return users.size();
    }
}
