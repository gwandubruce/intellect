package com.intellect.principles.solid.dependency.inversion;

/**
 * GOOD EXAMPLE: Dependency Inversion Principle Applied
 * 
 * Story: High-level modules depend on abstractions, not concrete implementations
 * 
 * Both high-level and low-level modules depend on abstractions
 */
public class GoodExample {
    
    // ✅ GOOD: Abstraction (interface)
    interface Database {
        void save(String data);
        String load(int id);
    }
    
    // ✅ GOOD: Low-level module implements abstraction
    static class MySQLDatabase implements Database {
        @Override
        public void save(String data) {
            System.out.println("Saving to MySQL: " + data);
        }
        
        @Override
        public String load(int id) {
            System.out.println("Loading from MySQL: " + id);
            return "Data from MySQL";
        }
    }
    
    // ✅ GOOD: Another low-level implementation
    static class PostgreSQLDatabase implements Database {
        @Override
        public void save(String data) {
            System.out.println("Saving to PostgreSQL: " + data);
        }
        
        @Override
        public String load(int id) {
            System.out.println("Loading from PostgreSQL: " + id);
            return "Data from PostgreSQL";
        }
    }
    
    // ✅ GOOD: High-level module depends on abstraction
    static class UserService {
        private final Database database;  // Depends on abstraction!
        
        // Dependency injection
        public UserService(Database database) {
            this.database = database;
        }
        
        public void saveUser(String userData) {
            database.save(userData);  // Uses abstraction
        }
        
        public String getUser(int id) {
            return database.load(id);  // Uses abstraction
        }
    }
    
    public static void main(String[] args) {
        // ✅ Can swap implementations easily
        Database mysql = new MySQLDatabase();
        UserService service1 = new UserService(mysql);
        service1.saveUser("User data");
        
        // ✅ Easy to swap to different database
        Database postgres = new PostgreSQLDatabase();
        UserService service2 = new UserService(postgres);
        service2.saveUser("User data");
        
        System.out.println("\n✅ DIP Benefits:");
        System.out.println("1. High-level depends on abstraction");
        System.out.println("2. Easy to swap implementations");
        System.out.println("3. Easy to test (can mock database)");
        System.out.println("4. Flexible and maintainable");
    }
}

/**
 * KEY BENEFITS:
 * 
 * 1. High-level doesn't depend on low-level
 * 2. Both depend on abstractions
 * 3. Easy to swap implementations
 * 4. Easy to test
 */

