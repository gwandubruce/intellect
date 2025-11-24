package com.intellect.messaging.kafka;

import java.util.*;

/**
 * KAFKA DEAD LETTER QUEUE (DLQ)
 * 
 * Memory Aid: "Failed Mail Box" - Messages that couldn't be delivered go here
 * 
 * Key Concepts:
 * 1. Dead Letter Queue - Store failed messages
 * 2. Error Handling - Handle processing errors
 * 3. Retry Logic - Retry failed messages
 * 4. Message Enrichment - Add error context
 * 5. Monitoring - Track failed messages
 */
public class KafkaDeadLetterQueue {
    
    /**
     * ✅ GOOD: Dead Letter Queue Pattern
     * 
     * Send failed messages to DLQ
     */
    static class DeadLetterQueuePattern {
        
        public void deadLetterQueuePattern() {
            // ✅ GOOD: DLQ pattern
            // while (true) {
            //     ConsumerRecords<String, String> records = consumer.poll(Duration.ofMillis(100));
            //     for (ConsumerRecord<String, String> record : records) {
            //         try {
            //             processRecord(record);
            //         } catch (Exception e) {
            //             // ✅ Send to DLQ
            //             sendToDLQ(record, e);
            //         }
            //     }
            //     consumer.commitSync();
            // }
        }
        
        private void sendToDLQ(org.apache.kafka.clients.consumer.ConsumerRecord<String, String> record, Exception error) {
            // ✅ GOOD: Enrich message with error context
            // DLQMessage dlqMessage = new DLQMessage(
            //     record.topic(),
            //     record.partition(),
            //     record.offset(),
            //     record.key(),
            //     record.value(),
            //     error.getMessage(),
            //     error.getClass().getName(),
            //     System.currentTimeMillis()
            // );
            // 
            // producer.send(new ProducerRecord<>("dlq-topic", record.key(), dlqMessage));
        }
    }
    
    /**
     * ✅ GOOD: Retry with Exponential Backoff
     * 
     * Retry failed messages before sending to DLQ
     */
    static class RetryWithBackoffExample {
        
        public void retryWithBackoff() {
            // ✅ GOOD: Retry logic
            // int maxRetries = 3;
            // int retryCount = 0;
            // 
            // while (retryCount < maxRetries) {
            //     try {
            //         processRecord(record);
            //         return;  // Success
            //     } catch (RetryableException e) {
            //         retryCount++;
            //         if (retryCount < maxRetries) {
            //             // ✅ Exponential backoff
            //             long delay = (long) Math.pow(2, retryCount) * 1000;
            //             Thread.sleep(delay);
            //         }
            //     } catch (NonRetryableException e) {
            //         // ✅ Send to DLQ immediately
            //         sendToDLQ(record, e);
            //         return;
            //     }
            // }
            // 
            // // ✅ Max retries exceeded, send to DLQ
            // sendToDLQ(record, new MaxRetriesExceededException());
        }
    }
    
    /**
     * ✅ GOOD: DLQ with Error Classification
     * 
     * Different DLQ topics for different error types
     */
    static class ErrorClassificationExample {
        
        public void errorClassification() {
            // ✅ GOOD: Classify errors
            // try {
            //     processRecord(record);
            // } catch (ValidationException e) {
            //     sendToDLQ("dlq-validation", record, e);
            // } catch (TransientException e) {
            //     sendToDLQ("dlq-transient", record, e);
            // } catch (PermanentException e) {
            //     sendToDLQ("dlq-permanent", record, e);
            // }
            
            // ✅ Benefits:
            // - Different handling per error type
            // - Easier monitoring
            // - Targeted recovery
        }
    }
    
    /**
     * ✅ GOOD: DLQ Message Enrichment
     * 
     * Add context to failed messages
     */
    static class DLQMessageEnrichmentExample {
        
        public static class DLQMessage {
            private final String originalTopic;
            private final int partition;
            private final long offset;
            private final String key;
            private final String value;
            private final String errorMessage;
            private final String errorType;
            private final long timestamp;
            private final int retryCount;
            private final Map<String, String> metadata;
            
            public DLQMessage(String originalTopic, int partition, long offset,
                            String key, String value, String errorMessage,
                            String errorType, long timestamp, int retryCount) {
                this.originalTopic = originalTopic;
                this.partition = partition;
                this.offset = offset;
                this.key = key;
                this.value = value;
                this.errorMessage = errorMessage;
                this.errorType = errorType;
                this.timestamp = timestamp;
                this.retryCount = retryCount;
                this.metadata = new HashMap<>();
            }
            
            // ✅ Enriched with error context for debugging
        }
    }
    
    /**
     * ✅ GOOD: DLQ Monitoring
     * 
     * Monitor DLQ for patterns
     */
    static class DLQMonitoringExample {
        
        public void monitorDLQ() {
            // ✅ GOOD: Monitor DLQ
            // - Track DLQ message count
            // - Alert on high DLQ rate
            // - Analyze error patterns
            // - Track retry success rate
            
            // Metrics to track:
            // - DLQ message rate
            // - Error types distribution
            // - Retry success rate
            // - Time to DLQ
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - No DLQ
     */
    static class NoDLQAntiPattern {
        
        public void noDLQ() {
            // ❌ BAD: No DLQ, just skip failed messages
            // while (true) {
            //     ConsumerRecords<String, String> records = consumer.poll(Duration.ofMillis(100));
            //     for (ConsumerRecord<String, String> record : records) {
            //         try {
            //             processRecord(record);
            //         } catch (Exception e) {
            //             // ❌ Just log and continue
            //             logger.error("Failed to process", e);
            //             // ❌ Message is lost
            //         }
            //     }
            //     consumer.commitSync();
            // }
            
            // ❌ PROBLEM:
            // - Messages are lost
            // - No way to recover
            // - No visibility into failures
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Infinite Retries
     */
    static class InfiniteRetriesAntiPattern {
        
        public void infiniteRetries() {
            // ❌ BAD: Retry forever
            // while (true) {
            //     try {
            //         processRecord(record);
            //         break;
            //     } catch (Exception e) {
            //         Thread.sleep(1000);  // ❌ Retry forever
            //     }
            // }
            
            // ❌ PROBLEM:
            // - Blocks processing
            // - Wastes resources
            // - No progress on permanent failures
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - No Error Context
     */
    static class NoErrorContextAntiPattern {
        
        public void noErrorContext() {
            // ❌ BAD: Send to DLQ without context
            // try {
            //     processRecord(record);
            // } catch (Exception e) {
            //     // ❌ Just send original message
            //     producer.send(new ProducerRecord<>("dlq-topic", record.key(), record.value()));
            // }
            
            // ❌ PROBLEM:
            // - No error information
            // - Hard to debug
            // - No retry context
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Kafka Dead Letter Queue ===\n");
        System.out.println("1. DLQ Pattern - Store failed messages");
        System.out.println("2. Retry with Backoff - Retry before DLQ");
        System.out.println("3. Error Classification - Different DLQ topics");
        System.out.println("4. Message Enrichment - Add error context");
        System.out.println("5. DLQ Monitoring - Track failures");
    }
}

/**
 * KEY CONCEPTS:
 * 
 * DEAD LETTER QUEUE:
 * - Store failed messages
 * - Enable recovery
 * - Provide visibility
 * 
 * RETRY LOGIC:
 * - Retry transient failures
 * - Exponential backoff
 * - Max retry limit
 * 
 * ERROR CLASSIFICATION:
 * - Validation errors
 * - Transient errors
 * - Permanent errors
 * 
 * MESSAGE ENRICHMENT:
 * - Original message
 * - Error information
 * - Retry context
 * - Metadata
 * 
 * BEST PRACTICES:
 * 1. Always have a DLQ
 * 2. Retry transient failures
 * 3. Enrich DLQ messages
 * 4. Monitor DLQ
 * 5. Have recovery process
 */

