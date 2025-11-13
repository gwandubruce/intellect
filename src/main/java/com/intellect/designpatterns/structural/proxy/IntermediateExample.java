package com.intellect.designpatterns.structural.proxy;

import java.util.HashMap;
import java.util.Map;

/**
 * INTERMEDIATE EXAMPLE: Proxy with Caching and Access Control
 * 
 * Real-world scenario: Database query proxy
 * - Lazy loading of expensive queries
 * - Caching query results
 * - Access control and logging
 * - Performance optimization
 * 
 * This demonstrates proxy in a production scenario
 */
public class IntermediateExample {
    
    // Subject interface
    interface DatabaseService {
        Map<String, Object> executeQuery(String query);
        boolean hasPermission(String user, String query);
    }
    
    // Real subject - expensive database operations
    static class RealDatabaseService implements DatabaseService {
        @Override
        public Map<String, Object> executeQuery(String query) {
            System.out.println("Executing expensive database query: " + query);
            // Simulate expensive operation
            try {
                Thread.sleep(1000);  // Simulate database query time
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return Map.of("result", "Data from " + query, "rows", 100);
        }
        
        @Override
        public boolean hasPermission(String user, String query) {
            // Real permission check
            return true;
        }
    }
    
    // ✅ Proxy with caching and access control
    static class DatabaseProxy implements DatabaseService {
        private RealDatabaseService realService;
        private final Map<String, Map<String, Object>> cache = new HashMap<>();
        private final Map<String, Integer> accessLog = new HashMap<>();
        private String currentUser;
        
        public DatabaseProxy(String currentUser) {
            this.currentUser = currentUser;
        }
        
        @Override
        public Map<String, Object> executeQuery(String query) {
            // ✅ Access control
            if (!hasPermission(currentUser, query)) {
                throw new SecurityException("User " + currentUser + " does not have permission for: " + query);
            }
            
            // ✅ Logging
            accessLog.put(query, accessLog.getOrDefault(query, 0) + 1);
            System.out.println("Query access logged: " + query + " (user: " + currentUser + ")");
            
            // ✅ Caching
            if (cache.containsKey(query)) {
                System.out.println("Returning cached result for: " + query);
                return cache.get(query);
            }
            
            // ✅ Lazy loading - create real service only when needed
            if (realService == null) {
                realService = new RealDatabaseService();
            }
            
            // Execute query and cache result
            Map<String, Object> result = realService.executeQuery(query);
            cache.put(query, result);
            
            return result;
        }
        
        @Override
        public boolean hasPermission(String user, String query) {
            // Simple permission check
            return !query.toLowerCase().contains("delete") || user.equals("admin");
        }
        
        public void clearCache() {
            cache.clear();
        }
        
        public Map<String, Integer> getAccessLog() {
            return new HashMap<>(accessLog);
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Intermediate Proxy: Database Service ===");
        
        // ✅ Proxy provides additional functionality
        DatabaseService proxy = new DatabaseProxy("user1");
        
        // First query - executes and caches
        Map<String, Object> result1 = proxy.executeQuery("SELECT * FROM users");
        System.out.println("Result 1: " + result1);
        
        // Second query - from cache (fast!)
        Map<String, Object> result2 = proxy.executeQuery("SELECT * FROM users");
        System.out.println("Result 2: " + result2);
        
        // ✅ Benefits:
        // 1. Lazy loading - real service created only when needed
        // 2. Caching - improves performance
        // 3. Access control - checks permissions
        // 4. Logging - tracks access
    }
}

