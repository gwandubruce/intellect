package com.intellect.messaging.kafka;

import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * KAFKA ADVANCED CONSUMER
 * 
 * Memory Aid: "Mail Reader" - Reads messages from mailbox (partition) in order
 * 
 * Key Concepts:
 * 1. Consumer Groups - Multiple consumers working together
 * 2. Partition Assignment - How partitions are assigned to consumers
 * 3. Offset Management - Track which messages have been read
 * 4. Rebalancing - Redistribute partitions when consumers join/leave
 * 5. Commit Strategies - When to commit offsets
 * 6. Manual vs Auto Commit - Control over offset commits
 */
public class KafkaAdvancedConsumer {
    
    /**
     * ✅ GOOD: Consumer Group
     * 
     * Multiple consumers in same group share partitions
     */
    static class ConsumerGroupExample {
        
        public void configureConsumerGroup() {
            Map<String, Object> config = new HashMap<>();
            
            // ✅ GOOD: Consumer group configuration
            config.put("group.id", "order-processors");  // Same group = share partitions
            config.put("bootstrap.servers", "localhost:9092");
            config.put("key.deserializer", "org.apache.kafka.common.serialization.StringDeserializer");
            config.put("value.deserializer", "org.apache.kafka.common.serialization.StringDeserializer");
            
            // ✅ How it works:
            // - Topic has 3 partitions
            // - Consumer group has 2 consumers
            // - Consumer 1: partitions 0, 1
            // - Consumer 2: partition 2
            // - If Consumer 3 joins: rebalancing occurs
        }
    }
    
    /**
     * ✅ GOOD: Manual Offset Commit
     * 
     * Control when offsets are committed
     */
    static class ManualCommitExample {
        
        public void manualCommit() {
            Map<String, Object> config = new HashMap<>();
            
            // ✅ GOOD: Disable auto-commit
            config.put("enable.auto.commit", false);
            
            // Usage:
            // while (true) {
            //     ConsumerRecords<String, String> records = consumer.poll(Duration.ofMillis(100));
            //     for (ConsumerRecord<String, String> record : records) {
            //         processRecord(record);
            //     }
            //     // ✅ Commit after processing all records
            //     consumer.commitSync();  // or commitAsync()
            // }
            
            // ✅ Benefits:
            // - Commit only after successful processing
            // - At-least-once semantics
            // - Control over commit timing
        }
    }
    
    /**
     * ✅ GOOD: Auto Commit (Simple Cases)
     * 
     * Automatic offset commits
     */
    static class AutoCommitExample {
        
        public void autoCommit() {
            Map<String, Object> config = new HashMap<>();
            
            // ✅ GOOD: Enable auto-commit
            config.put("enable.auto.commit", true);
            config.put("auto.commit.interval.ms", 5000);  // Commit every 5 seconds
            
            // ✅ Use when:
            // - Processing is idempotent
            // - Can tolerate duplicate processing
            // - Simpler code
        }
    }
    
    /**
     * ✅ GOOD: Offset Management Strategies
     */
    static class OffsetManagementExample {
        
        public void offsetStrategies() {
            // ✅ Strategy 1: Earliest - Read from beginning
            // config.put("auto.offset.reset", "earliest");
            
            // ✅ Strategy 2: Latest - Read only new messages (default)
            // config.put("auto.offset.reset", "latest");
            
            // ✅ Strategy 3: None - Throw exception if no offset
            // config.put("auto.offset.reset", "none");
            
            // ✅ Strategy 4: Seek to specific offset
            // consumer.seek(partition, offset);
            
            // ✅ Strategy 5: Seek to beginning
            // consumer.seekToBeginning(Collections.singletonList(partition));
            
            // ✅ Strategy 6: Seek to end
            // consumer.seekToEnd(Collections.singletonList(partition));
        }
    }
    
    /**
     * ✅ GOOD: Handling Rebalancing
     * 
     * Rebalancing occurs when consumers join/leave group
     */
    static class RebalancingExample {
        
        public void handleRebalancing() {
            // ✅ GOOD: Implement ConsumerRebalanceListener
            // consumer.subscribe(Collections.singletonList("topic"), new ConsumerRebalanceListener() {
            //     @Override
            //     public void onPartitionsRevoked(Collection<TopicPartition> partitions) {
            //         // ✅ Save state before losing partitions
            //         commitOffsets();
            //         closeResources();
            //     }
            //     
            //     @Override
            //     public void onPartitionsAssigned(Collection<TopicPartition> partitions) {
            //         // ✅ Restore state after getting partitions
            //         restoreOffsets();
            //         initializeResources();
            //     }
            // });
        }
    }
    
    /**
     * ✅ GOOD: Consumer with Prefetch/Backpressure
     * 
     * Control how many records to fetch
     */
    static class PrefetchExample {
        
        public void configurePrefetch() {
            Map<String, Object> config = new HashMap<>();
            
            // ✅ GOOD: Control fetch size
            config.put("max.partition.fetch.bytes", 1048576);  // 1MB per partition
            config.put("max.poll.records", 500);  // Max records per poll
            
            // ✅ Benefits:
            // - Control memory usage
            // - Prevent overwhelming consumer
            // - Better backpressure handling
        }
    }
    
    /**
     * ✅ GOOD: Multi-threaded Consumer
     * 
     * Process records in parallel
     */
    static class MultiThreadedConsumerExample {
        
        public void multiThreadedConsumer() {
            // ✅ GOOD: One consumer thread, multiple worker threads
            // ExecutorService executor = Executors.newFixedThreadPool(10);
            // 
            // while (true) {
            //     ConsumerRecords<String, String> records = consumer.poll(Duration.ofMillis(100));
            //     for (ConsumerRecord<String, String> record : records) {
            //         executor.submit(() -> processRecord(record));
            //     }
            //     // Commit after all records submitted
            //     consumer.commitSync();
            // }
            
            // ✅ Benefits:
            // - Parallel processing
            // - Better throughput
            // - Careful: Maintain ordering per partition
        }
    }
    
    /**
     * ✅ GOOD: Consumer with Error Handling
     * 
     * Handle processing errors gracefully
     */
    static class ErrorHandlingExample {
        
        public void handleErrors() {
            // ✅ GOOD: Error handling strategy
            // while (true) {
            //     ConsumerRecords<String, String> records = consumer.poll(Duration.ofMillis(100));
            //     for (ConsumerRecord<String, String> record : records) {
            //         try {
            //             processRecord(record);
            //         } catch (Exception e) {
            //             // ✅ Strategy 1: Log and continue
            //             logError(record, e);
            //             
            //             // ✅ Strategy 2: Send to dead letter queue
            //             sendToDLQ(record, e);
            //             
            //             // ✅ Strategy 3: Retry with backoff
            //             retryWithBackoff(record);
            //         }
            //     }
            //     consumer.commitSync();
            // }
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Auto Commit with Long Processing
     */
    static class AutoCommitLongProcessingAntiPattern {
        
        public void autoCommitWithLongProcessing() {
            // ❌ BAD: Auto-commit with slow processing
            // config.put("enable.auto.commit", true);
            // config.put("auto.commit.interval.ms", 5000);
            // 
            // while (true) {
            //     ConsumerRecords<String, String> records = consumer.poll(Duration.ofMillis(100));
            //     for (ConsumerRecord<String, String> record : records) {
            //         processRecord(record);  // Takes 10 seconds
            //     }
            //     // ❌ PROBLEM: Auto-commit happens while processing
            //     // If consumer crashes, messages might be lost
            // }
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Commit Before Processing
     */
    static class CommitBeforeProcessingAntiPattern {
        
        public void commitBeforeProcessing() {
            // ❌ BAD: Commit before processing
            // while (true) {
            //     ConsumerRecords<String, String> records = consumer.poll(Duration.ofMillis(100));
            //     consumer.commitSync();  // ❌ Commit before processing
            //     for (ConsumerRecord<String, String> record : records) {
            //         processRecord(record);  // If this fails, message is lost
            //     }
            // }
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - No Rebalancing Handling
     */
    static class NoRebalancingHandlingAntiPattern {
        
        public void noRebalancingHandling() {
            // ❌ BAD: No rebalancing listener
            // consumer.subscribe(Collections.singletonList("topic"));
            // // ❌ PROBLEM: State lost during rebalancing
            // // ❌ PROBLEM: Duplicate processing
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Kafka Advanced Consumer ===\n");
        System.out.println("1. Consumer Groups - Share partitions");
        System.out.println("2. Manual Commit - Control offset commits");
        System.out.println("3. Auto Commit - Automatic offset commits");
        System.out.println("4. Offset Management - Control where to start reading");
        System.out.println("5. Rebalancing - Handle consumer join/leave");
        System.out.println("6. Prefetch - Control fetch size");
        System.out.println("7. Multi-threaded - Parallel processing");
        System.out.println("8. Error Handling - Graceful error handling");
    }
}

/**
 * KEY CONCEPTS:
 * 
 * CONSUMER GROUPS:
 * - Multiple consumers share partitions
 * - Each partition consumed by one consumer in group
 * - Rebalancing when consumers join/leave
 * 
 * OFFSET COMMIT:
 * - Manual: Control when to commit
 * - Auto: Automatic commits
 * - Commit after processing (at-least-once)
 * 
 * REBALANCING:
 * - Occurs when consumers join/leave
 * - Implement ConsumerRebalanceListener
 * - Save/restore state
 * 
 * BEST PRACTICES:
 * 1. Use manual commit for critical processing
 * 2. Commit after successful processing
 * 3. Handle rebalancing properly
 * 4. Use appropriate prefetch settings
 * 5. Handle errors gracefully
 * 6. Monitor consumer lag
 */

