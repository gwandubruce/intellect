package com.intellect.database.mysql.basics;

import java.sql.*;

/**
 * JDBC BASICS - The Database Translator
 * 
 * Analogy: JDBC = Translator between Java and SQL
 * - Java code (you) speaks Java
 * - Database speaks SQL
 * - JDBC translates between them
 * 
 * Connection Flow:
 * 1. Load driver (translator)
 * 2. Connect to database (open door)
 * 3. Create statement (prepare question)
 * 4. Execute query (ask question)
 * 5. Process results (get answer)
 * 6. Close connection (close door)
 */
public class JDBCExample {
    
    // Database connection parameters
    private static final String URL = "jdbc:mysql://localhost:3306/testdb";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "password";
    
    public static void main(String[] args) {
        // Example 1: Basic connection and query
        basicQuery();
        
        // Example 2: Prepared statement (prevents SQL injection)
        preparedStatementExample();
        
        // Example 3: Transaction example
        transactionExample();
    }
    
    /**
     * Basic JDBC query example
     */
    public static void basicQuery() {
        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;
        
        try {
            // Step 1: Load driver (Java 6+ auto-loads)
            // Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Step 2: Establish connection
            connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("Connected to database!");
            
            // Step 3: Create statement
            statement = connection.createStatement();
            
            // Step 4: Execute query
            String sql = "SELECT id, name, email FROM users";
            resultSet = statement.executeQuery(sql);
            
            // Step 5: Process results
            System.out.println("\nUsers:");
            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                String email = resultSet.getString("email");
                System.out.println("ID: " + id + ", Name: " + name + ", Email: " + email);
            }
            
        } catch (SQLException e) {
            System.err.println("Database error: " + e.getMessage());
        } finally {
            // Step 6: Close resources (important!)
            closeResources(connection, statement, resultSet);
        }
    }
    
    /**
     * Prepared Statement - Prevents SQL injection
     * 
     * Analogy: Fill-in-the-blank form vs writing new letter each time
     */
    public static void preparedStatementExample() {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        
        try {
            connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            
            // Prepared statement with placeholder (?)
            String sql = "INSERT INTO users (name, email) VALUES (?, ?)";
            preparedStatement = connection.prepareStatement(sql);
            
            // Set parameters (safe - prevents SQL injection)
            preparedStatement.setString(1, "John Doe");
            preparedStatement.setString(2, "john@example.com");
            
            // Execute
            int rowsAffected = preparedStatement.executeUpdate();
            System.out.println("\nInserted " + rowsAffected + " row(s)");
            
            // Reuse with different parameters
            preparedStatement.setString(1, "Jane Smith");
            preparedStatement.setString(2, "jane@example.com");
            rowsAffected = preparedStatement.executeUpdate();
            System.out.println("Inserted " + rowsAffected + " row(s)");
            
        } catch (SQLException e) {
            System.err.println("Database error: " + e.getMessage());
        } finally {
            closeResources(connection, preparedStatement, null);
        }
    }
    
    /**
     * Transaction Example - All or Nothing
     * 
     * Analogy: Bank transfer - both accounts must update or neither
     */
    public static void transactionExample() {
        Connection connection = null;
        PreparedStatement stmt1 = null;
        PreparedStatement stmt2 = null;
        
        try {
            connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            
            // Disable auto-commit to start transaction
            connection.setAutoCommit(false);
            
            // Transfer $100 from account 1 to account 2
            int fromAccount = 1;
            int toAccount = 2;
            double amount = 100.0;
            
            // Debit from account 1
            String sql1 = "UPDATE accounts SET balance = balance - ? WHERE id = ?";
            stmt1 = connection.prepareStatement(sql1);
            stmt1.setDouble(1, amount);
            stmt1.setInt(2, fromAccount);
            stmt1.executeUpdate();
            
            // Credit to account 2
            String sql2 = "UPDATE accounts SET balance = balance + ? WHERE id = ?";
            stmt2 = connection.prepareStatement(sql2);
            stmt2.setDouble(1, amount);
            stmt2.setInt(2, toAccount);
            stmt2.executeUpdate();
            
            // Commit transaction (both updates succeed)
            connection.commit();
            System.out.println("\nTransaction completed successfully!");
            
        } catch (SQLException e) {
            // Rollback on error (both updates fail)
            try {
                if (connection != null) {
                    connection.rollback();
                    System.out.println("Transaction rolled back due to error");
                }
            } catch (SQLException rollbackEx) {
                System.err.println("Rollback error: " + rollbackEx.getMessage());
            }
            System.err.println("Transaction error: " + e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.setAutoCommit(true);  // Re-enable auto-commit
                }
            } catch (SQLException e) {
                System.err.println("Error resetting auto-commit: " + e.getMessage());
            }
            closeResources(connection, stmt1, null);
            closeResources(null, stmt2, null);
        }
    }
    
    /**
     * Helper method to close resources
     */
    private static void closeResources(Connection conn, Statement stmt, ResultSet rs) {
        try {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
            if (conn != null) conn.close();
        } catch (SQLException e) {
            System.err.println("Error closing resources: " + e.getMessage());
        }
    }
}

/**
 * KEY CONCEPTS:
 * 
 * 1. Connection: Link to database
 * 2. Statement: SQL command executor
 * 3. PreparedStatement: Pre-compiled, prevents SQL injection
 * 4. ResultSet: Query results
 * 5. Transaction: All-or-nothing operations (ACID)
 * 6. Always close resources in finally block!
 */

