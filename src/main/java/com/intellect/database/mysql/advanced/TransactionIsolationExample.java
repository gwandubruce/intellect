package com.intellect.database.mysql.advanced;

import java.sql.*;

/**
 * TRANSACTION ISOLATION LEVELS
 * 
 * Demonstrates different isolation levels and their effects
 * 
 * Isolation Levels (from lowest to highest):
 * 1. READ_UNCOMMITTED - Dirty reads allowed
 * 2. READ_COMMITTED - Prevents dirty reads (default for most DBs)
 * 3. REPEATABLE_READ - Prevents non-repeatable reads (MySQL default)
 * 4. SERIALIZABLE - Highest isolation, prevents all anomalies
 * 
 * Transaction Anomalies:
 * - Dirty Read: Read uncommitted data
 * - Non-repeatable Read: Different values in same transaction
 * - Phantom Read: New rows appear in subsequent reads
 */
public class TransactionIsolationExample {
    
    private static final String URL = "jdbc:mysql://localhost:3306/testdb";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "password";
    
    /**
     * Demonstrate READ_UNCOMMITTED (lowest isolation)
     */
    public static void demonstrateReadUncommitted() throws SQLException {
        try (Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD)) {
            conn.setTransactionIsolation(Connection.TRANSACTION_READ_UNCOMMITTED);
            conn.setAutoCommit(false);
            
            // Transaction 1: Update but don't commit
            try (PreparedStatement stmt = conn.prepareStatement(
                    "UPDATE accounts SET balance = balance - 100 WHERE id = 1")) {
                stmt.executeUpdate();
                // Don't commit - simulate dirty read scenario
            }
            
            // Transaction 2: Can read uncommitted data (dirty read)
            try (Connection conn2 = DriverManager.getConnection(URL, USERNAME, PASSWORD)) {
                conn2.setTransactionIsolation(Connection.TRANSACTION_READ_UNCOMMITTED);
                conn2.setAutoCommit(false);
                
                try (PreparedStatement stmt = conn2.prepareStatement(
                        "SELECT balance FROM accounts WHERE id = 1")) {
                    ResultSet rs = stmt.executeQuery();
                    if (rs.next()) {
                        System.out.println("Read uncommitted balance: " + rs.getDouble("balance"));
                    }
                }
            }
        }
    }
    
    /**
     * Demonstrate READ_COMMITTED (prevents dirty reads)
     */
    public static void demonstrateReadCommitted() throws SQLException {
        try (Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD)) {
            conn.setTransactionIsolation(Connection.TRANSACTION_READ_COMMITTED);
            conn.setAutoCommit(false);
            
            // Can only read committed data
            // Non-repeatable reads still possible
        }
    }
    
    /**
     * Demonstrate REPEATABLE_READ (prevents non-repeatable reads)
     */
    public static void demonstrateRepeatableRead() throws SQLException {
        try (Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD)) {
            conn.setTransactionIsolation(Connection.TRANSACTION_REPEATABLE_READ);
            conn.setAutoCommit(false);
            
            // First read
            double balance1 = readBalance(conn, 1);
            
            // Another transaction updates balance
            // ...
            
            // Second read - same value (repeatable)
            double balance2 = readBalance(conn, 1);
            
            // balance1 == balance2 (guaranteed)
        }
    }
    
    /**
     * Demonstrate SERIALIZABLE (highest isolation)
     */
    public static void demonstrateSerializable() throws SQLException {
        try (Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD)) {
            conn.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
            conn.setAutoCommit(false);
            
            // Transactions execute serially
            // Prevents all anomalies but lowest concurrency
        }
    }
    
    /**
     * Deadlock example and handling
     */
    public static void demonstrateDeadlock() throws SQLException {
        Connection conn1 = DriverManager.getConnection(URL, USERNAME, PASSWORD);
        Connection conn2 = DriverManager.getConnection(URL, USERNAME, PASSWORD);
        
        conn1.setAutoCommit(false);
        conn2.setAutoCommit(false);
        
        try {
            // Transaction 1: Lock account 1, then account 2
            try (PreparedStatement stmt = conn1.prepareStatement(
                    "SELECT * FROM accounts WHERE id = 1 FOR UPDATE")) {
                stmt.executeQuery();
            }
            
            // Transaction 2: Lock account 2, then account 1 (deadlock!)
            try (PreparedStatement stmt = conn2.prepareStatement(
                    "SELECT * FROM accounts WHERE id = 2 FOR UPDATE")) {
                stmt.executeQuery();
            }
            
            // Deadlock will occur - MySQL will detect and rollback one transaction
            
        } catch (SQLException e) {
            if (e.getErrorCode() == 1213) {  // Deadlock error code
                System.out.println("Deadlock detected, retrying...");
                // Retry logic
            }
        } finally {
            conn1.rollback();
            conn2.rollback();
            conn1.close();
            conn2.close();
        }
    }
    
    /**
     * Savepoint example - Partial rollback
     */
    public static void demonstrateSavepoint() throws SQLException {
        try (Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD)) {
            conn.setAutoCommit(false);
            
            // First operation
            updateBalance(conn, 1, -100);
            
            // Create savepoint
            Savepoint savepoint = conn.setSavepoint("after_first_update");
            
            // Second operation
            updateBalance(conn, 2, 100);
            
            // Rollback to savepoint (undo second operation only)
            conn.rollback(savepoint);
            
            // Commit first operation
            conn.commit();
        }
    }
    
    private static double readBalance(Connection conn, int accountId) throws SQLException {
        try (PreparedStatement stmt = conn.prepareStatement(
                "SELECT balance FROM accounts WHERE id = ?")) {
            stmt.setInt(1, accountId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getDouble("balance");
            }
        }
        return 0;
    }
    
    private static void updateBalance(Connection conn, int accountId, double amount) 
            throws SQLException {
        try (PreparedStatement stmt = conn.prepareStatement(
                "UPDATE accounts SET balance = balance + ? WHERE id = ?")) {
            stmt.setDouble(1, amount);
            stmt.setInt(2, accountId);
            stmt.executeUpdate();
        }
    }
    
    public static void main(String[] args) {
        try {
            System.out.println("=== Transaction Isolation Levels ===\n");
            System.out.println("1. READ_UNCOMMITTED - Lowest isolation, dirty reads possible");
            System.out.println("2. READ_COMMITTED - Prevents dirty reads (default)");
            System.out.println("3. REPEATABLE_READ - Prevents non-repeatable reads (MySQL default)");
            System.out.println("4. SERIALIZABLE - Highest isolation, prevents all anomalies");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

/**
 * KEY CONCEPTS:
 * 
 * ISOLATION LEVELS:
 * 
 * 1. READ_UNCOMMITTED
 *    - Lowest isolation
 *    - Dirty reads possible
 *    - Best performance
 *    - Use case: Read-only analytics
 * 
 * 2. READ_COMMITTED
 *    - Prevents dirty reads
 *    - Non-repeatable reads possible
 *    - Default for PostgreSQL, Oracle
 *    - Use case: Most applications
 * 
 * 3. REPEATABLE_READ
 *    - Prevents dirty and non-repeatable reads
 *    - Phantom reads possible
 *    - Default for MySQL InnoDB
 *    - Use case: Financial transactions
 * 
 * 4. SERIALIZABLE
 *    - Highest isolation
 *    - Prevents all anomalies
 *    - Lowest concurrency
 *    - Use case: Critical operations
 * 
 * TRANSACTION ANOMALIES:
 * 
 * - Dirty Read: Read uncommitted data from another transaction
 * - Non-repeatable Read: Same query returns different results
 * - Phantom Read: New rows appear in subsequent reads
 * 
 * BEST PRACTICES:
 * 
 * 1. Use lowest isolation level that meets requirements
 * 2. Understand trade-offs between isolation and concurrency
 * 3. Handle deadlocks with retry logic
 * 4. Use savepoints for partial rollbacks
 * 5. Keep transactions short
 * 6. Use appropriate locking strategies
 */

