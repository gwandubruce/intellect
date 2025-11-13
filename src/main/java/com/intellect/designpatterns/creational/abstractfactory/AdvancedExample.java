package com.intellect.designpatterns.creational.abstractfactory;

import java.util.HashMap;
import java.util.Map;

/**
 * ADVANCED EXAMPLE: Abstract Factory with Dynamic Factory Selection
 * 
 * Advanced scenario: Database abstraction with multiple vendors
 * - Multiple database vendors (MySQL, PostgreSQL, Oracle)
 * - Each vendor has connection, query, transaction components
 * - Dynamic factory selection based on configuration
 * - Factory registry pattern
 * 
 * This demonstrates advanced Abstract Factory usage
 */
public class AdvancedExample {
    
    // Database component interfaces
    interface DatabaseConnection {
        void connect();
        void disconnect();
        String getVendor();
    }
    
    interface QueryExecutor {
        void execute(String query);
        String getVendor();
    }
    
    interface TransactionManager {
        void begin();
        void commit();
        void rollback();
        String getVendor();
    }
    
    // MySQL implementations
    static class MySQLConnection implements DatabaseConnection {
        @Override
        public void connect() {
            System.out.println("Connecting to MySQL database");
        }
        @Override
        public void disconnect() {
            System.out.println("Disconnecting from MySQL");
        }
        @Override
        public String getVendor() { return "MySQL"; }
    }
    
    static class MySQLQueryExecutor implements QueryExecutor {
        @Override
        public void execute(String query) {
            System.out.println("MySQL executing: " + query);
        }
        @Override
        public String getVendor() { return "MySQL"; }
    }
    
    static class MySQLTransactionManager implements TransactionManager {
        @Override
        public void begin() {
            System.out.println("MySQL: Starting transaction");
        }
        @Override
        public void commit() {
            System.out.println("MySQL: Committing transaction");
        }
        @Override
        public void rollback() {
            System.out.println("MySQL: Rolling back transaction");
        }
        @Override
        public String getVendor() { return "MySQL"; }
    }
    
    // PostgreSQL implementations
    static class PostgreSQLConnection implements DatabaseConnection {
        @Override
        public void connect() {
            System.out.println("Connecting to PostgreSQL database");
        }
        @Override
        public void disconnect() {
            System.out.println("Disconnecting from PostgreSQL");
        }
        @Override
        public String getVendor() { return "PostgreSQL"; }
    }
    
    static class PostgreSQLQueryExecutor implements QueryExecutor {
        @Override
        public void execute(String query) {
            System.out.println("PostgreSQL executing: " + query);
        }
        @Override
        public String getVendor() { return "PostgreSQL"; }
    }
    
    static class PostgreSQLTransactionManager implements TransactionManager {
        @Override
        public void begin() {
            System.out.println("PostgreSQL: Starting transaction");
        }
        @Override
        public void commit() {
            System.out.println("PostgreSQL: Committing transaction");
        }
        @Override
        public void rollback() {
            System.out.println("PostgreSQL: Rolling back transaction");
        }
        @Override
        public String getVendor() { return "PostgreSQL"; }
    }
    
    // Abstract Factory interface
    interface DatabaseFactory {
        DatabaseConnection createConnection();
        QueryExecutor createQueryExecutor();
        TransactionManager createTransactionManager();
        String getVendor();
    }
    
    // Concrete factories
    static class MySQLFactory implements DatabaseFactory {
        @Override
        public DatabaseConnection createConnection() {
            return new MySQLConnection();
        }
        
        @Override
        public QueryExecutor createQueryExecutor() {
            return new MySQLQueryExecutor();
        }
        
        @Override
        public TransactionManager createTransactionManager() {
            return new MySQLTransactionManager();
        }
        
        @Override
        public String getVendor() {
            return "MySQL";
        }
    }
    
    static class PostgreSQLFactory implements DatabaseFactory {
        @Override
        public DatabaseConnection createConnection() {
            return new PostgreSQLConnection();
        }
        
        @Override
        public QueryExecutor createQueryExecutor() {
            return new PostgreSQLQueryExecutor();
        }
        
        @Override
        public TransactionManager createTransactionManager() {
            return new PostgreSQLTransactionManager();
        }
        
        @Override
        public String getVendor() {
            return "PostgreSQL";
        }
    }
    
    // ✅ Factory Registry for dynamic selection
    static class DatabaseFactoryRegistry {
        private static final Map<String, DatabaseFactory> factories = new HashMap<>();
        
        static {
            register("mysql", new MySQLFactory());
            register("postgresql", new PostgreSQLFactory());
        }
        
        public static void register(String name, DatabaseFactory factory) {
            factories.put(name.toLowerCase(), factory);
        }
        
        public static DatabaseFactory getFactory(String vendor) {
            DatabaseFactory factory = factories.get(vendor.toLowerCase());
            if (factory == null) {
                throw new IllegalArgumentException("Unknown database vendor: " + vendor);
            }
            return factory;
        }
    }
    
    // Database client using factory
    static class DatabaseClient {
        private final DatabaseConnection connection;
        private final QueryExecutor queryExecutor;
        private final TransactionManager transactionManager;
        
        public DatabaseClient(DatabaseFactory factory) {
            // ✅ All components from same factory (same vendor)
            this.connection = factory.createConnection();
            this.queryExecutor = factory.createQueryExecutor();
            this.transactionManager = factory.createTransactionManager();
        }
        
        public void executeTransaction(String query) {
            connection.connect();
            transactionManager.begin();
            try {
                queryExecutor.execute(query);
                transactionManager.commit();
            } catch (Exception e) {
                transactionManager.rollback();
            } finally {
                connection.disconnect();
            }
        }
        
        public String getVendor() {
            return connection.getVendor();
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Advanced Abstract Factory: Database Abstraction ===");
        
        // ✅ Dynamic factory selection
        String configuredVendor = "mysql"; // Could come from config file
        
        DatabaseFactory factory = DatabaseFactoryRegistry.getFactory(configuredVendor);
        DatabaseClient client = new DatabaseClient(factory);
        
        System.out.println("\n--- Using " + client.getVendor() + " ---");
        client.executeTransaction("SELECT * FROM users");
        
        // Switch vendor dynamically
        System.out.println("\n--- Switching to PostgreSQL ---");
        factory = DatabaseFactoryRegistry.getFactory("postgresql");
        client = new DatabaseClient(factory);
        client.executeTransaction("SELECT * FROM orders");
        
        // ✅ Benefits:
        // 1. Vendor abstraction - easy to switch databases
        // 2. Component consistency - all components from same vendor
        // 3. Dynamic selection - choose factory at runtime
        // 4. Extensible - add new vendors easily
    }
}

