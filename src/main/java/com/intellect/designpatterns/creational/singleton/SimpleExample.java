package com.intellect.designpatterns.creational.singleton;

/**
 * SIMPLE EXAMPLE: Singleton Pattern - Eager Initialization
 * 
 * Story: The President - Only one exists, everyone accesses the same instance
 * 
 * This demonstrates the basic singleton pattern with eager initialization
 */
public class SimpleExample {
    
    // SINGLETON: Eager Initialization
    // Instance created when class is loaded
    static class DatabaseConnection {
        // Private static instance - the "one and only"
        private static final DatabaseConnection instance = new DatabaseConnection();
        
        // Private constructor - prevents external instantiation
        private DatabaseConnection() {
            System.out.println("Database connection created (only once!)");
        }
        
        // Public static method to get the instance
        public static DatabaseConnection getInstance() {
            return instance;
        }
        
        // Business methods
        public void connect() {
            System.out.println("Connected to database");
        }
        
        public void executeQuery(String query) {
            System.out.println("Executing: " + query);
        }
    }
    
    public static void main(String[] args) {
        // ❌ Cannot do this - constructor is private!
        // DatabaseConnection db1 = new DatabaseConnection();
        
        // ✅ Get the singleton instance
        DatabaseConnection db1 = DatabaseConnection.getInstance();
        DatabaseConnection db2 = DatabaseConnection.getInstance();
        DatabaseConnection db3 = DatabaseConnection.getInstance();
        
        // All references point to the SAME instance
        System.out.println("db1 == db2: " + (db1 == db2));  // true
        System.out.println("db2 == db3: " + (db2 == db3));  // true
        
        // Use the instance
        db1.connect();
        db2.executeQuery("SELECT * FROM users");
        
        // Notice: "Database connection created" printed only ONCE
    }
}

/**
 * KEY POINTS:
 * 
 * 1. Private constructor - prevents external instantiation
 * 2. Private static instance - the one and only instance
 * 3. Public static getInstance() - global access point
 * 4. All calls to getInstance() return the same instance
 */

