package com.intellect.database.mysql.advanced;

import java.sql.*;

/**
 * MYSQL INDEXES EXAMPLE
 * 
 * Demonstrates index usage and query optimization
 * 
 * Analogy: Book index - find page number instantly vs reading entire book
 */
public class IndexExample {
    
    private static final String URL = "jdbc:mysql://localhost:3306/testdb";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "password";
    
    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD)) {
            // Create table
            createTable(conn);
            
            // Insert sample data
            insertData(conn);
            
            // Create index
            createIndex(conn);
            
            // Compare query performance
            comparePerformance(conn);
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    private static void createTable(Connection conn) throws SQLException {
        String sql = """
            CREATE TABLE IF NOT EXISTS users (
                id INT PRIMARY KEY AUTO_INCREMENT,
                email VARCHAR(255),
                name VARCHAR(255),
                age INT
            )
            """;
        try (Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("Table created");
        }
    }
    
    private static void insertData(Connection conn) throws SQLException {
        String sql = "INSERT INTO users (email, name, age) VALUES (?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            for (int i = 1; i <= 10000; i++) {
                pstmt.setString(1, "user" + i + "@example.com");
                pstmt.setString(2, "User " + i);
                pstmt.setInt(3, 20 + (i % 50));
                pstmt.addBatch();
            }
            pstmt.executeBatch();
            System.out.println("Data inserted");
        }
    }
    
    private static void createIndex(Connection conn) throws SQLException {
        String sql = "CREATE INDEX idx_email ON users(email)";
        try (Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("Index created on email");
        }
    }
    
    private static void comparePerformance(Connection conn) throws SQLException {
        // Query without index (on name - no index)
        long start = System.currentTimeMillis();
        String sql1 = "SELECT * FROM users WHERE name = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql1)) {
            pstmt.setString(1, "User 5000");
            pstmt.executeQuery();
        }
        long time1 = System.currentTimeMillis() - start;
        
        // Query with index (on email - has index)
        start = System.currentTimeMillis();
        String sql2 = "SELECT * FROM users WHERE email = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql2)) {
            pstmt.setString(1, "user5000@example.com");
            pstmt.executeQuery();
        }
        long time2 = System.currentTimeMillis() - start;
        
        System.out.println("Query without index (name): " + time1 + "ms");
        System.out.println("Query with index (email): " + time2 + "ms");
        System.out.println("Speedup: " + (time1 / (double) time2) + "x faster with index!");
    }
}

/**
 * KEY POINTS:
 * 
 * 1. Indexes speed up SELECT queries
 * 2. Indexes slow down INSERT/UPDATE/DELETE
 * 3. Use indexes on frequently queried columns
 * 4. EXPLAIN shows query execution plan
 */

