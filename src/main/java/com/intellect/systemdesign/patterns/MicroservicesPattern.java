package com.intellect.systemdesign.patterns;

/**
 * MICROSERVICES PATTERN
 * 
 * Memory Aid: "Specialized Shops" - Each shop does one thing well
 * 
 * Pattern: Break application into small, independent services
 * 
 * Key Principles:
 * 1. Single Responsibility - Each service does one thing
 * 2. Independent Deployment - Deploy services separately
 * 3. Independent Scaling - Scale services independently
 * 4. Technology Diversity - Use different tech stacks
 * 5. Fault Isolation - One service failure doesn't break others
 */
public class MicroservicesPattern {
    
    /**
     * ✅ GOOD: Proper Microservices Architecture
     */
    static class GoodMicroservicesArchitecture {
        
        // Service 1: User Service
        public class UserService {
            // Only handles user-related operations
            public User createUser(String name, String email) { return null; }
            public User getUser(Long id) { return null; }
            public void updateUser(Long id, User user) {}
            public void deleteUser(Long id) {}
            
            // ✅ Has its own database
            // ✅ Can be deployed independently
            // ✅ Can be scaled independently
        }
        
        // Service 2: Order Service
        public class OrderService {
            // Only handles order-related operations
            public Order createOrder(Long userId, List<Item> items) { return null; }
            public Order getOrder(Long id) { return null; }
            public void cancelOrder(Long id) {}
            
            // ✅ Has its own database
            // ✅ Communicates with UserService via API
            // ✅ Independent from UserService
        }
        
        // Service 3: Payment Service
        public class PaymentService {
            // Only handles payment operations
            public Payment processPayment(Long orderId, double amount) { return null; }
            public Payment getPayment(Long id) { return null; }
            public void refundPayment(Long id) {}
            
            // ✅ Has its own database
            // ✅ Independent service
        }
        
        // ✅ BENEFITS:
        // - Independent deployment
        // - Independent scaling
        // - Technology diversity
        // - Fault isolation
        // - Team autonomy
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Distributed Monolith
     */
    static class DistributedMonolithAntiPattern {
        
        // ❌ BAD: Services are tightly coupled
        public class UserService {
            private OrderService orderService;  // ❌ Direct dependency
            private PaymentService paymentService;  // ❌ Direct dependency
            
            public void createUser(String name) {
                // ❌ BAD: Synchronous calls to other services
                orderService.initializeUserOrders(name);
                paymentService.createPaymentAccount(name);
                
                // ❌ PROBLEM: If OrderService is down, can't create user
                // ❌ PROBLEM: Services must be deployed together
                // ❌ PROBLEM: Not actually independent
            }
        }
        
        // ❌ BAD: Shared database
        public class OrderService {
            // ❌ BAD: All services share same database
            // Direct access to shared 'users' table
            // ❌ No service boundaries
        }
        
        // ❌ PROBLEMS:
        // - Services are not independent
        // - Must deploy together
        // - Shared database = tight coupling
        // - Cascading failures
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Nanoservices (Too Small)
     */
    static class NanoservicesAntiPattern {
        
        // ❌ BAD: Service is too small
        public class GetUserService {
            public User getUser(Long id) { return null; }
            // ❌ Only one method!
        }
        
        public class CreateUserService {
            public User createUser(String name) { return null; }
            // ❌ Only one method!
        }
        
        public class UpdateUserService {
            public void updateUser(Long id, User user) {}
            // ❌ Only one method!
        }
        
        // ❌ PROBLEMS:
        // - Too many services to manage
        // - Network overhead
        // - Operational complexity
        // - No real benefit
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Chatty Services
     */
    static class ChattyServicesAntiPattern {
        
        // ❌ BAD: Too many service calls
        public class OrderService {
            public Order getOrderWithDetails(Long orderId) {
                Order order = getOrder(orderId);
                
                // ❌ BAD: Multiple service calls for one operation
                User user = userService.getUser(order.getUserId());
                List<Item> items = itemService.getItems(order.getItemIds());
                Payment payment = paymentService.getPayment(order.getPaymentId());
                Shipping shipping = shippingService.getShipping(order.getShippingId());
                
                // ❌ PROBLEM: 5 network calls for one operation
                // ❌ PROBLEM: Slow response time
                // ❌ PROBLEM: High latency
                
                return order;
            }
        }
        
        // ✅ GOOD: Use API Gateway or BFF (Backend for Frontend)
        // Single endpoint that aggregates data
    }
    
    // Helper classes
    static class User {}
    static class Order {
        Long getUserId() { return null; }
        List<Long> getItemIds() { return null; }
        Long getPaymentId() { return null; }
        Long getShippingId() { return null; }
    }
    static class Item {}
    static class Payment {}
    static class Shipping {}
    static class OrderService {
        Order getOrder(Long id) { return null; }
    }
    static class UserService {
        User getUser(Long id) { return null; }
    }
    static class ItemService {
        List<Item> getItems(List<Long> ids) { return null; }
    }
    static class PaymentService {
        Payment getPayment(Long id) { return null; }
    }
    static class ShippingService {
        Shipping getShipping(Long id) { return null; }
    }
}

/**
 * KEY POINTS TO REMEMBER:
 * 
 * 1. Each service = One business capability
 * 2. Services communicate via APIs (REST, gRPC, messaging)
 * 3. Each service has its own database
 * 4. Services are independently deployable
 * 5. Services can use different technologies
 * 
 * WHEN TO USE:
 * - Large, complex applications
 * - Need independent scaling
 * - Multiple teams working on different features
 * - Need technology diversity
 * 
 * WHEN NOT TO USE:
 * - Small applications (use monolith)
 * - Simple CRUD applications
 * - Team is small
 * - Can't handle operational complexity
 * 
 * COMMON MISTAKES:
 * 1. Creating too many small services (nanoservices)
 * 2. Services too tightly coupled (distributed monolith)
 * 3. Shared database between services
 * 4. Too many synchronous calls (chatty services)
 * 5. No API versioning
 */

