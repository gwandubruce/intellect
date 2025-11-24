package com.intellect.messaging.kafka;

import java.util.*;

/**
 * KAFKA TRANSACTIONS
 * 
 * Memory Aid: "Bank Transaction" - All operations succeed or all fail (atomicity)
 * 
 * Key Concepts:
 * 1. Exactly-Once Semantics - Each message processed exactly once
 * 2. Transactional Producer - Send messages atomically
 * 3. Transactional Consumer - Read messages atomically
 * 4. Read-Committed Isolation - Only read committed messages
 * 5. Transaction Coordinator - Manages transactions
 */
public class KafkaTransactions {
    
    /**
     * ✅ GOOD: Transactional Producer
     * 
     * Send multiple messages atomically
     */
    static class TransactionalProducerExample {
        
        public void configureTransactionalProducer() {
            Map<String, Object> config = new HashMap<>();
            
            // ✅ GOOD: Transactional producer configuration
            config.put("transactional.id", "unique-producer-id");  // Must be unique
            config.put("enable.idempotence", true);  // Required
            config.put("acks", "all");  // Required
            config.put("retries", Integer.MAX_VALUE);
            config.put("max.in.flight.requests.per.connection", 5);
            
            // Usage:
            // KafkaProducer<String, String> producer = new KafkaProducer<>(config);
            // producer.initTransactions();
            // 
            // try {
            //     producer.beginTransaction();
            //     producer.send(new ProducerRecord<>("topic1", "key1", "value1"));
            //     producer.send(new ProducerRecord<>("topic2", "key2", "value2"));
            //     producer.commitTransaction();  // ✅ All messages sent atomically
            // } catch (Exception e) {
            //     producer.abortTransaction();  // ✅ Rollback all messages
            // }
        }
    }
    
    /**
     * ✅ GOOD: Transactional Consumer
     * 
     * Read and process messages atomically
     */
    static class TransactionalConsumerExample {
        
        public void configureTransactionalConsumer() {
            Map<String, Object> config = new HashMap<>();
            
            // ✅ GOOD: Transactional consumer configuration
            config.put("group.id", "transactional-consumer-group");
            config.put("isolation.level", "read_committed");  // Only read committed messages
            config.put("enable.auto.commit", false);  // Manual commit required
            
            // Usage:
            // KafkaConsumer<String, String> consumer = new KafkaConsumer<>(config);
            // consumer.subscribe(Collections.singletonList("topic"));
            // 
            // while (true) {
            //     ConsumerRecords<String, String> records = consumer.poll(Duration.ofMillis(100));
            //     for (ConsumerRecord<String, String> record : records) {
            //         processRecord(record);
            //     }
            //     consumer.commitSync();  // ✅ Commit offsets atomically
            // }
        }
    }
    
    /**
     * ✅ GOOD: Exactly-Once Processing
     * 
     * Producer and consumer in same transaction
     */
    static class ExactlyOnceProcessingExample {
        
        public void exactlyOnceProcessing() {
            // ✅ GOOD: Read-Process-Write pattern
            // 1. Read from input topic
            // 2. Process message
            // 3. Write to output topic
            // 4. Commit offsets
            // All in one transaction
            
            // KafkaProducer<String, String> producer = new KafkaProducer<>(producerConfig);
            // KafkaConsumer<String, String> consumer = new KafkaConsumer<>(consumerConfig);
            // 
            // producer.initTransactions();
            // consumer.subscribe(Collections.singletonList("input-topic"));
            // 
            // while (true) {
            //     ConsumerRecords<String, String> records = consumer.poll(Duration.ofMillis(100));
            //     
            //     producer.beginTransaction();
            //     try {
            //         for (ConsumerRecord<String, String> record : records) {
            //             String processed = process(record.value());
            //             producer.send(new ProducerRecord<>("output-topic", record.key(), processed));
            //         }
            //         
            //         // ✅ Send offsets to transaction
            //         Map<TopicPartition, OffsetAndMetadata> offsets = new HashMap<>();
            //         for (TopicPartition partition : records.partitions()) {
            //             List<ConsumerRecord<String, String>> partitionRecords = records.records(partition);
            //             long offset = partitionRecords.get(partitionRecords.size() - 1).offset();
            //             offsets.put(partition, new OffsetAndMetadata(offset + 1));
            //         }
            //         producer.sendOffsetsToTransaction(offsets, consumer.groupMetadata());
            //         
            //         producer.commitTransaction();  // ✅ Atomic: output + offsets
            //     } catch (Exception e) {
            //         producer.abortTransaction();
            //     }
            // }
        }
    }
    
    /**
     * ✅ GOOD: Transactional Idempotence
     * 
     * Prevent duplicate processing
     */
    static class TransactionalIdempotenceExample {
        
        public void transactionalIdempotence() {
            // ✅ GOOD: Transactional ID ensures exactly-once
            // - Same transactional.id = same producer instance
            // - Kafka tracks sequence numbers per partition
            // - Duplicate requests are ignored
            
            // Benefits:
            // - Exactly-once semantics
            // - No duplicate messages
            // - Automatic deduplication
        }
    }
    
    /**
     * ✅ GOOD: Read-Committed Isolation
     * 
     * Only read committed messages
     */
    static class ReadCommittedIsolationExample {
        
        public void readCommittedIsolation() {
            Map<String, Object> config = new HashMap<>();
            
            // ✅ GOOD: Read only committed messages
            config.put("isolation.level", "read_committed");
            
            // How it works:
            // - Producer sends messages in transaction
            // - Messages are marked as "uncommitted"
            // - Consumer with read_committed ignores uncommitted messages
            // - After commit, messages become visible
            // - After abort, messages are discarded
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Non-Unique Transactional ID
     */
    static class NonUniqueTransactionalIdAntiPattern {
        
        public void nonUniqueTransactionalId() {
            Map<String, Object> config = new HashMap<>();
            
            // ❌ BAD: Same transactional.id for multiple producers
            config.put("transactional.id", "producer-1");  // ❌ Multiple producers use same ID
            
            // ❌ PROBLEM:
            // - Transaction coordinator confusion
            // - Incorrect sequence numbers
            // - Transaction failures
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Not Using Read-Committed
     */
    static class NotUsingReadCommittedAntiPattern {
        
        public void notUsingReadCommitted() {
            Map<String, Object> config = new HashMap<>();
            
            // ❌ BAD: Reading uncommitted messages
            config.put("isolation.level", "read_uncommitted");  // ❌ Default
            
            // ❌ PROBLEM:
            // - May read messages that will be aborted
            // - Inconsistent state
            // - Not truly transactional
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Long-Running Transactions
     */
    static class LongRunningTransactionAntiPattern {
        
        public void longRunningTransaction() {
            // ❌ BAD: Transaction open for too long
            // producer.beginTransaction();
            // // ... do slow operations ...
            // Thread.sleep(60000);  // ❌ Transaction open for 60 seconds
            // producer.send(record);
            // producer.commitTransaction();
            
            // ❌ PROBLEM:
            // - Blocks other transactions
            // - High memory usage
            // - Transaction timeout
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Kafka Transactions ===\n");
        System.out.println("1. Transactional Producer - Atomic message sending");
        System.out.println("2. Transactional Consumer - Atomic message reading");
        System.out.println("3. Exactly-Once Processing - Read-Process-Write pattern");
        System.out.println("4. Transactional Idempotence - Prevent duplicates");
        System.out.println("5. Read-Committed Isolation - Only committed messages");
    }
}

/**
 * KEY CONCEPTS:
 * 
 * TRANSACTIONAL PRODUCER:
 * - transactional.id: Unique identifier
 * - enable.idempotence: Required
 * - acks=all: Required
 * - Atomic: All messages sent or none
 * 
 * TRANSACTIONAL CONSUMER:
 * - isolation.level=read_committed
 * - enable.auto.commit=false
 * - Only reads committed messages
 * 
 * EXACTLY-ONCE SEMANTICS:
 * - Read-Process-Write in one transaction
 * - sendOffsetsToTransaction: Include offsets
 * - Atomic: Output + offsets committed together
 * 
 * TRANSACTIONAL ID:
 * - Must be unique per producer instance
 * - Used for sequence number tracking
 * - Enables idempotence
 * 
 * BEST PRACTICES:
 * 1. Use unique transactional.id
 * 2. Use read_committed isolation
 * 3. Keep transactions short
 * 4. Handle transaction failures
 * 5. Monitor transaction coordinator
 */

