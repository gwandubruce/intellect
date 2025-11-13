package com.intellect.database.mysql.advanced;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import java.sql.Connection;
import java.sql.SQLException;

/**
 * CONNECTION POOLING - Resource Management
 * 
 * Demonstrates connection pooling with HikariCP
 * 
 * Analogy: Connection pool = Taxi stand - reuse connections instead of creating new ones
 * 
 * Benefits:
 * - Reuse connections (expensive to create)
 * - Control resource usage
 * - Better performance
 * - Connection lifecycle management
 */
public class ConnectionPoolingExample {
    
    private static HikariDataSource dataSource;
    
    /**
     * Initialize HikariCP connection pool
     */
    public static void initializePool() {
        HikariConfig config = new HikariConfig();
        
        // Database connection
        config.setJdbcUrl("jdbc:mysql://localhost:3306/testdb");
        config.setUsername("root");
        config.setPassword("password");
        config.setDriverClassName("com.mysql.cj.jdbc.Driver");
        
        // Pool configuration
        config.setMinimumIdle(5);           // Minimum idle connections
        config.setMaximumPoolSize(20);      // Maximum pool size
        config.setConnectionTimeout(30000); // 30 seconds
        config.setIdleTimeout(600000);      // 10 minutes
        config.setMaxLifetime(1800000);     // 30 minutes
        config.setLeakDetectionThreshold(60000); // 60 seconds
        
        // Connection test
        config.setConnectionTestQuery("SELECT 1");
        config.setAutoCommit(true);
        
        // Performance tuning
        config.addDataSourceProperty("cachePrepStmts", "true");
        config.addDataSourceProperty("prepStmtCacheSize", "250");
        config.addDataSourceProperty("prepStmtCacheSqlLimit", "2048");
        config.addDataSourceProperty("useServerPrepStmts", "true");
        
        dataSource = new HikariDataSource(config);
    }
    
    /**
     * Get connection from pool
     */
    public static Connection getConnection() throws SQLException {
        if (dataSource == null) {
            initializePool();
        }
        return dataSource.getConnection();
    }
    
    /**
     * Close connection pool
     */
    public static void closePool() {
        if (dataSource != null) {
            dataSource.close();
        }
    }
    
    /**
     * Example usage
     */
    public static void exampleUsage() {
        try (Connection conn = getConnection()) {
            // Use connection
            // Connection is automatically returned to pool when try-with-resources closes
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Monitor pool statistics
     */
    public static void printPoolStats() {
        if (dataSource != null) {
            System.out.println("Active connections: " + dataSource.getHikariPoolMXBean().getActiveConnections());
            System.out.println("Idle connections: " + dataSource.getHikariPoolMXBean().getIdleConnections());
            System.out.println("Total connections: " + dataSource.getHikariPoolMXBean().getTotalConnections());
            System.out.println("Threads awaiting connection: " + 
                dataSource.getHikariPoolMXBean().getThreadsAwaitingConnection());
        }
    }
}

/**
 * SPRING BOOT CONFIGURATION
 * 
 * application.properties:
 * 
 * # HikariCP Configuration
 * spring.datasource.hikari.minimum-idle=5
 * spring.datasource.hikari.maximum-pool-size=20
 * spring.datasource.hikari.connection-timeout=30000
 * spring.datasource.hikari.idle-timeout=600000
 * spring.datasource.hikari.max-lifetime=1800000
 * spring.datasource.hikari.leak-detection-threshold=60000
 * 
 * # Connection pool tuning
 * spring.datasource.hikari.data-source-properties.cachePrepStmts=true
 * spring.datasource.hikari.data-source-properties.prepStmtCacheSize=250
 * spring.datasource.hikari.data-source-properties.prepStmtCacheSqlLimit=2048
 * spring.datasource.hikari.data-source-properties.useServerPrepStmts=true
 * 
 * KEY CONFIGURATION PARAMETERS:
 * 
 * minimum-idle: Minimum number of idle connections
 * maximum-pool-size: Maximum pool size
 * connection-timeout: Time to wait for connection
 * idle-timeout: Time before idle connection is removed
 * max-lifetime: Maximum connection lifetime
 * leak-detection-threshold: Detect connection leaks
 * 
 * POOL SIZING FORMULA:
 * 
 * connections = ((core_count * 2) + effective_spindle_count)
 * 
 * For example:
 * - 4 cores, 1 disk = 9 connections
 * - 8 cores, 2 disks = 18 connections
 * 
 * BEST PRACTICES:
 * 
 * 1. Size pool appropriately (not too large)
 * 2. Monitor pool statistics
 * 3. Set leak detection threshold
 * 4. Use connection validation
 * 5. Configure timeouts properly
 * 6. Enable prepared statement caching
 * 7. Close connections properly (try-with-resources)
 * 
 * COMMON ISSUES:
 * 
 * 1. Connection leaks - connections not closed
 * 2. Pool exhaustion - too many connections
 * 3. Long-running connections - set max-lifetime
 * 4. Connection timeouts - adjust timeout values
 */

