package com.intellect.designpatterns.antipatterns;

/**
 * ANTI-PATTERN: God Object Disguised as Pattern
 * 
 * Problem: Creating a "God Object" that does everything, disguised as a pattern
 * 
 * Common mistakes:
 * - Mediator doing too much
 * - Factory creating everything
 * - Facade becoming a god object
 * - Manager classes that do everything
 */
public class GodObjectPattern {
    
    // ❌ BAD: Mediator doing too much (God Object)
    static class ApplicationMediator {
        // ❌ PROBLEM: Mediator knows about everything
        private UserService userService;
        private OrderService orderService;
        private PaymentService paymentService;
        private EmailService emailService;
        private LoggingService loggingService;
        private CacheService cacheService;
        private DatabaseService databaseService;
        
        public ApplicationMediator() {
            this.userService = new UserService();
            this.orderService = new OrderService();
            this.paymentService = new PaymentService();
            this.emailService = new EmailService();
            this.loggingService = new LoggingService();
            this.cacheService = new CacheService();
            this.databaseService = new DatabaseService();
        }
        
        // ❌ PROBLEM: Mediator does everything
        public void processOrder(String userId, String orderId, double amount) {
            // User management
            User user = userService.getUser(userId);
            if (user == null) {
                loggingService.log("User not found: " + userId);
                return;
            }
            
            // Order management
            Order order = orderService.getOrder(orderId);
            if (order == null) {
                loggingService.log("Order not found: " + orderId);
                return;
            }
            
            // Payment processing
            boolean paid = paymentService.processPayment(userId, amount);
            if (!paid) {
                loggingService.log("Payment failed");
                emailService.sendEmail(user.getEmail(), "Payment failed");
                return;
            }
            
            // Cache management
            cacheService.invalidate("orders:" + userId);
            
            // Database operations
            databaseService.updateOrderStatus(orderId, "paid");
            
            // Email notification
            emailService.sendEmail(user.getEmail(), "Order processed");
            
            // Logging
            loggingService.log("Order processed: " + orderId);
        }
        
        // ❌ PROBLEM: More methods doing everything...
        public void manageUsers() { /* ... */ }
        public void processPayments() { /* ... */ }
        public void sendNotifications() { /* ... */ }
        public void manageCache() { /* ... */ }
        // ... many more methods
    }
    
    // Dummy classes for example
    static class UserService {
        public User getUser(String id) { return new User(); }
    }
    
    static class OrderService {
        public Order getOrder(String id) { return new Order(); }
    }
    
    static class PaymentService {
        public boolean processPayment(String userId, double amount) { return true; }
    }
    
    static class EmailService {
        public void sendEmail(String email, String message) {}
    }
    
    static class LoggingService {
        public void log(String message) {}
    }
    
    static class CacheService {
        public void invalidate(String key) {}
    }
    
    static class DatabaseService {
        public void updateOrderStatus(String orderId, String status) {}
    }
    
    static class User {
        public String getEmail() { return "user@example.com"; }
    }
    
    static class Order {}
    
    public static void main(String[] args) {
        System.out.println("=== God Object Disguised as Pattern ===");
        
        ApplicationMediator mediator = new ApplicationMediator();
        mediator.processOrder("user1", "order1", 100.0);
        
        System.out.println("\n=== Why This is Bad ===");
        System.out.println("1. Too Many Responsibilities: Violates SRP");
        System.out.println("2. Hard to Test: Too many dependencies");
        System.out.println("3. Hard to Maintain: Changes affect everything");
        System.out.println("4. Tight Coupling: Everything depends on mediator");
        System.out.println("5. Not a Pattern: It's a God Object, not a pattern");
    }
}

/**
 * SOLUTIONS:
 * 
 * 1. Single Responsibility: Each class should have one reason to change
 * 2. Delegate: Let services handle their own responsibilities
 * 3. Use Events: Use event-driven architecture instead
 * 4. Separate Concerns: Split into smaller, focused classes
 * 5. Proper Patterns: Use patterns correctly, not as excuses for god objects
 */

