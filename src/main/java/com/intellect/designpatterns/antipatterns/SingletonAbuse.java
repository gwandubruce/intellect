package com.intellect.designpatterns.antipatterns;

/**
 * ANTI-PATTERN: Singleton Abuse
 * 
 * Problem: Using Singleton pattern when it's not needed or appropriate
 * 
 * Common mistakes:
 * - Using singleton for everything (global state)
 * - Using singleton for utility classes
 * - Using singleton to avoid passing parameters
 * - Using singleton for testability issues
 */
public class SingletonAbuse {
    
    // ❌ BAD: Singleton for utility class (not needed)
    static class MathUtils {
        private static MathUtils instance;
        
        private MathUtils() {}
        
        public static MathUtils getInstance() {
            if (instance == null) {
                instance = new MathUtils();
            }
            return instance;
        }
        
        // ❌ PROBLEM: These are stateless utility methods
        // Don't need singleton - should be static methods
        public int add(int a, int b) {
            return a + b;
        }
        
        public int multiply(int a, int b) {
            return a * b;
        }
    }
    
    // ❌ BAD: Singleton to avoid passing parameters
    static class UserPreferences {
        private static UserPreferences instance;
        private String theme;
        private String language;
        
        private UserPreferences() {}
        
        public static UserPreferences getInstance() {
            if (instance == null) {
                instance = new UserPreferences();
            }
            return instance;
        }
        
        // ❌ PROBLEM: Global state - hard to test, can't have multiple instances
        public void setTheme(String theme) {
            this.theme = theme;
        }
        
        public String getTheme() {
            return theme;
        }
    }
    
    // ❌ BAD: Singleton for everything
    static class DatabaseConnection {
        private static DatabaseConnection instance;
        
        private DatabaseConnection() {}
        
        public static DatabaseConnection getInstance() {
            if (instance == null) {
                instance = new DatabaseConnection();
            }
            return instance;
        }
        
        // ❌ PROBLEM: Can't have multiple connections
        // ❌ PROBLEM: Hard to test with mock connections
        // ❌ PROBLEM: Thread safety issues
        public void connect() {
            System.out.println("Connecting to database...");
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Singleton Abuse Examples ===");
        
        // ❌ PROBLEM: Using singleton for stateless utility
        MathUtils math = MathUtils.getInstance();
        System.out.println("2 + 3 = " + math.add(2, 3));
        // Should be: MathUtils.add(2, 3) - static method
        
        // ❌ PROBLEM: Global state - affects all code
        UserPreferences prefs = UserPreferences.getInstance();
        prefs.setTheme("dark");
        // All code now sees "dark" theme - can't test with different themes
        
        // ❌ PROBLEM: Can't have multiple connections
        DatabaseConnection db = DatabaseConnection.getInstance();
        db.connect();
        // Can't test with mock database
        
        System.out.println("\n=== Why This is Bad ===");
        System.out.println("1. Global State: Hard to test, can't have multiple instances");
        System.out.println("2. Hidden Dependencies: Dependencies not explicit");
        System.out.println("3. Thread Safety: Need synchronization");
        System.out.println("4. Testability: Hard to mock and test");
        System.out.println("5. Flexibility: Can't substitute implementations");
    }
}

/**
 * SOLUTIONS:
 * 
 * 1. Use static methods for stateless utilities
 * 2. Use dependency injection instead of singleton
 * 3. Pass dependencies as parameters
 * 4. Use factory pattern for object creation
 * 5. Only use singleton when you truly need one instance
 */

