package com.intellect.messaging.rabbitmq;

import java.util.*;

/**
 * RABBITMQ DEAD LETTER EXCHANGE (DLX)
 * 
 * Memory Aid: "Failed Mail Box" - Messages that couldn't be delivered go to special mailbox
 * 
 * Key Concepts:
 * 1. Dead Letter Exchange - Exchange for failed messages
 * 2. Dead Letter Queue - Queue for failed messages
 * 3. Message TTL - Time to live for messages
 * 4. Queue TTL - Time to live for queues
 * 5. Max Length - Maximum queue length
 */
public class RabbitMQDeadLetterExchange {
    
    /**
     * ✅ GOOD: Dead Letter Exchange Setup
     * 
     * Configure DLX for failed messages
     */
    static class DeadLetterExchangeSetup {
        
        public void setupDLX() {
            // ✅ GOOD: Setup DLX
            // // 1. Create DLX
            // channel.exchangeDeclare("dlx", "direct", true);
            // 
            // // 2. Create DLQ
            // channel.queueDeclare("dlq", true, false, false, null);
            // channel.queueBind("dlq", "dlx", "failed");
            // 
            // // 3. Configure main queue with DLX
            // Map<String, Object> arguments = new HashMap<>();
            // arguments.put("x-dead-letter-exchange", "dlx");
            // arguments.put("x-dead-letter-routing-key", "failed");
            // 
            // channel.queueDeclare("order-queue", true, false, false, arguments);
            
            // ✅ Messages go to DLX when:
            // - Message is rejected and not requeued
            // - Message TTL expires
            // - Queue length limit exceeded
        }
    }
    
    /**
     * ✅ GOOD: Message TTL
     * 
     * Set time to live for messages
     */
    static class MessageTTLExample {
        
        public void messageTTL() {
            // ✅ GOOD: Set message TTL
            // AMQP.BasicProperties props = new AMQP.BasicProperties.Builder()
            //     .expiration("60000")  // 60 seconds TTL
            //     .build();
            // 
            // channel.basicPublish("exchange", "routing.key", props, message.getBytes());
            // 
            // // Message expires after 60 seconds
            // // Expired messages go to DLX
            
            // ✅ Use cases:
            // - Time-sensitive messages
            // - Prevent stale messages
            // - Automatic cleanup
        }
    }
    
    /**
     * ✅ GOOD: Queue TTL
     * 
     * Set time to live for queue
     */
    static class QueueTTLExample {
        
        public void queueTTL() {
            // ✅ GOOD: Set queue TTL
            // Map<String, Object> arguments = new HashMap<>();
            // arguments.put("x-message-ttl", 60000);  // 60 seconds TTL for all messages
            // 
            // channel.queueDeclare("temp-queue", false, false, true, arguments);
            // 
            // // All messages in queue expire after 60 seconds
            // // Expired messages go to DLX
            
            // ✅ Use cases:
            // - Temporary queues
            // - Time-based processing
            // - Automatic cleanup
        }
    }
    
    /**
     * ✅ GOOD: Max Queue Length
     * 
     * Limit queue size
     */
    static class MaxQueueLengthExample {
        
        public void maxQueueLength() {
            // ✅ GOOD: Set max queue length
            // Map<String, Object> arguments = new HashMap<>();
            // arguments.put("x-max-length", 1000);  // Max 1000 messages
            // arguments.put("x-dead-letter-exchange", "dlx");
            // 
            // channel.queueDeclare("limited-queue", true, false, false, arguments);
            // 
            // // When queue reaches 1000 messages:
            // // - New messages go to DLX (reject-publish)
            // // - Or oldest messages go to DLX (reject-publish-dlx)
            
            // ✅ Use cases:
            // - Prevent queue overflow
            // - Control memory usage
            // - Handle backpressure
        }
    }
    
    /**
     * ✅ GOOD: DLX with Error Classification
     * 
     * Different DLX for different error types
     */
    static class DLXErrorClassificationExample {
        
        public void dlxErrorClassification() {
            // ✅ GOOD: Multiple DLX for different errors
            // // DLX for validation errors
            // channel.exchangeDeclare("dlx-validation", "direct", true);
            // channel.queueDeclare("dlq-validation", true, false, false, null);
            // channel.queueBind("dlq-validation", "dlx-validation", "validation-error");
            // 
            // // DLX for processing errors
            // channel.exchangeDeclare("dlx-processing", "direct", true);
            // channel.queueDeclare("dlq-processing", true, false, false, null);
            // channel.queueBind("dlq-processing", "dlx-processing", "processing-error");
            // 
            // // Configure queue with different DLX based on error
            // Map<String, Object> arguments = new HashMap<>();
            // arguments.put("x-dead-letter-exchange", "dlx-validation");
            // arguments.put("x-dead-letter-routing-key", "validation-error");
            
            // ✅ Benefits:
            // - Different handling per error type
            // - Easier monitoring
            // - Targeted recovery
        }
    }
    
    /**
     * ✅ GOOD: DLX Message Enrichment
     * 
     * Add context to DLX messages
     */
    static class DLXMessageEnrichmentExample {
        
        public void dlxMessageEnrichment() {
            // ✅ GOOD: Enrich DLX messages with headers
            // // When message goes to DLX, original headers are preserved
            // // Can add custom headers before sending to DLX
            // 
            // AMQP.BasicProperties props = new AMQP.BasicProperties.Builder()
            //     .headers(Map.of(
            //         "original-queue", "order-queue",
            //         "error-reason", "max-retries-exceeded",
            //         "retry-count", "3"
            //     ))
            //     .build();
            
            // ✅ Benefits:
            // - Error context preserved
            // - Easier debugging
            // - Recovery information
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - No DLX
     */
    static class NoDLXAntiPattern {
        
        public void noDLX() {
            // ❌ BAD: No DLX configured
            // channel.queueDeclare("order-queue", true, false, false, null);
            // // No x-dead-letter-exchange argument
            
            // ❌ PROBLEM:
            // - Failed messages are lost
            // - No way to recover
            // - No visibility into failures
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Infinite Retries
     */
    static class InfiniteRetriesAntiPattern {
        
        public void infiniteRetries() {
            // ❌ BAD: Requeue forever
            // channel.basicConsume("order-queue", false, (tag, delivery) -> {
            //     try {
            //         processMessage(delivery);
            //         channel.basicAck(delivery.getEnvelope().getDeliveryTag(), false);
            //     } catch (Exception e) {
            //         // ❌ Always requeue
            //         channel.basicNack(delivery.getEnvelope().getDeliveryTag(), false, true);
            //         // Message goes back to queue forever
            //     }
            // });
            
            // ❌ PROBLEM:
            // - Infinite loop
            // - Wastes resources
            // - No progress on permanent failures
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - No TTL
     */
    static class NoTTLAntiPattern {
        
        public void noTTL() {
            // ❌ BAD: No TTL on time-sensitive messages
            // AMQP.BasicProperties props = new AMQP.BasicProperties.Builder()
            //     .build();  // ❌ No expiration
            // 
            // // ❌ PROBLEM:
            // // - Stale messages accumulate
            // // - Process outdated data
            // // - Memory waste
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== RabbitMQ Dead Letter Exchange ===\n");
        System.out.println("1. DLX Setup - Configure dead letter exchange");
        System.out.println("2. Message TTL - Time to live for messages");
        System.out.println("3. Queue TTL - Time to live for queue");
        System.out.println("4. Max Queue Length - Limit queue size");
        System.out.println("5. Error Classification - Different DLX per error");
        System.out.println("6. Message Enrichment - Add error context");
    }
}

/**
 * KEY CONCEPTS:
 * 
 * DEAD LETTER EXCHANGE:
 * - Exchange for failed messages
 * - Configured on queue
 * - Messages go to DLX when:
 *   - Rejected and not requeued
 *   - TTL expires
 *   - Queue length exceeded
 * 
 * MESSAGE TTL:
 * - Time to live per message
 * - Set in message properties
 * - Expired messages go to DLX
 * 
 * QUEUE TTL:
 * - Time to live for all messages in queue
 * - Set in queue arguments
 * - Expired messages go to DLX
 * 
 * MAX QUEUE LENGTH:
 * - Limit queue size
 * - Prevent overflow
 * - Handle backpressure
 * 
 * BEST PRACTICES:
 * 1. Always configure DLX
 * 2. Set TTL for time-sensitive messages
 * 3. Limit retry attempts
 * 4. Enrich DLX messages
 * 5. Monitor DLQ
 */

