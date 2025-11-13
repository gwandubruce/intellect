package com.intellect.designpatterns.structural.bridge;

/**
 * INTERMEDIATE EXAMPLE: Bridge Pattern with Database Abstraction
 * 
 * Real-world scenario: Database abstraction layer
 * - Different database types (MySQL, PostgreSQL, MongoDB)
 * - Different query builders (SQL, NoSQL)
 * - Abstraction and implementation vary independently
 * 
 * This demonstrates bridge in a production scenario
 */
public class IntermediateExample {
    
    // Implementation hierarchy - Database drivers
    interface DatabaseDriver {
        void connect(String connectionString);
        void executeQuery(String query);
        void disconnect();
        String getDriverName();
    }
    
    static class MySQLDriver implements DatabaseDriver {
        @Override
        public void connect(String connectionString) {
            System.out.println("MySQL: Connecting to " + connectionString);
        }
        
        @Override
        public void executeQuery(String query) {
            System.out.println("MySQL: Executing " + query);
        }
        
        @Override
        public void disconnect() {
            System.out.println("MySQL: Disconnecting");
        }
        
        @Override
        public String getDriverName() {
            return "MySQL";
        }
    }
    
    static class PostgreSQLDriver implements DatabaseDriver {
        @Override
        public void connect(String connectionString) {
            System.out.println("PostgreSQL: Connecting to " + connectionString);
        }
        
        @Override
        public void executeQuery(String query) {
            System.out.println("PostgreSQL: Executing " + query);
        }
        
        @Override
        public void disconnect() {
            System.out.println("PostgreSQL: Disconnecting");
        }
        
        @Override
        public String getDriverName() {
            return "PostgreSQL";
        }
    }
    
    // Abstraction hierarchy - Query builders
    abstract static class QueryBuilder {
        // ✅ Bridge: Reference to implementation
        protected DatabaseDriver driver;
        
        public QueryBuilder(DatabaseDriver driver) {
            this.driver = driver;
        }
        
        public void connect(String connectionString) {
            driver.connect(connectionString);
        }
        
        public void disconnect() {
            driver.disconnect();
        }
        
        // Abstract methods - different query builders
        public abstract void select(String table, String... columns);
        public abstract void where(String condition);
        public abstract void execute();
    }
    
    static class SQLQueryBuilder extends QueryBuilder {
        private StringBuilder query = new StringBuilder();
        
        public SQLQueryBuilder(DatabaseDriver driver) {
            super(driver);
        }
        
        @Override
        public void select(String table, String... columns) {
            query.append("SELECT ");
            query.append(String.join(", ", columns));
            query.append(" FROM ").append(table);
        }
        
        @Override
        public void where(String condition) {
            query.append(" WHERE ").append(condition);
        }
        
        @Override
        public void execute() {
            driver.executeQuery(query.toString());
            query.setLength(0);  // Reset
        }
    }
    
    static class NoSQLQueryBuilder extends QueryBuilder {
        private String collection;
        private String filter;
        
        public NoSQLQueryBuilder(DatabaseDriver driver) {
            super(driver);
        }
        
        @Override
        public void select(String table, String... columns) {
            this.collection = table;
        }
        
        @Override
        public void where(String condition) {
            this.filter = condition;
        }
        
        @Override
        public void execute() {
            String query = "db." + collection + ".find(" + filter + ")";
            driver.executeQuery(query);
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Intermediate Bridge: Database Abstraction ===");
        
        // ✅ Any abstraction can work with any implementation
        QueryBuilder sqlWithMySQL = new SQLQueryBuilder(new MySQLDriver());
        sqlWithMySQL.connect("mysql://localhost/db");
        sqlWithMySQL.select("users", "id", "name", "email");
        sqlWithMySQL.where("age > 18");
        sqlWithMySQL.execute();
        
        QueryBuilder sqlWithPostgres = new SQLQueryBuilder(new PostgreSQLDriver());
        sqlWithPostgres.connect("postgresql://localhost/db");
        sqlWithPostgres.select("users", "id", "name");
        sqlWithPostgres.where("status = 'active'");
        sqlWithPostgres.execute();
        
        // ✅ Benefits:
        // 1. Abstraction and implementation vary independently
        // 2. No class explosion
        // 3. Easy to add new databases or query builders
        // 4. Runtime binding
    }
}

