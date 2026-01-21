/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package database;

import config.config;
import java.util.List;
import java.util.Map;

/**
 *
 * @author miwa
 */
public class UserDAO {
    
    private static final config dbConfig = new config();
    
    // Initialize users table on first use
    static {
        dbConfig.createUsersTable();
    }
    
    /**
     * Register a new user
     * @param username
     * @param email
     * @param password
     * @return true if registration successful, false otherwise
     */
    public static boolean registerUser(String username, String email, String password) {
        // Hash the password before storing
        String hashedPassword = dbConfig.hashPassword(password);
        
        if (hashedPassword == null) {
            System.err.println("Error hashing password");
            return false;
        }
        
        String sql = "INSERT INTO users (username, email, password) VALUES (?, ?, ?)";
        dbConfig.addRecord(sql, username, email, hashedPassword);
        
        // Check if record was added successfully by verifying it exists
        return usernameExists(username);
    }
    
    /**
     * Check if username already exists
     * @param username
     * @return true if username exists, false otherwise
     */
    public static boolean usernameExists(String username) {
        String sql = "SELECT COUNT(*) as count FROM users WHERE username = ?";
        List<Map<String, Object>> results = dbConfig.fetchRecords(sql, username);
        
        if (!results.isEmpty()) {
            Object count = results.get(0).get("count");
            if (count instanceof Number) {
                return ((Number) count).intValue() > 0;
            }
        }
        return false;
    }
    
    /**
     * Check if email already exists
     * @param email
     * @return true if email exists, false otherwise
     */
    public static boolean emailExists(String email) {
        String sql = "SELECT COUNT(*) as count FROM users WHERE email = ?";
        List<Map<String, Object>> results = dbConfig.fetchRecords(sql, email);
        
        if (!results.isEmpty()) {
            Object count = results.get(0).get("count");
            if (count instanceof Number) {
                return ((Number) count).intValue() > 0;
            }
        }
        return false;
    }
    
    /**
     * Authenticate user login
     * @param username
     * @param password
     * @return true if credentials are valid, false otherwise
     */
    public static boolean authenticateUser(String username, String password) {
        // Hash the input password to compare with stored hash
        String hashedPassword = dbConfig.hashPassword(password);
        
        if (hashedPassword == null) {
            return false;
        }
        
        String sql = "SELECT COUNT(*) as count FROM users WHERE username = ? AND password = ?";
        List<Map<String, Object>> results = dbConfig.fetchRecords(sql, username, hashedPassword);
        
        if (!results.isEmpty()) {
            Object count = results.get(0).get("count");
            if (count instanceof Number) {
                return ((Number) count).intValue() > 0;
            }
        }
        return false;
    }
    
    /**
     * Get user ID by username
     * @param username
     * @return user ID or -1 if not found
     */
    public static int getUserId(String username) {
        String sql = "SELECT id FROM users WHERE username = ?";
        List<Map<String, Object>> results = dbConfig.fetchRecords(sql, username);
        
        if (!results.isEmpty()) {
            Object id = results.get(0).get("id");
            if (id instanceof Number) {
                return ((Number) id).intValue();
            }
        }
        return -1;
    }
    
    /**
     * Get user info by username
     * @param username
     * @return Map containing user information or null if not found
     */
    public static Map<String, Object> getUserInfo(String username) {
        String sql = "SELECT * FROM users WHERE username = ?";
        List<Map<String, Object>> results = dbConfig.fetchRecords(sql, username);
        
        if (!results.isEmpty()) {
            return results.get(0);
        }
        return null;
    }
}
