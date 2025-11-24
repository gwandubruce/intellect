package com.intellect.messaging.antipatterns;

import java.util.*;

/**
 * MESSAGE BROKER ANTI-PATTERNS
 * 
 * Common mistakes when using message brokers
 * 
 * These patterns work in small scale but fail at production scale
 */
public class MessageBrokerAntiPatterns {
    
    /**
     * ANTI-PATTERN 1: Database as Queue
     * 
     * Problem: Using database tables as message queues
     */
    static class DatabaseAsQueueAntiPattern {
        
        public void databaseAsQueue() {
            // ❌ BAD: Using database as queue
            // while (true) {
            //     List<Task> tasks = taskRepository.findPendingTasks();
            //     for (Task task : tasks) {
            //         processTask(task);
            //         taskRepository.markAsCompleted(task.getId());
            //     }
            //     Thread.sleep(1000);  // Poll every second
            // }
            
            // ❌ PROBLEM:
            // - Constant database polling
            // - High database load
            // - Poor performance
            // - Doesn't scale
            
            // ✅ GOOD: Use proper message queue (Kafka, RabbitMQ)
        }
    }
    
    /**
     * ANTI-PATTERN 2: No Error Handling
     * 
     * Problem: Failed messages are lost
     */
    static class NoErrorHandlingAntiPattern {
        
        public void noErrorHandling() {
            // ❌ BAD: No error handling
            // @KafkaListener(topics = "orders")
            // public void consume(String message) {
            //     processMessage(message);  // ❌ May throw exception
            //     // Message lost if exception thrown
            // }
            
            // ❌ PROBLEM:
            // - Messages lost on errors
            // - No retry mechanism
            // - No dead letter queue
        }
    }
    
    /**
     * ANTI-PATTERN 3: Synchronous Blocking
     * 
     * Problem: Blocks threads, poor performance
     */
    static class SynchronousBlockingAntiPattern {
        
        public void synchronousBlocking() {
            // ❌ BAD: Blocking operations
            // @KafkaListener(topics = "orders")
            // public void consume(String message) {
            //     // ❌ BAD: Blocking I/O
            //     String result = httpClient.get("http://external-api.com/data");
            //     // Thread blocked waiting for response
            // }
            
            // ❌ PROBLEM:
            // - Blocks threads
            // - Poor resource utilization
            // - Low throughput
        }
    }
    
    /**
     * ANTI-PATTERN 4: No Idempotency
     * 
     * Problem: Duplicate processing
     */
    static class NoIdempotencyAntiPattern {
        
        public void noIdempotency() {
            // ❌ BAD: Not idempotent
            // @KafkaListener(topics = "orders")
            // public void consume(String message) {
            //     Order order = parseOrder(message);
            //     // ❌ BAD: Process without checking if already processed
            //     processPayment(order);  // May process twice
            // }
            
            // ❌ PROBLEM:
            // - Duplicate processing
            // - Inconsistent state
            // - Data corruption
        }
    }
    
    /**
     * ANTI-PATTERN 5: No Dead Letter Queue
     * 
     * Problem: Failed messages lost
     */
    static class NoDLQAntiPattern {
        
        public void noDLQ() {
            // ❌ BAD: No DLQ
            // @KafkaListener(topics = "orders")
            // public void consume(String message) {
            //     try {
            //         processMessage(message);
            //     } catch (Exception e) {
            //         logger.error("Failed", e);  // ❌ Just log
            //         // Message is lost
            //     }
            // }
        }
    }
    
    /**
     * ANTI-PATTERN 6: Wrong Message Ordering
     * 
     * Problem: Messages processed out of order
     */
    static class WrongMessageOrderingAntiPattern {
        
        public void wrongOrdering() {
            // ❌ BAD: No partition key, messages out of order
            // kafkaTemplate.send("orders", null, "order-1");  // ❌ No key
            // kafkaTemplate.send("orders", null, "order-2");
            // kafkaTemplate.send("orders", null, "order-3");
            // // Messages may arrive out of order
            
            // ❌ PROBLEM:
            // - No ordering guarantee
            // - Inconsistent state
            // - Race conditions
        }
    }
    
    /**
     * ANTI-PATTERN 7: No Monitoring
     * 
     * Problem: No visibility into system health
     */
    static class NoMonitoringAntiPattern {
        
        public void noMonitoring() {
            // ❌ BAD: No monitoring
            // - Don't know consumer lag
            // - Don't know message throughput
            // - Don't know error rate
            // - Can't detect issues
        }
    }
    
    /**
     * ANTI-PATTERN 8: Too Many Consumers
     * 
     * Problem: Over-partitioning, overhead
     */
    static class TooManyConsumersAntiPattern {
        
        public void tooManyConsumers() {
            // ❌ BAD: Too many consumers
            // - 100 consumers for 10 partitions
            // - Most consumers idle
            // - High overhead
            // - Wasted resources
        }
    }
    
    /**
     * ANTI-PATTERN 9: No Backpressure Handling
     * 
     * Problem: Consumer overwhelmed
     */
    static class NoBackpressureAntiPattern {
        
        public void noBackpressure() {
            // ❌ BAD: No backpressure
            // @KafkaListener(topics = "orders")
            // public void consume(String message) {
            //     // ❌ Processes all messages immediately
            //     // No rate limiting
            //     // Consumer can be overwhelmed
            // }
        }
    }
    
    /**
     * ANTI-PATTERN 10: Message Too Large
     * 
     * Problem: Large messages cause issues
     */
    static class MessageTooLargeAntiPattern {
        
        public void messageTooLarge() {
            // ❌ BAD: Very large messages
            // String largeMessage = loadLargeFile();  // 100MB file
            // kafkaTemplate.send("topic", "key", largeMessage);
            
            // ❌ PROBLEM:
            // - Network overhead
            // - Memory issues
            // - Slow processing
            // - Broker limits
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Message Broker Anti-Patterns ===\n");
        System.out.println("1. Database as Queue - Polling database");
        System.out.println("2. No Error Handling - Lost messages");
        System.out.println("3. Synchronous Blocking - Poor performance");
        System.out.println("4. No Idempotency - Duplicate processing");
        System.out.println("5. No Dead Letter Queue - Lost messages");
        System.out.println("6. Wrong Message Ordering - Out of order");
        System.out.println("7. No Monitoring - No visibility");
        System.out.println("8. Too Many Consumers - Overhead");
        System.out.println("9. No Backpressure - Consumer overwhelmed");
        System.out.println("10. Message Too Large - Performance issues");
    }
}

/**
 * COMMON ANTI-PATTERNS SUMMARY:
 * 
 * DESIGN:
 * - Database as queue
 * - Wrong message ordering
 * - Message too large
 * 
 * ERROR HANDLING:
 * - No error handling
 * - No dead letter queue
 * - No retry mechanism
 * 
 * PERFORMANCE:
 * - Synchronous blocking
 * - No backpressure
 * - Too many consumers
 * 
 * RELIABILITY:
 * - No idempotency
 * - No monitoring
 * - No acknowledgment
 * 
 * HOW TO AVOID:
 * 1. Use proper message brokers
 * 2. Handle errors properly
 * 3. Use async processing
 * 4. Implement idempotency
 * 5. Configure DLQ
 * 6. Use partition keys for ordering
 * 7. Monitor your system
 * 8. Handle backpressure
 * 9. Keep messages small
 * 10. Use appropriate consumer count
 */

