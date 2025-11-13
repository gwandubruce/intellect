package com.intellect.designpatterns.creational.singleton;

/**
 * THREAD-SAFE EXAMPLE: Singleton with Lazy Initialization
 * 
 * Story: The President - Only one exists, even with multiple threads trying to create it
 * 
 * This demonstrates thread-safe singleton patterns
 */
public class ThreadSafeExample {
    
    // METHOD 1: Double-Checked Locking (Thread-safe, Lazy)
    static class DatabaseConnectionV1 {
        // volatile ensures visibility across threads
        private static volatile DatabaseConnectionV1 instance;
        
        private DatabaseConnectionV1() {
            System.out.println("Database connection created (thread-safe)");
        }
        
        public static DatabaseConnectionV1 getInstance() {
            // First check (no locking)
            if (instance == null) {
                // Synchronize only when instance is null
                synchronized (DatabaseConnectionV1.class) {
                    // Second check (double-checked locking)
                    if (instance == null) {
                        instance = new DatabaseConnectionV1();
                    }
                }
            }
            return instance;
        }
        
        public void connect() {
            System.out.println("Connected to database");
        }
    }
    
    // METHOD 2: Bill Pugh Solution (Recommended - Thread-safe, Lazy, No synchronization overhead)
    static class DatabaseConnectionV2 {
        private DatabaseConnectionV2() {
            System.out.println("Database connection created (Bill Pugh)");
        }
        
        // Inner static class - loaded only when getInstance() is called
        private static class SingletonHelper {
            private static final DatabaseConnectionV2 INSTANCE = new DatabaseConnectionV2();
        }
        
        public static DatabaseConnectionV2 getInstance() {
            // JVM ensures thread-safety for class loading
            return SingletonHelper.INSTANCE;
        }
        
        public void connect() {
            System.out.println("Connected to database");
        }
    }
    
    // METHOD 3: Enum Singleton (Best for Java - Thread-safe, Serialization-safe)
    enum DatabaseConnectionV3 {
        INSTANCE;  // Single enum value = singleton
        
        public void connect() {
            System.out.println("Connected to database (Enum singleton)");
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Method 1: Double-Checked Locking ===");
        DatabaseConnectionV1 db1 = DatabaseConnectionV1.getInstance();
        DatabaseConnectionV1 db2 = DatabaseConnectionV1.getInstance();
        System.out.println("Same instance: " + (db1 == db2));
        
        System.out.println("\n=== Method 2: Bill Pugh (Recommended) ===");
        DatabaseConnectionV2 db3 = DatabaseConnectionV2.getInstance();
        DatabaseConnectionV2 db4 = DatabaseConnectionV2.getInstance();
        System.out.println("Same instance: " + (db3 == db4));
        
        System.out.println("\n=== Method 3: Enum (Best) ===");
        DatabaseConnectionV3 db5 = DatabaseConnectionV3.INSTANCE;
        DatabaseConnectionV3 db6 = DatabaseConnectionV3.INSTANCE;
        System.out.println("Same instance: " + (db5 == db6));
        db5.connect();
    }
}

/**
 * COMPARISON:
 * 
 * 1. Double-Checked Locking: Thread-safe, lazy, but complex
 * 2. Bill Pugh: Thread-safe, lazy, simple, recommended
 * 3. Enum: Thread-safe, serialization-safe, simplest, best choice
 * 
 * RECOMMENDATION: Use Enum for singleton in Java!
 */

