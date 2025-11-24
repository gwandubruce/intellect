package com.intellect.systemdesign.antipatterns;

import java.util.*;
import java.util.concurrent.*;

/**
 * REAL-WORLD BAD SYSTEM EXAMPLES
 * 
 * Examples of actual bad system designs found in production
 * 
 * These are composite anti-patterns combining multiple issues
 */
public class RealWorldBadSystems {
    
    /**
     * EXAMPLE 1: E-Commerce System from Hell
     * 
     * Problems:
     * - Everything in one class
     * - Direct database access in controller
     * - No transaction management
     * - SQL injection vulnerabilities
     * - No error handling
     * - Hardcoded values
     */
    static class ECommerceSystemFromHell {
        // ❌ BAD: Everything in one controller
        @org.springframework.web.bind.annotation.RestController
        public class EverythingController {
            
            // ❌ BAD: Direct database access
            private java.sql.Connection conn;
            
            public EverythingController() {
                try {
                    conn = java.sql.DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/shop", 
                        "root", 
                        "password123"  // ❌ Hardcoded password
                    );
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            
            // ❌ BAD: SQL injection vulnerability
            @org.springframework.web.bind.annotation.GetMapping("/products")
            public List<Map<String, Object>> getProducts(String category) {
                List<Map<String, Object>> products = new ArrayList<>();
                try {
                    // ❌ BAD: String concatenation in SQL
                    String sql = "SELECT * FROM products WHERE category = '" + category + "'";
                    java.sql.Statement stmt = conn.createStatement();
                    java.sql.ResultSet rs = stmt.executeQuery(sql);
                    
                    while (rs.next()) {
                        Map<String, Object> product = new HashMap<>();
                        product.put("id", rs.getInt("id"));
                        product.put("name", rs.getString("name"));
                        product.put("price", rs.getDouble("price"));
                        products.add(product);
                    }
                } catch (Exception e) {
                    e.printStackTrace();  // ❌ BAD: No proper error handling
                }
                return products;
            }
            
            // ❌ BAD: Business logic in controller
            @org.springframework.web.bind.annotation.PostMapping("/orders")
            public String createOrder(String userId, String productId, String quantity) {
                try {
                    // ❌ BAD: No transaction management
                    // ❌ BAD: Multiple separate queries
                    String sql1 = "INSERT INTO orders (user_id, product_id, quantity) VALUES (" + 
                        userId + ", " + productId + ", " + quantity + ")";
                    conn.createStatement().executeUpdate(sql1);
                    
                    // ❌ BAD: Business logic in controller
                    double price = 0;
                    String sql2 = "SELECT price FROM products WHERE id = " + productId;
                    java.sql.ResultSet rs = conn.createStatement().executeQuery(sql2);
                    if (rs.next()) {
                        price = rs.getDouble("price");
                    }
                    
                    double total = price * Integer.parseInt(quantity);
                    double discount = total * 0.1;  // ❌ BAD: Hardcoded discount
                    double finalPrice = total - discount;
                    
                    // ❌ BAD: Direct email sending in controller
                    sendEmail(userId, "Order placed: " + finalPrice);
                    
                    // ❌ BAD: No error handling if email fails
                    // ❌ BAD: Order created but email not sent = inconsistent state
                    
                    return "Order created: " + finalPrice;
                } catch (Exception e) {
                    e.printStackTrace();
                    return "Error";  // ❌ BAD: Generic error message
                }
            }
            
            // ❌ BAD: Everything mixed together
            private void sendEmail(String userId, String message) {
                // Email sending logic here
                // ❌ BAD: Blocking I/O in request thread
                // ❌ BAD: No retry mechanism
                // ❌ BAD: No error handling
            }
            
            // ❌ PROBLEMS:
            // - SQL injection vulnerabilities
            // - No transaction management
            // - Business logic in controller
            // - Hardcoded values
            // - No error handling
            // - Direct database access
            // - Blocking I/O
            // - No separation of concerns
        }
    }
    
    /**
     * EXAMPLE 2: Microservice Monolith
     * 
     * Problems:
     * - Called "microservices" but tightly coupled
     * - Shared database
     * - Synchronous calls everywhere
     * - No service boundaries
     */
    static class MicroserviceMonolith {
        // ❌ BAD: "Microservice" that's actually tightly coupled
        
        // Service A
        public class UserService {
            private OrderService orderService;  // ❌ Direct dependency
            private PaymentService paymentService;  // ❌ Direct dependency
            
            public void createUser(String name) {
                // ❌ BAD: Direct synchronous call
                orderService.initializeUserOrders(name);
                paymentService.createPaymentAccount(name);
                
                // ❌ PROBLEM: If OrderService is down, can't create user
            }
        }
        
        // Service B
        public class OrderService {
            private UserService userService;  // ❌ Circular dependency
            private InventoryService inventoryService;
            
            // ❌ BAD: All services share same database
            public void createOrder(Long userId) {
                // Direct database access to shared 'users' table
                // ❌ No service boundaries
            }
        }
        
        // ❌ PROBLEMS:
        // - Not actually microservices
        // - Tight coupling
        // - Shared database
        // - Synchronous dependencies
        // - Cascading failures
    }
    
    /**
     * EXAMPLE 3: The "It Works on My Machine" System
     * 
     * Problems:
     * - No configuration management
     * - Hardcoded paths and URLs
     * - Environment-specific code
     * - No logging
     * - No monitoring
     */
    static class ItWorksOnMyMachineSystem {
        public class FileProcessor {
            // ❌ BAD: Hardcoded paths
            private static final String INPUT_DIR = "C:\\Users\\Developer\\Documents\\input";
            private static final String OUTPUT_DIR = "C:\\Users\\Developer\\Documents\\output";
            
            // ❌ BAD: Hardcoded URLs
            private static final String API_URL = "http://localhost:8080/api";
            
            // ❌ BAD: Environment-specific code
            public void processFiles() {
                if (System.getProperty("os.name").contains("Windows")) {
                    // Windows-specific code
                } else {
                    // Linux-specific code
                }
                
                // ❌ BAD: No error handling
                // ❌ BAD: No logging
                // ❌ BAD: Assumes specific environment
            }
        }
    }
    
    /**
     * EXAMPLE 4: The "Copy-Paste Architecture"
     * 
     * Problems:
     * - Code duplication everywhere
     * - Inconsistent implementations
     * - Bug fixes need multiple changes
     */
    static class CopyPasteArchitecture {
        // ❌ BAD: Same validation logic duplicated
        
        public class UserService {
            public void createUser(String email) {
                // Validation
                if (email == null || !email.contains("@")) {
                    throw new RuntimeException("Invalid email");
                }
                // Create user...
            }
        }
        
        public class OrderService {
            public void createOrder(String email) {
                // ❌ BAD: Same validation duplicated
                if (email == null || !email.contains("@")) {
                    throw new RuntimeException("Invalid email");
                }
                // Create order...
            }
        }
        
        public class PaymentService {
            public void processPayment(String email) {
                // ❌ BAD: Same validation duplicated again
                if (email == null || !email.contains("@")) {
                    throw new RuntimeException("Invalid email");
                }
                // Process payment...
            }
        }
        
        // ❌ PROBLEM: Bug fix needs to be applied 3 times
        // ❌ PROBLEM: Inconsistent error messages
    }
    
    /**
     * EXAMPLE 5: The "Performance Through Obscurity" System
     * 
     * Problems:
     * - Overly complex optimizations
     * - No measurements
     * - Hard to understand
     * - Might not even help
     */
    static class PerformanceThroughObscurity {
        // ❌ BAD: Complex optimization without profiling
        public class DataProcessor {
            public void processData(List<Data> data) {
                // ❌ BAD: Manual memory management
                // ❌ BAD: Bit manipulation
                // ❌ BAD: Complex algorithms
                // ❌ BAD: No comments explaining why
                
                // Without knowing if this is actually a bottleneck
                // Code is unmaintainable
                // Might not even improve performance
            }
        }
    }
    
    /**
     * EXAMPLE 6: The "Security Through Obscurity" System
     * 
     * Problems:
     * - Hiding security issues instead of fixing them
     * - No proper authentication
     * - Weak encryption
     * - Security by hiding, not by design
     */
    static class SecurityThroughObscurity {
        // ❌ BAD: "Security" by hiding
        public class AuthService {
            // ❌ BAD: Base64 encoding (not encryption!)
            public String encryptPassword(String password) {
                return java.util.Base64.getEncoder().encodeToString(password.getBytes());
            }
            
            // ❌ BAD: Hidden API endpoint (security through obscurity)
            @org.springframework.web.bind.annotation.GetMapping("/admin/secret/backdoor")
            public String adminBackdoor() {
                // ❌ BAD: No authentication
                return "Admin access granted";
            }
            
            // ❌ PROBLEM: Not actually secure
            // Base64 is easily reversible
            // Hidden endpoints are found by scanners
        }
    }
    
    // Helper classes
    interface Data {}
    static class OrderService {
        void initializeUserOrders(String name) {}
    }
    static class PaymentService {
        void createPaymentAccount(String name) {}
    }
    static class InventoryService {}
    
    public static void main(String[] args) {
        System.out.println("=== Real-World Bad System Examples ===\n");
        System.out.println("1. E-Commerce System from Hell - Everything wrong");
        System.out.println("2. Microservice Monolith - Fake microservices");
        System.out.println("3. It Works on My Machine - No configuration");
        System.out.println("4. Copy-Paste Architecture - Code duplication");
        System.out.println("5. Performance Through Obscurity - Over-optimization");
        System.out.println("6. Security Through Obscurity - Fake security");
    }
}

/**
 * COMMON THEMES IN BAD SYSTEMS:
 * 
 * 1. No separation of concerns
 * 2. Tight coupling
 * 3. No error handling
 * 4. Security vulnerabilities
 * 5. Performance issues
 * 6. Hardcoded values
 * 7. No testing
 * 8. Poor documentation
 * 9. Code duplication
 * 10. No monitoring/logging
 * 
 * HOW TO AVOID:
 * 
 * 1. Follow SOLID principles
 * 2. Use proper architecture patterns
 * 3. Implement proper error handling
 * 4. Security by design
 * 5. Measure before optimizing
 * 6. Use configuration management
 * 7. Write tests
 * 8. Document code
 * 9. Refactor duplicated code
 * 10. Implement monitoring
 */

