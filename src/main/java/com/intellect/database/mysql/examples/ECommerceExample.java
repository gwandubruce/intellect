package com.intellect.database.mysql.examples;

import java.sql.*;

/**
 * REAL-WORLD MYSQL EXAMPLE: E-Commerce Database
 * 
 * Demonstrates realistic database operations
 */
public class ECommerceExample {
    
    private static final String URL = "jdbc:mysql://localhost:3306/ecommerce";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "password";
    
    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD)) {
            // Create tables
            createTables(conn);
            
            // Insert sample data
            insertSampleData(conn);
            
            // Complex query: Get order summary
            getOrderSummary(conn, 1);
            
        } catch (SQLException e) {
            System.err.println("Database error: " + e.getMessage());
        }
    }
    
    private static void createTables(Connection conn) throws SQLException {
        // Create customers table
        String customersSQL = """
            CREATE TABLE IF NOT EXISTS customers (
                id INT PRIMARY KEY AUTO_INCREMENT,
                name VARCHAR(255) NOT NULL,
                email VARCHAR(255) UNIQUE NOT NULL,
                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
            )
            """;
        
        // Create orders table
        String ordersSQL = """
            CREATE TABLE IF NOT EXISTS orders (
                id INT PRIMARY KEY AUTO_INCREMENT,
                customer_id INT,
                total_amount DECIMAL(10, 2),
                status VARCHAR(50),
                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                FOREIGN KEY (customer_id) REFERENCES customers(id)
            )
            """;
        
        // Create order_items table
        String orderItemsSQL = """
            CREATE TABLE IF NOT EXISTS order_items (
                id INT PRIMARY KEY AUTO_INCREMENT,
                order_id INT,
                product_name VARCHAR(255),
                quantity INT,
                price DECIMAL(10, 2),
                FOREIGN KEY (order_id) REFERENCES orders(id)
            )
            """;
        
        try (Statement stmt = conn.createStatement()) {
            stmt.execute(customersSQL);
            stmt.execute(ordersSQL);
            stmt.execute(orderItemsSQL);
            System.out.println("Tables created successfully");
        }
    }
    
    private static void insertSampleData(Connection conn) throws SQLException {
        // Insert customer
        String customerSQL = "INSERT INTO customers (name, email) VALUES (?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(customerSQL, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, "John Doe");
            pstmt.setString(2, "john@example.com");
            pstmt.executeUpdate();
            
            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                int customerId = rs.getInt(1);
                System.out.println("Customer created with ID: " + customerId);
            }
        }
    }
    
    private static void getOrderSummary(Connection conn, int orderId) throws SQLException {
        String sql = """
            SELECT 
                o.id,
                c.name AS customer_name,
                o.total_amount,
                o.status,
                COUNT(oi.id) AS item_count
            FROM orders o
            JOIN customers c ON o.customer_id = c.id
            LEFT JOIN order_items oi ON o.id = oi.order_id
            WHERE o.id = ?
            GROUP BY o.id, c.name, o.total_amount, o.status
            """;
        
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, orderId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                System.out.println("Order Summary:");
                System.out.println("Order ID: " + rs.getInt("id"));
                System.out.println("Customer: " + rs.getString("customer_name"));
                System.out.println("Total: $" + rs.getDouble("total_amount"));
                System.out.println("Status: " + rs.getString("status"));
                System.out.println("Items: " + rs.getInt("item_count"));
            }
        }
    }
}

/**
 * KEY CONCEPTS DEMONSTRATED:
 * 
 * 1. Foreign keys and relationships
 * 2. JOIN operations
 * 3. Aggregation (COUNT, SUM)
 * 4. Prepared statements
 * 5. Generated keys
 */

