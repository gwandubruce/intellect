package com.intellect.systemdesign.antipatterns;

import java.util.*;

/**
 * ARCHITECTURE ANTI-PATTERNS
 * 
 * Common architectural mistakes that lead to unmaintainable, unscalable systems
 * 
 * These are system-level anti-patterns that affect entire applications
 */
public class ArchitectureAntiPatterns {
    
    /**
     * ANTI-PATTERN 1: Big Ball of Mud
     * 
     * Problem: System with no recognizable structure, everything depends on everything
     * 
     * Symptoms:
     * - No clear boundaries between components
     * - Circular dependencies everywhere
     * - Impossible to understand the system
     * - Changes break unrelated parts
     */
    static class BigBallOfMud {
        // ❌ BAD: Everything in one class, no structure
        public class EverythingService {
            // Database operations
            public void saveUser(String name) { /* ... */ }
            public void deleteUser(int id) { /* ... */ }
            
            // Business logic
            public void calculatePrice(double amount) { /* ... */ }
            public void processPayment(String card) { /* ... */ }
            
            // External API calls
            public void sendEmail(String to, String subject) { /* ... */ }
            public void callThirdPartyAPI(String url) { /* ... */ }
            
            // File operations
            public void readFile(String path) { /* ... */ }
            public void writeFile(String path, String content) { /* ... */ }
            
            // UI logic
            public String formatDisplay(String data) { /* ... */ }
            public void updateUI() { /* ... */ }
            
            // Configuration
            public void loadConfig() { /* ... */ }
            public void saveConfig() { /* ... */ }
            
            // Logging
            public void log(String message) { /* ... */ }
            
            // ❌ PROBLEM: This class does EVERYTHING
            // No separation of concerns
            // Impossible to test
            // Changes affect everything
        }
    }
    
    /**
     * ANTI-PATTERN 2: God Service / Anemic Domain Model
     * 
     * Problem: Service layer does all the work, domain objects are just data containers
     * 
     * Symptoms:
     * - Services are huge and do everything
     * - Domain objects have no behavior
     * - Business logic scattered across services
     */
    static class GodServiceAntiPattern {
        // ❌ BAD: Anemic domain model
        public class User {
            private Long id;
            private String name;
            private String email;
            private double balance;
            
            // Only getters and setters - no behavior!
            public Long getId() { return id; }
            public void setId(Long id) { this.id = id; }
            // ... more getters/setters
        }
        
        // ❌ BAD: God service that does everything
        public class UserService {
            public void createUser(String name, String email) { /* ... */ }
            public void updateUser(Long id, String name) { /* ... */ }
            public void deleteUser(Long id) { /* ... */ }
            public void validateUser(User user) { /* ... */ }
            public void sendWelcomeEmail(User user) { /* ... */ }
            public void calculateUserDiscount(User user) { /* ... */ }
            public void processUserPayment(User user, double amount) { /* ... */ }
            public void generateUserReport(User user) { /* ... */ }
            public void exportUserData(User user) { /* ... */ }
            public void importUserData(String file) { /* ... */ }
            public void backupUserData(User user) { /* ... */ }
            public void restoreUserData(Long id) { /* ... */ }
            // ❌ PROBLEM: Service has 50+ methods doing everything
        }
        
        // ✅ GOOD: Rich domain model with behavior
        public class GoodUser {
            private Long id;
            private String name;
            private String email;
            private double balance;
            
            // Business logic in domain object
            public void deductBalance(double amount) {
                if (amount > balance) {
                    throw new IllegalArgumentException("Insufficient balance");
                }
                this.balance -= amount;
            }
            
            public boolean canAfford(double amount) {
                return balance >= amount;
            }
            
            public void applyDiscount(double percentage) {
                // Business logic here
            }
        }
    }
    
    /**
     * ANTI-PATTERN 3: Spaghetti Architecture
     * 
     * Problem: Components have circular dependencies, no clear flow
     * 
     * Symptoms:
     * - A depends on B, B depends on C, C depends on A
     * - Impossible to understand data flow
     * - Changes cascade unpredictably
     */
    static class SpaghettiArchitecture {
        // ❌ BAD: Circular dependencies
        public class ServiceA {
            private ServiceB serviceB;
            private ServiceC serviceC;
            
            public void doSomething() {
                serviceB.process();
                serviceC.handle();
            }
        }
        
        public class ServiceB {
            private ServiceA serviceA;  // ❌ Circular dependency!
            private ServiceC serviceC;
            
            public void process() {
                serviceA.doSomething();  // ❌ Calls back to A
                serviceC.handle();
            }
        }
        
        public class ServiceC {
            private ServiceA serviceA;  // ❌ Circular dependency!
            private ServiceB serviceB;  // ❌ Circular dependency!
            
            public void handle() {
                serviceA.doSomething();  // ❌ Calls back to A
                serviceB.process();      // ❌ Calls back to B
            }
        }
        
        // ❌ PROBLEM: Circular dependencies make system unpredictable
        // Changes in one service affect others in unexpected ways
    }
    
    /**
     * ANTI-PATTERN 4: Monolithic Mess
     * 
     * Problem: Everything in one deployable unit, no modularity
     * 
     * Symptoms:
     * - Single large application
     * - All features tightly coupled
     * - Can't deploy parts independently
     * - One bug affects entire system
     */
    static class MonolithicMess {
        // ❌ BAD: Everything in one application
        public class MonolithicApplication {
            // User management
            // Order processing
            // Payment processing
            // Inventory management
            // Reporting
            // Email service
            // File storage
            // Analytics
            // Admin panel
            // API gateway
            // All in ONE application!
            
            // ❌ PROBLEM:
            // - Can't scale components independently
            // - One bug brings down everything
            // - Deployment affects entire system
            // - Technology lock-in
        }
    }
    
    /**
     * ANTI-PATTERN 5: Shared Database
     * 
     * Problem: Multiple services share the same database
     * 
     * Symptoms:
     * - Services directly access shared tables
     * - Schema changes break multiple services
     * - No service boundaries
     */
    static class SharedDatabaseAntiPattern {
        // ❌ BAD: Multiple services sharing database
        public class UserService {
            public void createUser(String name) {
                // Directly writes to shared 'users' table
            }
        }
        
        public class OrderService {
            public void createOrder(Long userId) {
                // Directly reads from shared 'users' table
                // ❌ PROBLEM: Tight coupling via database
            }
        }
        
        public class PaymentService {
            public void processPayment(Long userId) {
                // Directly reads/writes to shared tables
                // ❌ PROBLEM: No service boundaries
            }
        }
        
        // ❌ PROBLEM:
        // - Schema changes affect all services
        // - Can't evolve services independently
        // - Database becomes bottleneck
        // - No clear ownership
    }
    
    /**
     * ANTI-PATTERN 6: God Controller
     * 
     * Problem: Controller handles too many responsibilities
     * 
     * Symptoms:
     * - Controller has 100+ endpoints
     * - Contains business logic
     * - Directly accesses database
     */
    static class GodControllerAntiPattern {
        // ❌ BAD: Controller does everything
        @org.springframework.web.bind.annotation.RestController
        public class EverythingController {
            
            // User endpoints
            @org.springframework.web.bind.annotation.GetMapping("/users")
            public List<User> getUsers() { /* ... */ }
            
            @org.springframework.web.bind.annotation.PostMapping("/users")
            public User createUser(@org.springframework.web.bind.annotation.RequestBody User user) {
                // ❌ BAD: Business logic in controller
                if (user.getEmail() == null) {
                    throw new RuntimeException("Email required");
                }
                // ❌ BAD: Direct database access
                return userRepository.save(user);
            }
            
            // Order endpoints
            @org.springframework.web.bind.annotation.GetMapping("/orders")
            public List<Order> getOrders() { /* ... */ }
            
            // Payment endpoints
            @org.springframework.web.bind.annotation.PostMapping("/payments")
            public Payment processPayment(@org.springframework.web.bind.annotation.RequestBody Payment payment) {
                // ❌ BAD: Complex business logic in controller
                // ❌ BAD: Direct database access
                // ❌ BAD: External API calls
                return payment;
            }
            
            // 50+ more endpoints...
            // ❌ PROBLEM: Controller is 2000+ lines
            // ❌ PROBLEM: Impossible to maintain
            // ❌ PROBLEM: Can't test properly
        }
    }
    
    /**
     * ANTI-PATTERN 7: Copy-Paste Programming
     * 
     * Problem: Code duplication everywhere, no reuse
     * 
     * Symptoms:
     * - Same code in multiple places
     * - Bug fixes need to be applied multiple times
     * - Inconsistent implementations
     */
    static class CopyPasteAntiPattern {
        // ❌ BAD: Same validation logic duplicated
        public class UserService {
            public void createUser(String email) {
                // Validation logic
                if (email == null || !email.contains("@")) {
                    throw new IllegalArgumentException("Invalid email");
                }
                // ... create user
            }
        }
        
        public class OrderService {
            public void createOrder(String email) {
                // ❌ BAD: Same validation duplicated
                if (email == null || !email.contains("@")) {
                    throw new IllegalArgumentException("Invalid email");
                }
                // ... create order
            }
        }
        
        public class PaymentService {
            public void processPayment(String email) {
                // ❌ BAD: Same validation duplicated again
                if (email == null || !email.contains("@")) {
                    throw new IllegalArgumentException("Invalid email");
                }
                // ... process payment
            }
        }
        
        // ❌ PROBLEM:
        // - Bug in validation needs 3 fixes
        // - Inconsistent error messages
        // - Can't improve validation in one place
    }
    
    /**
     * ANTI-PATTERN 8: Hardcoded Configuration
     * 
     * Problem: Configuration values hardcoded in source code
     * 
     * Symptoms:
     * - Magic numbers and strings everywhere
     * - Can't change behavior without code changes
     * - Different values in dev/prod require code changes
     */
    static class HardcodedConfigAntiPattern {
        // ❌ BAD: Hardcoded values
        public class PaymentService {
            public void processPayment(double amount) {
                double fee = amount * 0.03;  // ❌ BAD: Magic number
                int timeout = 5000;  // ❌ BAD: Magic number
                String apiUrl = "https://api.payment.com/v1";  // ❌ BAD: Hardcoded URL
                
                // ❌ PROBLEM:
                // - Can't change without code deployment
                // - Different values for dev/prod require code changes
                // - Secrets might be in code
            }
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Architecture Anti-Patterns ===\n");
        System.out.println("1. Big Ball of Mud - No structure");
        System.out.println("2. God Service - Service does everything");
        System.out.println("3. Spaghetti Architecture - Circular dependencies");
        System.out.println("4. Monolithic Mess - Everything in one app");
        System.out.println("5. Shared Database - Multiple services share DB");
        System.out.println("6. God Controller - Controller does everything");
        System.out.println("7. Copy-Paste Programming - Code duplication");
        System.out.println("8. Hardcoded Configuration - Magic values");
    }
}

/**
 * HOW TO IDENTIFY ARCHITECTURE ANTI-PATTERNS:
 * 
 * 1. Code smells:
 *    - Classes with 1000+ lines
 *    - Methods with 100+ lines
 *    - Circular dependencies
 *    - High coupling, low cohesion
 * 
 * 2. Deployment issues:
 *    - Can't deploy independently
 *    - One change requires full deployment
 *    - Long deployment times
 * 
 * 3. Testing issues:
 *    - Can't test components in isolation
 *    - Tests are slow
 *    - Need to mock everything
 * 
 * 4. Team issues:
 *    - Multiple developers stepping on each other
 *    - Merge conflicts constantly
 *    - Can't work in parallel
 * 
 * SOLUTIONS:
 * 
 * 1. Apply SOLID principles
 * 2. Use Domain-Driven Design
 * 3. Implement proper layering
 * 4. Use dependency injection
 * 5. Extract services and modules
 * 6. Implement proper boundaries
 * 7. Use configuration management
 * 8. Refactor incrementally
 */

