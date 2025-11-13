package com.intellect.principles.solid.dependency.inversion;

/**
 * BAD EXAMPLE: Violating Dependency Inversion Principle
 * 
 * Story: High-level module directly depends on low-level module
 * 
 * UserService directly depends on MySQLDatabase - can't swap implementations!
 */
public class BadExample {
    
    // ❌ BAD: High-level module depends on low-level module directly
    static class UserService {
        // ❌ PROBLEM: Direct dependency on concrete class!
        private MySQLDatabase database;
        
        public UserService() {
            // ❌ PROBLEM: Tightly coupled to MySQL!
            this.database = new MySQLDatabase();
        }
        
        public void saveUser(String userData) {
            database.save(userData);
        }
    }
    
    // ❌ BAD: Low-level module (concrete implementation)
    static class MySQLDatabase {
        public void save(String data) {
            System.out.println("Saving to MySQL: " + data);
        }
    }
    
    // ❌ PROBLEM: To use PostgreSQL, must modify UserService!
    static class PostgreSQLDatabase {
        public void save(String data) {
            System.out.println("Saving to PostgreSQL: " + data);
        }
    }
    
    public static void main(String[] args) {
        System.out.println("❌ DIP Violation:");
        System.out.println("UserService directly depends on MySQLDatabase");
        System.out.println("Can't swap to PostgreSQL without modifying UserService!");
        System.out.println("\nSolution: Depend on Database interface instead");
    }
}

/**
 * PROBLEM:
 * High-level module depends on low-level module
 * Violates Dependency Inversion Principle
 */

