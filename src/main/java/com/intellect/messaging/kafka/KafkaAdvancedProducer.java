package com.intellect.messaging.kafka;

import java.util.*;
import java.util.concurrent.Future;

/**
 * KAFKA ADVANCED PRODUCER
 * 
 * Memory Aid: "Postal Service" - Sends messages to specific addresses (partitions)
 * 
 * Key Concepts:
 * 1. Partitions - Divide topic into multiple partitions for parallelism
 * 2. Partition Keys - Determine which partition message goes to
 * 3. Custom Partitioners - Custom logic for partition assignment
 * 4. Idempotent Producer - Exactly-once semantics
 * 5. Batching - Group messages for efficiency
 * 6. Compression - Reduce network overhead
 */
public class KafkaAdvancedProducer {
    
    /**
     * ✅ GOOD: Producer with Partition Key
     * 
     * Partition Key determines which partition message goes to
     * Same key → same partition (ordering guarantee)
     */
    static class ProducerWithPartitionKey {
        
        public void sendWithPartitionKey() {
            // ✅ GOOD: Use partition key for ordering
            // Messages with same key go to same partition
            String topic = "orders";
            String key = "user-123";  // Partition key
            String value = "Order data";
            
            // ProducerRecord(topic, key, value)
            // Hash of key determines partition
            // Same key → same partition → ordering guaranteed
        }
    }
    
    /**
     * ✅ GOOD: Custom Partitioner
     * 
     * Custom logic to determine partition
     */
    static class CustomPartitionerExample {
        
        /**
         * Custom partitioner implementation
         */
        static class UserIdPartitioner implements org.apache.kafka.clients.producer.Partitioner {
            
            @Override
            public int partition(String topic, Object key, byte[] keyBytes,
                               Object value, byte[] valueBytes, org.apache.kafka.common.Cluster cluster) {
                // ✅ GOOD: Custom partition logic
                List<org.apache.kafka.common.PartitionInfo> partitions = cluster.partitionsForTopic(topic);
                int numPartitions = partitions.size();
                
                if (keyBytes == null) {
                    // Round-robin if no key
                    return new Random().nextInt(numPartitions);
                }
                
                // ✅ Partition by user ID (first 2 digits)
                String userId = (String) key;
                int userPrefix = Integer.parseInt(userId.substring(0, 2));
                return userPrefix % numPartitions;
            }
            
            @Override
            public void close() {
                // Cleanup
            }
            
            @Override
            public void configure(Map<String, ?> configs) {
                // Configuration
            }
        }
    }
    
    /**
     * ✅ GOOD: Idempotent Producer
     * 
     * Exactly-once semantics - prevents duplicate messages
     */
    static class IdempotentProducerExample {
        
        public void configureIdempotentProducer() {
            Map<String, Object> config = new HashMap<>();
            
            // ✅ GOOD: Enable idempotence
            config.put("enable.idempotence", true);
            config.put("acks", "all");  // Required for idempotence
            config.put("retries", Integer.MAX_VALUE);
            config.put("max.in.flight.requests.per.connection", 5);
            
            // ✅ Benefits:
            // - Exactly-once delivery
            // - No duplicate messages
            // - Automatic retry on failure
        }
    }
    
    /**
     * ✅ GOOD: Producer with Batching
     * 
     * Group messages for efficiency
     */
    static class BatchingProducerExample {
        
        public void configureBatching() {
            Map<String, Object> config = new HashMap<>();
            
            // ✅ GOOD: Batching configuration
            config.put("batch.size", 16384);  // 16KB batch size
            config.put("linger.ms", 10);  // Wait 10ms to fill batch
            config.put("buffer.memory", 33554432);  // 32MB buffer
            
            // ✅ Benefits:
            // - Fewer network requests
            // - Better throughput
            // - Trade-off: Slight latency increase
        }
    }
    
    /**
     * ✅ GOOD: Producer with Compression
     * 
     * Reduce network overhead
     */
    static class CompressionProducerExample {
        
        public void configureCompression() {
            Map<String, Object> config = new HashMap<>();
            
            // ✅ GOOD: Enable compression
            config.put("compression.type", "snappy");  // or "gzip", "lz4", "zstd"
            
            // Compression types (best to worst performance):
            // 1. lz4 - Fastest, good compression
            // 2. snappy - Fast, moderate compression
            // 3. gzip - Slower, better compression
            // 4. zstd - Best compression, moderate speed
            
            // ✅ Benefits:
            // - Reduced network bandwidth
            // - Faster transmission
            // - Trade-off: CPU usage
        }
    }
    
    /**
     * ✅ GOOD: Producer with Callbacks
     * 
     * Handle success/failure asynchronously
     */
    static class ProducerWithCallbacks {
        
        public void sendWithCallback() {
            // ✅ GOOD: Async send with callback
            // ProducerRecord<String, String> record = new ProducerRecord<>(
            //     "topic", "key", "value"
            // );
            
            // producer.send(record, new Callback() {
            //     @Override
            //     public void onCompletion(RecordMetadata metadata, Exception exception) {
            //         if (exception == null) {
            //             // ✅ Success
            //             System.out.println("Sent to partition: " + metadata.partition() +
            //                 ", offset: " + metadata.offset());
            //         } else {
            //             // ✅ Handle error
            //             System.err.println("Send failed: " + exception.getMessage());
            //         }
            //     }
            // });
        }
    }
    
    /**
     * ✅ GOOD: Producer with Transactional Guarantees
     * 
     * Send multiple messages atomically
     */
    static class TransactionalProducerExample {
        
        public void configureTransactionalProducer() {
            Map<String, Object> config = new HashMap<>();
            
            // ✅ GOOD: Transactional producer configuration
            config.put("transactional.id", "unique-transactional-id");
            config.put("enable.idempotence", true);
            config.put("acks", "all");
            
            // Usage:
            // producer.initTransactions();
            // try {
            //     producer.beginTransaction();
            //     producer.send(record1);
            //     producer.send(record2);
            //     producer.commitTransaction();
            // } catch (Exception e) {
            //     producer.abortTransaction();
            // }
            
            // ✅ Benefits:
            // - Atomic writes
            // - Exactly-once semantics
            // - All-or-nothing delivery
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - No Partition Key
     */
    static class NoPartitionKeyAntiPattern {
        
        public void sendWithoutKey() {
            // ❌ BAD: No partition key
            // ProducerRecord<String, String> record = new ProducerRecord<>(
            //     "topic", null, "value"  // ❌ null key
            // );
            
            // ❌ PROBLEM:
            // - Round-robin partition assignment
            // - No ordering guarantee
            // - Can't ensure related messages go to same partition
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Synchronous Sends
     */
    static class SynchronousSendAntiPattern {
        
        public void synchronousSend() {
            // ❌ BAD: Blocking send
            // Future<RecordMetadata> future = producer.send(record);
            // RecordMetadata metadata = future.get();  // ❌ Blocks thread
            
            // ❌ PROBLEM:
            // - Blocks thread
            // - Poor performance
            // - Defeats purpose of async messaging
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - No Error Handling
     */
    static class NoErrorHandlingAntiPattern {
        
        public void sendWithoutErrorHandling() {
            // ❌ BAD: No callback, no error handling
            // producer.send(record);  // Fire and forget
            
            // ❌ PROBLEM:
            // - Don't know if send succeeded
            // - Silent failures
            // - No retry logic
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Kafka Advanced Producer ===\n");
        System.out.println("1. Partition Keys - Ordering guarantee");
        System.out.println("2. Custom Partitioners - Custom partition logic");
        System.out.println("3. Idempotent Producer - Exactly-once semantics");
        System.out.println("4. Batching - Group messages for efficiency");
        System.out.println("5. Compression - Reduce network overhead");
        System.out.println("6. Callbacks - Async success/failure handling");
        System.out.println("7. Transactions - Atomic writes");
    }
}

/**
 * KEY CONCEPTS:
 * 
 * PARTITION KEY:
 * - Determines which partition message goes to
 * - Same key → same partition → ordering
 * - Use for related messages that need ordering
 * 
 * CUSTOM PARTITIONER:
 * - Implement Partitioner interface
 * - Custom logic for partition assignment
 * - Use when default hash doesn't work
 * 
 * IDEMPOTENT PRODUCER:
 * - enable.idempotence = true
 * - Exactly-once semantics
 * - Prevents duplicates
 * - Requires acks=all
 * 
 * BATCHING:
 * - Group messages before sending
 * - batch.size: Size threshold
 * - linger.ms: Time threshold
 * - Trade-off: Latency vs throughput
 * 
 * COMPRESSION:
 * - Reduce network bandwidth
 * - Types: lz4, snappy, gzip, zstd
 * - Trade-off: CPU vs bandwidth
 * 
 * BEST PRACTICES:
 * 1. Always use partition keys for ordering
 * 2. Enable idempotence for exactly-once
 * 3. Use batching for high throughput
 * 4. Use compression for large messages
 * 5. Handle errors with callbacks
 * 6. Use transactions for atomicity
 */

