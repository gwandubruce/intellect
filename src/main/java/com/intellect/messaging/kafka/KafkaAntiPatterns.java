package com.intellect.messaging.kafka;

import java.util.*;

/**
 * KAFKA ANTI-PATTERNS
 * 
 * Common mistakes and anti-patterns when using Kafka
 * 
 * These patterns work in small scale but fail at production scale
 */
public class KafkaAntiPatterns {
    
    /**
     * ANTI-PATTERN 1: No Partition Key
     * 
     * Problem: Messages distributed randomly, no ordering
     */
    static class NoPartitionKeyAntiPattern {
        
        public void noPartitionKey() {
            // ❌ BAD: No partition key
            // ProducerRecord<String, String> record = new ProducerRecord<>(
            //     "topic", null, "value"  // ❌ null key
            // );
            
            // ❌ PROBLEM:
            // - Round-robin partition assignment
            // - No ordering guarantee
            // - Related messages in different partitions
            // - Can't ensure ordering per entity
        }
    }
    
    /**
     * ANTI-PATTERN 2: Too Many Partitions
     * 
     * Problem: Overhead outweighs benefits
     */
    static class TooManyPartitionsAntiPattern {
        
        public void tooManyPartitions() {
            // ❌ BAD: 1000 partitions for 3 consumers
            // - Each consumer handles 333 partitions
            // - High file handle overhead
            // - Memory overhead
            // - Slow rebalancing
            
            // ✅ GOOD: 6-9 partitions for 3 consumers
        }
    }
    
    /**
     * ANTI-PATTERN 3: Auto Commit with Long Processing
     * 
     * Problem: Messages lost if consumer crashes
     */
    static class AutoCommitLongProcessingAntiPattern {
        
        public void autoCommitLongProcessing() {
            // ❌ BAD: Auto-commit with slow processing
            // config.put("enable.auto.commit", true);
            // config.put("auto.commit.interval.ms", 5000);
            // 
            // while (true) {
            //     ConsumerRecords<String, String> records = consumer.poll(Duration.ofMillis(100));
            //     for (ConsumerRecord<String, String> record : records) {
            //         processRecord(record);  // Takes 10 seconds
            //     }
            //     // ❌ Auto-commit happens while processing
            //     // If crash, messages might be lost
            // }
        }
    }
    
    /**
     * ANTI-PATTERN 4: Commit Before Processing
     * 
     * Problem: Messages lost if processing fails
     */
    static class CommitBeforeProcessingAntiPattern {
        
        public void commitBeforeProcessing() {
            // ❌ BAD: Commit before processing
            // while (true) {
            //     ConsumerRecords<String, String> records = consumer.poll(Duration.ofMillis(100));
            //     consumer.commitSync();  // ❌ Commit first
            //     for (ConsumerRecord<String, String> record : records) {
            //         processRecord(record);  // If fails, message lost
            //     }
            // }
        }
    }
    
    /**
     * ANTI-PATTERN 5: Synchronous Sends
     * 
     * Problem: Blocks threads, poor performance
     */
    static class SynchronousSendsAntiPattern {
        
        public void synchronousSends() {
            // ❌ BAD: Blocking sends
            // Future<RecordMetadata> future = producer.send(record);
            // RecordMetadata metadata = future.get();  // ❌ Blocks
            
            // ❌ PROBLEM:
            // - Blocks thread
            // - Poor throughput
            // - Defeats async messaging
        }
    }
    
    /**
     * ANTI-PATTERN 6: No Error Handling
     * 
     * Problem: Silent failures, no visibility
     */
    static class NoErrorHandlingAntiPattern {
        
        public void noErrorHandling() {
            // ❌ BAD: No error handling
            // producer.send(record);  // Fire and forget
            // 
            // while (true) {
            //     ConsumerRecords<String, String> records = consumer.poll(Duration.ofMillis(100));
            //     for (ConsumerRecord<String, String> record : records) {
            //         processRecord(record);  // ❌ No try-catch
            //     }
            // }
        }
    }
    
    /**
     * ANTI-PATTERN 7: Single Consumer for High Throughput
     * 
     * Problem: Bottleneck, can't scale
     */
    static class SingleConsumerAntiPattern {
        
        public void singleConsumer() {
            // ❌ BAD: One consumer for high-throughput topic
            // - Can't process fast enough
            // - Consumer lag increases
            // - Can't scale horizontally
            
            // ✅ GOOD: Multiple consumers in consumer group
        }
    }
    
    /**
     * ANTI-PATTERN 8: No Dead Letter Queue
     * 
     * Problem: Failed messages lost
     */
    static class NoDLQAntiPattern {
        
        public void noDLQ() {
            // ❌ BAD: No DLQ
            // while (true) {
            //     ConsumerRecords<String, String> records = consumer.poll(Duration.ofMillis(100));
            //     for (ConsumerRecord<String, String> record : records) {
            //         try {
            //             processRecord(record);
            //         } catch (Exception e) {
            //             logger.error("Failed", e);  // ❌ Just log
            //             // Message is lost
            //         }
            //     }
            //     consumer.commitSync();
            // }
        }
    }
    
    /**
     * ANTI-PATTERN 9: Wrong Isolation Level
     * 
     * Problem: Reading uncommitted messages
     */
    static class WrongIsolationLevelAntiPattern {
        
        public void wrongIsolationLevel() {
            Map<String, Object> config = new HashMap<>();
            
            // ❌ BAD: Reading uncommitted messages
            config.put("isolation.level", "read_uncommitted");  // ❌ Default
            
            // ❌ PROBLEM:
            // - May read messages that will be aborted
            // - Inconsistent state
            // - Not transactional
        }
    }
    
    /**
     * ANTI-PATTERN 10: No Monitoring
     * 
     * Problem: No visibility into system health
     */
    static class NoMonitoringAntiPattern {
        
        public void noMonitoring() {
            // ❌ BAD: No monitoring
            // - Don't know consumer lag
            // - Don't know throughput
            // - Don't know errors
            // - Can't optimize
            
            // ✅ GOOD: Monitor:
            // - Consumer lag
            // - Throughput
            // - Error rate
            // - Partition distribution
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Kafka Anti-Patterns ===\n");
        System.out.println("1. No Partition Key - No ordering");
        System.out.println("2. Too Many Partitions - Overhead");
        System.out.println("3. Auto Commit with Long Processing - Message loss");
        System.out.println("4. Commit Before Processing - Message loss");
        System.out.println("5. Synchronous Sends - Poor performance");
        System.out.println("6. No Error Handling - Silent failures");
        System.out.println("7. Single Consumer - Bottleneck");
        System.out.println("8. No Dead Letter Queue - Lost messages");
        System.out.println("9. Wrong Isolation Level - Inconsistent reads");
        System.out.println("10. No Monitoring - No visibility");
    }
}

/**
 * COMMON ANTI-PATTERNS SUMMARY:
 * 
 * PRODUCER:
 * - No partition key
 * - Synchronous sends
 * - No error handling
 * - Too small batches
 * 
 * CONSUMER:
 * - Auto commit with long processing
 * - Commit before processing
 * - No error handling
 * - Single consumer for high throughput
 * 
 * TOPIC:
 * - Too many partitions
 * - Too few partitions
 * - Wrong replication factor
 * 
 * GENERAL:
 * - No DLQ
 * - Wrong isolation level
 * - No monitoring
 * - No idempotence
 * 
 * HOW TO AVOID:
 * 1. Always use partition keys
 * 2. Use manual commit for critical processing
 * 3. Handle errors properly
 * 4. Use appropriate partition count
 * 5. Monitor your system
 */

