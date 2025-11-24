package com.intellect.systemdesign.antipatterns;

import java.util.*;
import java.util.concurrent.*;

/**
 * SCALABILITY ANTI-PATTERNS
 * 
 * Common mistakes that prevent systems from scaling
 * 
 * These patterns work for small systems but fail at scale
 */
public class ScalabilityAntiPatterns {
    
    /**
     * ANTI-PATTERN 1: Database as Queue
     * 
     * Problem: Using database tables as message queues
     * 
     * Symptoms:
     * - Polling database constantly
     * - High database load
     * - Poor performance at scale
     */
    static class DatabaseAsQueue {
        // ❌ BAD: Using database as queue
        public class TaskProcessor {
            public void processTasks() {
                while (true) {
                    // ❌ BAD: Polling database every second
                    List<Task> tasks = taskRepository.findPendingTasks();
                    
                    for (Task task : tasks) {
                        processTask(task);
                        taskRepository.markAsCompleted(task.getId());
                    }
                    
                    try {
                        Thread.sleep(1000);  // Poll every second
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
            
            // ❌ PROBLEM:
            // - Constant database polling
            // - Database becomes bottleneck
            // - Wastes resources
            // - Doesn't scale
        }
        
        // ✅ GOOD: Use proper message queue (RabbitMQ, Kafka, etc.)
    }
    
    /**
     * ANTI-PATTERN 2: N+1 Query Problem
     * 
     * Problem: Executing N+1 queries instead of one
     * 
     * Symptoms:
     * - One query to get list, then N queries for each item
     * - Slow performance with large datasets
     * - High database load
     */
    static class NPlusOneQueryProblem {
        // ❌ BAD: N+1 queries
        public class OrderService {
            public List<OrderDTO> getOrdersWithUsers() {
                List<Order> orders = orderRepository.findAll();  // Query 1
                
                List<OrderDTO> result = new ArrayList<>();
                for (Order order : orders) {
                    // ❌ BAD: Query for each order (N queries)
                    User user = userRepository.findById(order.getUserId());
                    result.add(new OrderDTO(order, user));
                }
                
                // Total: 1 + N queries (N+1 problem)
                return result;
            }
        }
        
        // ✅ GOOD: Use JOIN or batch loading
        // SELECT o.*, u.* FROM orders o JOIN users u ON o.user_id = u.id
    }
    
    /**
     * ANTI-PATTERN 3: Synchronous Blocking Calls
     * 
     * Problem: Making blocking calls that wait for responses
     * 
     * Symptoms:
     * - Threads blocked waiting for responses
     * - Poor resource utilization
     * - System becomes unresponsive
     */
    static class SynchronousBlockingCalls {
        // ❌ BAD: Blocking calls
        public class OrderService {
            public Order processOrder(Order order) {
                // ❌ BAD: Blocking call to payment service
                PaymentResult payment = paymentService.processPayment(order);
                
                // ❌ BAD: Blocking call to inventory service
                InventoryResult inventory = inventoryService.reserveItems(order);
                
                // ❌ BAD: Blocking call to email service
                emailService.sendConfirmation(order);
                
                // ❌ PROBLEM:
                // - Thread blocked for entire duration
                // - Can't handle other requests
                // - Poor scalability
                
                return order;
            }
        }
        
        // ✅ GOOD: Use async/CompletableFuture
        // CompletableFuture<PaymentResult> payment = paymentService.processPaymentAsync(order);
    }
    
    /**
     * ANTI-PATTERN 4: No Caching
     * 
     * Problem: Not caching frequently accessed data
     * 
     * Symptoms:
     * - Repeated database queries for same data
     * - Slow response times
     * - High database load
     */
    static class NoCachingAntiPattern {
        // ❌ BAD: No caching
        public class ProductService {
            public Product getProduct(Long id) {
                // ❌ BAD: Always hits database
                return productRepository.findById(id);
            }
            
            public List<Product> getPopularProducts() {
                // ❌ BAD: Expensive query every time
                return productRepository.findPopularProducts();
            }
            
            // ❌ PROBLEM:
            // - Same data queried repeatedly
            // - Database overloaded
            // - Slow response times
        }
        
        // ✅ GOOD: Use caching (Redis, Caffeine, etc.)
        // @Cacheable("products")
        // public Product getProduct(Long id) { ... }
    }
    
    /**
     * ANTI-PATTERN 5: In-Memory State
     * 
     * Problem: Storing state in application memory
     * 
     * Symptoms:
     * - State lost on restart
     * - Can't scale horizontally
     * - Sticky sessions required
     */
    static class InMemoryStateAntiPattern {
        // ❌ BAD: In-memory state
        public class ShoppingCartService {
            private Map<Long, ShoppingCart> carts = new ConcurrentHashMap<>();
            
            public void addItem(Long userId, Item item) {
                ShoppingCart cart = carts.get(userId);
                if (cart == null) {
                    cart = new ShoppingCart();
                    carts.put(userId, cart);
                }
                cart.addItem(item);
                
                // ❌ PROBLEM:
                // - State lost on restart
                // - Can't scale to multiple instances
                // - Requires sticky sessions
            }
        }
        
        // ✅ GOOD: Use external state store (Redis, Database)
    }
    
    /**
     * ANTI-PATTERN 6: Single Point of Failure
     * 
     * Problem: Critical components have no redundancy
     * 
     * Symptoms:
     * - One component failure brings down system
     * - No failover mechanism
     * - Poor availability
     */
    static class SinglePointOfFailure {
        // ❌ BAD: Single database
        public class Application {
            private DataSource dataSource;  // ❌ Single database
            
            // ❌ PROBLEM:
            // - Database failure = system down
            // - No redundancy
            // - No failover
        }
        
        // ✅ GOOD: Database replication, load balancing, redundancy
    }
    
    /**
     * ANTI-PATTERN 7: Tight Coupling
     * 
     * Problem: Services directly depend on each other
     * 
     * Symptoms:
     * - Service A directly calls Service B
     * - Cascading failures
     * - Can't deploy independently
     */
    static class TightCouplingAntiPattern {
        // ❌ BAD: Direct service calls
        public class OrderService {
            private PaymentService paymentService;  // ❌ Direct dependency
            private InventoryService inventoryService;  // ❌ Direct dependency
            private EmailService emailService;  // ❌ Direct dependency
            
            public void createOrder(Order order) {
                // ❌ BAD: Direct synchronous calls
                paymentService.processPayment(order);
                inventoryService.reserveItems(order);
                emailService.sendConfirmation(order);
                
                // ❌ PROBLEM:
                // - If payment service is down, orders fail
                // - Cascading failures
                // - Can't scale independently
            }
        }
        
        // ✅ GOOD: Use message queues, event-driven architecture
    }
    
    /**
     * ANTI-PATTERN 8: No Rate Limiting
     * 
     * Problem: No protection against excessive requests
     * 
     * Symptoms:
     * - One user can overwhelm system
     * - DDoS vulnerability
     * - Resource exhaustion
     */
    static class NoRateLimitingAntiPattern {
        // ❌ BAD: No rate limiting
        @org.springframework.web.bind.annotation.RestController
        public class ApiController {
            @org.springframework.web.bind.annotation.GetMapping("/api/data")
            public Data getData() {
                // ❌ BAD: No rate limiting
                // Any client can call this 1000 times/second
                return expensiveOperation();
            }
            
            // ❌ PROBLEM:
            // - One client can overwhelm system
            // - No protection against abuse
            // - Resource exhaustion
        }
        
        // ✅ GOOD: Implement rate limiting (Redis, Guava RateLimiter)
    }
    
    /**
     * ANTI-PATTERN 9: Synchronous File I/O
     * 
     * Problem: Blocking file operations in request threads
     * 
     * Symptoms:
     * - Threads blocked on file I/O
     * - Poor concurrency
     * - Slow response times
     */
    static class SynchronousFileIO {
        // ❌ BAD: Synchronous file I/O
        public class FileService {
            public String readFile(String path) {
                // ❌ BAD: Blocking I/O
                try {
                    return new String(java.nio.file.Files.readAllBytes(
                        java.nio.file.Paths.get(path)));
                } catch (java.io.IOException e) {
                    throw new RuntimeException(e);
                }
                
                // ❌ PROBLEM:
                // - Thread blocked during I/O
                // - Poor resource utilization
                // - Doesn't scale
            }
        }
        
        // ✅ GOOD: Use async I/O (NIO, CompletableFuture)
    }
    
    /**
     * ANTI-PATTERN 10: No Connection Pooling
     * 
     * Problem: Creating new connections for each request
     * 
     * Symptoms:
     * - High connection overhead
     * - Connection exhaustion
     * - Poor performance
     */
    static class NoConnectionPooling {
        // ❌ BAD: No connection pooling
        public class DatabaseService {
            public void queryDatabase() {
                // ❌ BAD: New connection every time
                try (Connection conn = DriverManager.getConnection(url, user, pass)) {
                    // Query database
                }
                
                // ❌ PROBLEM:
                // - Connection creation is expensive
                // - Can exhaust database connections
                // - Poor performance
            }
        }
        
        // ✅ GOOD: Use connection pooling (HikariCP)
    }
    
    // Helper classes
    static class Task { Long getId() { return null; } }
    static class TaskRepository {
        List<Task> findPendingTasks() { return null; }
        void markAsCompleted(Long id) {}
    }
    static class Order { Long getUserId() { return null; } }
    static class OrderDTO {}
    static class OrderRepository { List<Order> findAll() { return null; } }
    static class User {}
    static class UserRepository { User findById(Long id) { return null; } }
    static class PaymentResult {}
        static class InventoryResult {}
        static class PaymentService { PaymentResult processPayment(Order o) { return null; } }
        static class InventoryService { InventoryResult reserveItems(Order o) { return null; } }
        static class EmailService { void sendConfirmation(Order o) {} }
        static class Product {}
        static class ProductRepository {
            Product findById(Long id) { return null; }
            List<Product> findPopularProducts() { return null; }
        }
        static class ShoppingCart { void addItem(Item i) {} }
        static class Item {}
        static class Data {}
        static Data expensiveOperation() { return null; }
        static void processTask(Task t) {}
    
    public static void main(String[] args) {
        System.out.println("=== Scalability Anti-Patterns ===\n");
        System.out.println("1. Database as Queue - Polling database");
        System.out.println("2. N+1 Query Problem - Multiple queries");
        System.out.println("3. Synchronous Blocking - Thread blocking");
        System.out.println("4. No Caching - Repeated queries");
        System.out.println("5. In-Memory State - Can't scale horizontally");
        System.out.println("6. Single Point of Failure - No redundancy");
        System.out.println("7. Tight Coupling - Direct dependencies");
        System.out.println("8. No Rate Limiting - Resource exhaustion");
        System.out.println("9. Synchronous File I/O - Blocking operations");
        System.out.println("10. No Connection Pooling - Connection overhead");
    }
}

/**
 * HOW TO IDENTIFY SCALABILITY ISSUES:
 * 
 * 1. Performance metrics:
 *    - Response time increases with load
 *    - Throughput plateaus early
 *    - Resource utilization spikes
 * 
 * 2. Database issues:
 *    - High query count
 *    - Slow queries
 *    - Connection pool exhaustion
 * 
 * 3. Resource issues:
 *    - Thread pool exhaustion
 *    - Memory leaks
 *    - CPU spikes
 * 
 * SOLUTIONS:
 * 
 * 1. Use proper message queues
 * 2. Implement caching strategies
 * 3. Use async/await patterns
 * 4. Implement connection pooling
 * 5. Use external state stores
 * 6. Add redundancy and failover
 * 7. Implement rate limiting
 * 8. Use async I/O
 * 9. Optimize database queries
 * 10. Implement proper monitoring
 */

