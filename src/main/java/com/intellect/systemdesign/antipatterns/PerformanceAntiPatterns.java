package com.intellect.systemdesign.antipatterns;

import java.util.*;
import java.util.concurrent.*;

/**
 * PERFORMANCE ANTI-PATTERNS
 * 
 * Common mistakes that degrade system performance
 * 
 * These patterns work but are inefficient and slow
 */
public class PerformanceAntiPatterns {
    
    /**
     * ANTI-PATTERN 1: Memory Leaks
     * 
     * Problem: Objects not garbage collected, memory usage grows
     * 
     * Symptoms:
     * - Memory usage continuously increases
     * - OutOfMemoryError after running for a while
     * - System becomes slow over time
     */
    static class MemoryLeakAntiPattern {
        // ❌ BAD: Memory leak with listeners
        public class EventManager {
            private List<EventListener> listeners = new ArrayList<>();
            
            public void addListener(EventListener listener) {
                listeners.add(listener);
                // ❌ BAD: Never removes listeners
                // Objects with listeners can't be garbage collected
            }
            
            // ❌ PROBLEM:
            // - Listeners accumulate
            // - Objects can't be GC'd
            // - Memory leak
        }
        
        // ❌ BAD: Static collections growing
        public class Cache {
            private static Map<String, Object> cache = new HashMap<>();
            
            public void put(String key, Object value) {
                cache.put(key, value);
                // ❌ BAD: Never removes entries
                // Cache grows forever
            }
        }
        
        // ✅ GOOD: Use WeakReference, remove listeners, limit cache size
    }
    
    /**
     * ANTI-PATTERN 2: String Concatenation in Loops
     * 
     * Problem: Using + operator for string concatenation in loops
     * 
     * Symptoms:
     * - Slow string operations
     * - High memory allocation
     * - Poor performance with large strings
     */
    static class StringConcatenationAntiPattern {
        // ❌ BAD: String concatenation in loop
        public String buildString(List<String> items) {
            String result = "";
            for (String item : items) {
                result += item;  // ❌ BAD: Creates new String object each iteration
            }
            return result;
            
            // ❌ PROBLEM:
            // - O(n²) time complexity
            // - Creates many temporary objects
            // - High memory allocation
        }
        
        // ✅ GOOD: Use StringBuilder
        // StringBuilder sb = new StringBuilder();
        // for (String item : items) {
        //     sb.append(item);
        // }
        // return sb.toString();
    }
    
    /**
     * ANTI-PATTERN 3: Eager Loading Everything
     * 
     * Problem: Loading all data upfront instead of on-demand
     * 
     * Symptoms:
     * - Slow initial load
     * - High memory usage
     * - Loading unused data
     */
    static class EagerLoadingAntiPattern {
        // ❌ BAD: Loading everything
        public class OrderService {
            public Order getOrder(Long id) {
                Order order = orderRepository.findById(id);
                
                // ❌ BAD: Eager loading all related data
                order.getItems();  // Loads all items
                order.getUser().getProfile();  // Loads user and profile
                order.getUser().getAddresses();  // Loads all addresses
                order.getPayments();  // Loads all payments
                order.getShipments();  // Loads all shipments
                
                // ❌ PROBLEM:
                // - Loads data that might not be needed
                // - Slow query
                // - High memory usage
                
                return order;
            }
        }
        
        // ✅ GOOD: Lazy loading, load only what's needed
    }
    
    /**
     * ANTI-PATTERN 4: Synchronized on Everything
     * 
     * Problem: Overusing synchronized, causing contention
     * 
     * Symptoms:
     * - Poor concurrency
     * - Threads blocking each other
     * - Low throughput
     */
    static class OverSynchronizationAntiPattern {
        // ❌ BAD: Synchronized on everything
        public class Counter {
            private int count = 0;
            
            public synchronized void increment() {
                count++;  // ❌ BAD: Synchronized for simple operation
            }
            
            public synchronized int getCount() {
                return count;  // ❌ BAD: Synchronized for read
            }
            
            // ❌ PROBLEM:
            // - Unnecessary synchronization
            // - Thread contention
            // - Poor performance
        }
        
        // ✅ GOOD: Use AtomicInteger or ConcurrentHashMap
        // private AtomicInteger count = new AtomicInteger(0);
        // count.incrementAndGet();
    }
    
    /**
     * ANTI-PATTERN 5: Creating Objects in Loops
     * 
     * Problem: Creating expensive objects repeatedly in loops
     * 
     * Symptoms:
     * - High object allocation
     * - Increased GC pressure
     * - Slow performance
     */
    static class ObjectCreationInLoopAntiPattern {
        // ❌ BAD: Creating objects in loop
        public void processItems(List<String> items) {
            for (String item : items) {
                // ❌ BAD: Creating new formatter each iteration
                java.text.SimpleDateFormat formatter = 
                    new java.text.SimpleDateFormat("yyyy-MM-dd");
                String formatted = formatter.format(new Date());
                // Process...
            }
            
            // ❌ PROBLEM:
            // - Creates 1000 formatters for 1000 items
            // - High allocation
            // - GC pressure
        }
        
        // ✅ GOOD: Create once outside loop
        // SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
        // for (String item : items) {
        //     String formatted = formatter.format(new Date());
        // }
    }
    
    /**
     * ANTI-PATTERN 6: No Connection Pooling
     * 
     * Problem: Creating new database connections for each request
     * 
     * Symptoms:
     * - Slow database operations
     * - Connection overhead
     * - Connection exhaustion
     */
    static class NoConnectionPoolingPerformance {
        // ❌ BAD: No connection pooling
        public class DatabaseService {
            public void queryDatabase() {
                // ❌ BAD: New connection every time
                try (Connection conn = DriverManager.getConnection(url, user, pass)) {
                    // Query...
                }
                
                // ❌ PROBLEM:
                // - Connection creation is expensive (100-200ms)
                // - Can exhaust database connections
                // - Poor performance
            }
        }
        
        // ✅ GOOD: Use connection pooling (HikariCP)
    }
    
    /**
     * ANTI-PATTERN 7: Blocking I/O in Request Threads
     * 
     * Problem: Blocking operations in request-handling threads
     * 
     * Symptoms:
     * - Threads blocked waiting for I/O
     * - Poor resource utilization
     * - Low throughput
     */
    static class BlockingIOAntiPattern {
        // ❌ BAD: Blocking I/O
        public class FileService {
            public String readFile(String path) {
                // ❌ BAD: Blocking I/O in request thread
                try {
                    return new String(java.nio.file.Files.readAllBytes(
                        java.nio.file.Paths.get(path)));
                } catch (java.io.IOException e) {
                    throw new RuntimeException(e);
                }
                
                // ❌ PROBLEM:
                // - Thread blocked during I/O
                // - Can't handle other requests
                // - Poor concurrency
            }
        }
        
        // ✅ GOOD: Use async I/O or separate thread pool
    }
    
    /**
     * ANTI-PATTERN 8: Inefficient Collections
     * 
     * Problem: Using wrong collection type for use case
     * 
     * Symptoms:
     * - Slow operations
     * - High memory usage
     * - Poor performance
     */
    static class InefficientCollectionsAntiPattern {
        // ❌ BAD: Using ArrayList for frequent insertions at beginning
        public class TaskQueue {
            private List<Task> tasks = new ArrayList<>();
            
            public void addTask(Task task) {
                tasks.add(0, task);  // ❌ BAD: O(n) operation
            }
            
            // ❌ PROBLEM:
            // - ArrayList.add(0, item) is O(n)
            // - Shifts all elements
            // - Slow for large lists
        }
        
        // ✅ GOOD: Use LinkedList for frequent insertions
        // private LinkedList<Task> tasks = new LinkedList<>();
        // tasks.addFirst(task);  // O(1)
        
        // ❌ BAD: Using HashMap when TreeMap needed
        Map<String, Integer> map = new HashMap<>();  // ❌ If you need sorted order
        
        // ✅ GOOD: Use TreeMap for sorted order
        // Map<String, Integer> map = new TreeMap<>();
    }
    
    /**
     * ANTI-PATTERN 9: No Caching
     * 
     * Problem: Repeatedly computing or fetching same data
     * 
     * Symptoms:
     * - Slow response times
     * - High database load
     * - Repeated computations
     */
    static class NoCachingPerformanceAntiPattern {
        // ❌ BAD: No caching
        public class ProductService {
            public Product getProduct(Long id) {
                // ❌ BAD: Always hits database
                return productRepository.findById(id);
            }
            
            public double calculatePrice(Product product) {
                // ❌ BAD: Recalculates every time
                // Expensive computation
                return product.getBasePrice() * 1.2 * 0.9;  // Complex calculation
            }
        }
        
        // ✅ GOOD: Use caching
        // @Cacheable("products")
        // public Product getProduct(Long id) { ... }
    }
    
    /**
     * ANTI-PATTERN 10: Premature Optimization
     * 
     * Problem: Optimizing before measuring, making code complex
     * 
     * Symptoms:
     * - Overly complex code
     * - Hard to maintain
     * - Optimizing wrong things
     */
    static class PrematureOptimizationAntiPattern {
        // ❌ BAD: Premature optimization
        public class DataProcessor {
            // ❌ BAD: Complex optimization without profiling
            public void processData(List<Data> data) {
                // Using bit manipulation, manual memory management, etc.
                // Without knowing if it's actually a bottleneck
                
                // ❌ PROBLEM:
                // - Code is complex
                // - Hard to maintain
                // - Might not even be a performance issue
            }
        }
        
        // ✅ GOOD: Measure first, optimize bottlenecks
        // 1. Profile the application
        // 2. Identify actual bottlenecks
        // 3. Optimize only those areas
        // 4. Measure improvement
    }
    
    // Helper classes
    interface EventListener {}
    interface Task {}
    interface Data {}
    interface Product {
        double getBasePrice();
    }
    static class Order {
        List<Object> getItems() { return null; }
        User getUser() { return null; }
        List<Object> getPayments() { return null; }
        List<Object> getShipments() { return null; }
    }
    static class User {
        Object getProfile() { return null; }
        List<Object> getAddresses() { return null; }
    }
    static class OrderRepository {
        Order findById(Long id) { return null; }
    }
    static class ProductRepository {
        Product findById(Long id) { return null; }
    }
    static String url, user, pass;
    
    public static void main(String[] args) {
        System.out.println("=== Performance Anti-Patterns ===\n");
        System.out.println("1. Memory Leaks - Objects not GC'd");
        System.out.println("2. String Concatenation in Loops - O(n²) complexity");
        System.out.println("3. Eager Loading - Loading everything upfront");
        System.out.println("4. Over-Synchronization - Unnecessary locking");
        System.out.println("5. Object Creation in Loops - High allocation");
        System.out.println("6. No Connection Pooling - Connection overhead");
        System.out.println("7. Blocking I/O - Thread blocking");
        System.out.println("8. Inefficient Collections - Wrong data structure");
        System.out.println("9. No Caching - Repeated computations");
        System.out.println("10. Premature Optimization - Optimizing without measuring");
    }
}

/**
 * PERFORMANCE OPTIMIZATION PRINCIPLES:
 * 
 * 1. Measure first, optimize later
 * 2. Use profiling tools (JProfiler, VisualVM)
 * 3. Optimize bottlenecks, not everything
 * 4. Use appropriate data structures
 * 5. Avoid premature optimization
 * 6. Cache frequently accessed data
 * 7. Use connection pooling
 * 8. Minimize object creation
 * 9. Use async I/O for blocking operations
 * 10. Monitor and measure continuously
 */

