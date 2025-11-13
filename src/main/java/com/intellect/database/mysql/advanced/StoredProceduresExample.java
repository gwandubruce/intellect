package com.intellect.database.mysql.advanced;

import java.sql.*;

/**
 * STORED PROCEDURES - Database Logic
 * 
 * Demonstrates calling and creating stored procedures in MySQL
 * 
 * Benefits:
 * - Encapsulate business logic in database
 * - Reduce network traffic
 * - Improve performance
 * - Centralize logic
 */
public class StoredProceduresExample {
    
    private static final String URL = "jdbc:mysql://localhost:3306/testdb";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "password";
    
    /**
     * Create stored procedure
     */
    public static void createStoredProcedure() throws SQLException {
        try (Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD)) {
            String sql = """
                CREATE PROCEDURE GetUserById(IN userId INT)
                BEGIN
                    SELECT * FROM users WHERE id = userId;
                END
                """;
            
            try (Statement stmt = conn.createStatement()) {
                stmt.execute(sql);
                System.out.println("Stored procedure created");
            }
        }
    }
    
    /**
     * Call stored procedure with IN parameter
     */
    public static void callStoredProcedureWithIn() throws SQLException {
        try (Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD)) {
            String sql = "{CALL GetUserById(?)}";
            
            try (CallableStatement cstmt = conn.prepareCall(sql)) {
                cstmt.setInt(1, 1);  // Set IN parameter
                
                ResultSet rs = cstmt.executeQuery();
                while (rs.next()) {
                    System.out.println("User: " + rs.getString("name"));
                }
            }
        }
    }
    
    /**
     * Call stored procedure with OUT parameter
     */
    public static void callStoredProcedureWithOut() throws SQLException {
        try (Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD)) {
            // Create procedure with OUT parameter
            String createProc = """
                CREATE PROCEDURE GetUserCount(OUT userCount INT)
                BEGIN
                    SELECT COUNT(*) INTO userCount FROM users;
                END
                """;
            
            try (Statement stmt = conn.createStatement()) {
                stmt.execute("DROP PROCEDURE IF EXISTS GetUserCount");
                stmt.execute(createProc);
            }
            
            // Call procedure
            String sql = "{CALL GetUserCount(?)}";
            try (CallableStatement cstmt = conn.prepareCall(sql)) {
                cstmt.registerOutParameter(1, Types.INTEGER);
                cstmt.execute();
                
                int count = cstmt.getInt(1);
                System.out.println("User count: " + count);
            }
        }
    }
    
    /**
     * Call stored procedure with INOUT parameter
     */
    public static void callStoredProcedureWithInOut() throws SQLException {
        try (Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD)) {
            // Create procedure with INOUT parameter
            String createProc = """
                CREATE PROCEDURE IncrementCounter(INOUT counter INT)
                BEGIN
                    SET counter = counter + 1;
                END
                """;
            
            try (Statement stmt = conn.createStatement()) {
                stmt.execute("DROP PROCEDURE IF EXISTS IncrementCounter");
                stmt.execute(createProc);
            }
            
            // Call procedure
            String sql = "{CALL IncrementCounter(?)}";
            try (CallableStatement cstmt = conn.prepareCall(sql)) {
                cstmt.setInt(1, 5);  // Set IN value
                cstmt.registerOutParameter(1, Types.INTEGER);
                cstmt.execute();
                
                int result = cstmt.getInt(1);
                System.out.println("Result: " + result);  // Should be 6
            }
        }
    }
    
    /**
     * Complex stored procedure example
     */
    public static void createComplexProcedure() throws SQLException {
        try (Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD)) {
            String sql = """
                CREATE PROCEDURE TransferMoney(
                    IN fromAccount INT,
                    IN toAccount INT,
                    IN amount DECIMAL(10,2),
                    OUT success BOOLEAN
                )
                BEGIN
                    DECLARE EXIT HANDLER FOR SQLEXCEPTION
                    BEGIN
                        ROLLBACK;
                        SET success = FALSE;
                    END;
                    
                    START TRANSACTION;
                    
                    UPDATE accounts SET balance = balance - amount 
                    WHERE id = fromAccount;
                    
                    UPDATE accounts SET balance = balance + amount 
                    WHERE id = toAccount;
                    
                    COMMIT;
                    SET success = TRUE;
                END
                """;
            
            try (Statement stmt = conn.createStatement()) {
                stmt.execute("DROP PROCEDURE IF EXISTS TransferMoney");
                stmt.execute(sql);
                System.out.println("Complex stored procedure created");
            }
        }
    }
    
    /**
     * Call complex stored procedure
     */
    public static void callTransferMoney() throws SQLException {
        try (Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD)) {
            String sql = "{CALL TransferMoney(?, ?, ?, ?)}";
            
            try (CallableStatement cstmt = conn.prepareCall(sql)) {
                cstmt.setInt(1, 1);  // fromAccount
                cstmt.setInt(2, 2);  // toAccount
                cstmt.setDouble(3, 100.0);  // amount
                cstmt.registerOutParameter(4, Types.BOOLEAN);
                
                cstmt.execute();
                
                boolean success = cstmt.getBoolean(4);
                System.out.println("Transfer successful: " + success);
            }
        }
    }
    
    public static void main(String[] args) {
        try {
            System.out.println("=== Stored Procedures ===\n");
            createStoredProcedure();
            callStoredProcedureWithIn();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

/**
 * KEY CONCEPTS:
 * 
 * STORED PROCEDURE PARAMETERS:
 * 
 * - IN: Input parameter (default)
 * - OUT: Output parameter
 * - INOUT: Both input and output
 * 
 * CALLING STORED PROCEDURES:
 * 
 * 1. Use CallableStatement
 * 2. Use {CALL procedure_name(?)} syntax
 * 3. Set IN parameters with setXXX()
 * 4. Register OUT parameters with registerOutParameter()
 * 5. Execute and retrieve OUT parameters
 * 
 * BENEFITS:
 * 
 * 1. Performance - Logic in database
 * 2. Security - Encapsulate sensitive operations
 * 3. Reusability - Share logic across applications
 * 4. Maintainability - Centralize business logic
 * 
 * DRAWBACKS:
 * 
 * 1. Database-specific (not portable)
 * 2. Harder to test
 * 3. Version control challenges
 * 4. Debugging difficulties
 * 
 * BEST PRACTICES:
 * 
 * 1. Use for complex database operations
 * 2. Document procedures well
 * 3. Handle errors properly
 * 4. Use transactions appropriately
 * 5. Avoid business logic in procedures
 */

