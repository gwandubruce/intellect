package com.intellect.designpatterns.creational.singleton;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * INTERMEDIATE EXAMPLE: Singleton with Thread Safety and Resource Management
 * 
 * Real-world scenario: Database Connection Pool Manager
 * - Thread-safe singleton
 * - Resource management (connection pool)
 * - Lazy initialization with double-check locking
 * - Configuration management
 * 
 * This demonstrates singleton in a production-ready scenario
 */
public class IntermediateExample {
    
    // Database Connection Pool Manager - Singleton
    static class DatabaseConnectionPool {
        // ✅ Thread-safe singleton with volatile
        private static volatile DatabaseConnectionPool instance;
        private static final Object lock = new Object();
        
        // Connection pool configuration
        private final int maxConnections;
        private final AtomicInteger activeConnections;
        private final String databaseUrl;
        private final String username;
        
        // ✅ Private constructor - prevents instantiation
        private DatabaseConnectionPool(String databaseUrl, String username, int maxConnections) {
            this.databaseUrl = databaseUrl;
            this.username = username;
            this.maxConnections = maxConnections;
            this.activeConnections = new AtomicInteger(0);
            System.out.println("Database Connection Pool initialized: " + databaseUrl);
        }
        
        // ✅ Thread-safe getInstance with double-check locking
        public static DatabaseConnectionPool getInstance() {
            if (instance == null) {
                synchronized (lock) {
                    if (instance == null) {
                        // Default configuration
                        instance = new DatabaseConnectionPool(
                            "jdbc:mysql://localhost:3306/mydb",
                            "admin",
                            10
                        );
                    }
                }
            }
            return instance;
        }
        
        // ✅ Overloaded method for custom configuration (first call only)
        public static DatabaseConnectionPool getInstance(String databaseUrl, String username, int maxConnections) {
            if (instance == null) {
                synchronized (lock) {
                    if (instance == null) {
                        instance = new DatabaseConnectionPool(databaseUrl, username, maxConnections);
                    }
                }
            }
            return instance;
        }
        
        // Connection management methods
        public Connection getConnection() {
            if (activeConnections.get() >= maxConnections) {
                throw new IllegalStateException("Connection pool exhausted. Max: " + maxConnections);
            }
            activeConnections.incrementAndGet();
            return new Connection(databaseUrl, username);
        }
        
        public void releaseConnection() {
            activeConnections.decrementAndGet();
        }
        
        public int getActiveConnections() {
            return activeConnections.get();
        }
        
        public int getMaxConnections() {
            return maxConnections;
        }
        
        public String getDatabaseUrl() {
            return databaseUrl;
        }
    }
    
    // Connection class
    static class Connection {
        private final String url;
        private final String username;
        private boolean closed = false;
        
        public Connection(String url, String username) {
            this.url = url;
            this.username = username;
            System.out.println("Connection created to: " + url);
        }
        
        public void executeQuery(String query) {
            if (closed) {
                throw new IllegalStateException("Connection is closed");
            }
            System.out.println("Executing query: " + query);
        }
        
        public void close() {
            if (!closed) {
                closed = true;
                System.out.println("Connection closed");
            }
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Intermediate Singleton: Database Connection Pool ===");
        
        // ✅ Same instance returned
        DatabaseConnectionPool pool1 = DatabaseConnectionPool.getInstance();
        DatabaseConnectionPool pool2 = DatabaseConnectionPool.getInstance();
        
        System.out.println("pool1 == pool2: " + (pool1 == pool2));
        System.out.println("Database URL: " + pool1.getDatabaseUrl());
        System.out.println("Max Connections: " + pool1.getMaxConnections());
        
        // Get connections from pool
        System.out.println("\n--- Getting Connections ---");
        Connection conn1 = pool1.getConnection();
        Connection conn2 = pool1.getConnection();
        System.out.println("Active connections: " + pool1.getActiveConnections());
        
        // Use connections
        conn1.executeQuery("SELECT * FROM users");
        conn2.executeQuery("SELECT * FROM orders");
        
        // Release connections
        conn1.close();
        pool1.releaseConnection();
        conn2.close();
        pool2.releaseConnection();
        System.out.println("Active connections after release: " + pool1.getActiveConnections());
        
        // ✅ Benefits:
        // 1. Single connection pool instance across application
        // 2. Thread-safe access
        // 3. Resource management (connection limits)
        // 4. Centralized configuration
    }
}

/**
 * KEY CONCEPTS:
 * 
 * 1. Thread Safety: Double-check locking pattern
 * 2. Resource Management: Connection pool limits
 * 3. Lazy Initialization: Created only when needed
 * 4. Configuration: Centralized database configuration
 * 5. Production Ready: Real-world usage pattern
 */

