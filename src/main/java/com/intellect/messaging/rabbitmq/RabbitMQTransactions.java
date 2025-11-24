package com.intellect.messaging.rabbitmq;

import java.util.*;

/**
 * RABBITMQ TRANSACTIONS
 * 
 * Memory Aid: "Bank Transaction" - All operations succeed or all fail
 * 
 * Key Concepts:
 * 1. Transactions - Atomic operations
 * 2. Publisher Confirms - Lightweight alternative
 * 3. Transactional Channels - Channels with transactions
 * 4. Commit/Rollback - Control transaction outcome
 */
public class RabbitMQTransactions {
    
    /**
     * ✅ GOOD: Transactional Publishing
     * 
     * Send multiple messages atomically
     */
    static class TransactionalPublishingExample {
        
        public void transactionalPublishing() {
            // ✅ GOOD: Use transactions
            // channel.txSelect();  // Start transaction
            // 
            // try {
            //     channel.basicPublish("exchange1", "routing.key1", null, message1.getBytes());
            //     channel.basicPublish("exchange2", "routing.key2", null, message2.getBytes());
            //     channel.basicPublish("exchange3", "routing.key3", null, message3.getBytes());
            //     
            //     channel.txCommit();  // ✅ Commit all messages
            // } catch (Exception e) {
            //     channel.txRollback();  // ✅ Rollback all messages
            // }
            
            // ✅ Benefits:
            // - Atomic: All or nothing
            // - Consistent state
            // - Reliable delivery
        }
    }
    
    /**
     * ✅ GOOD: Publisher Confirms (Recommended)
     * 
     * Lightweight alternative to transactions
     */
    static class PublisherConfirmsExample {
        
        public void publisherConfirms() {
            // ✅ GOOD: Use publisher confirms (better than transactions)
            // channel.confirmSelect();  // Enable confirms
            // 
            // // Send messages
            // channel.basicPublish("exchange", "routing.key", null, message1.getBytes());
            // channel.basicPublish("exchange", "routing.key", null, message2.getBytes());
            // 
            // // Wait for confirms
            // if (channel.waitForConfirms(5000)) {
            //     System.out.println("All messages confirmed");
            // } else {
            //     System.out.println("Some messages not confirmed");
            // }
            
            // ✅ Benefits over transactions:
            // - Better performance
            // - Asynchronous
            // - Less overhead
            // - Still reliable
        }
    }
    
    /**
     * ✅ GOOD: Asynchronous Publisher Confirms
     * 
     * Non-blocking confirms
     */
    static class AsyncPublisherConfirmsExample {
        
        public void asyncPublisherConfirms() {
            // ✅ GOOD: Async confirms with callbacks
            // channel.confirmSelect();
            // 
            // // Add confirm listener
            // channel.addConfirmListener(new ConfirmListener() {
            //     @Override
            //     public void handleAck(long deliveryTag, boolean multiple) {
            //         // ✅ Message confirmed
            //         System.out.println("Message " + deliveryTag + " confirmed");
            //     }
            //     
            //     @Override
            //     public void handleNack(long deliveryTag, boolean multiple) {
            //         // ✅ Message not confirmed
            //         System.err.println("Message " + deliveryTag + " not confirmed");
            //     }
            // });
            // 
            // // Send messages (non-blocking)
            // channel.basicPublish("exchange", "routing.key", null, message.getBytes());
            
            // ✅ Benefits:
            // - Non-blocking
            // - Better performance
            // - Callback-based
        }
    }
    
    /**
     * ✅ GOOD: Transactional Consumption
     * 
     * Consume and publish in transaction
     */
    static class TransactionalConsumptionExample {
        
        public void transactionalConsumption() {
            // ✅ GOOD: Read-process-write in transaction
            // channel.txSelect();
            // 
            // try {
            //     // Read message
            //     GetResponse response = channel.basicGet("input-queue", false);
            //     if (response != null) {
            //         String message = new String(response.getBody(), "UTF-8");
            //         
            //         // Process
            //         String processed = processMessage(message);
            //         
            //         // Write to output
            //         channel.basicPublish("output-exchange", "routing.key", null, processed.getBytes());
            //         
            //         // Acknowledge input
            //         channel.basicAck(response.getEnvelope().getDeliveryTag(), false);
            //         
            //         channel.txCommit();  // ✅ Atomic: output + ack
            //     }
            // } catch (Exception e) {
            //     channel.txRollback();  // ✅ Rollback all
            // }
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Transactions for Single Message
     */
    static class TransactionForSingleMessageAntiPattern {
        
        public void transactionForSingleMessage() {
            // ❌ BAD: Transaction for single message
            // channel.txSelect();
            // channel.basicPublish("exchange", "routing.key", null, message.getBytes());
            // channel.txCommit();
            
            // ❌ PROBLEM:
            // - Overhead of transaction
            // - Use publisher confirms instead
            // - Better performance
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Long-Running Transactions
     */
    static class LongRunningTransactionAntiPattern {
        
        public void longRunningTransaction() {
            // ❌ BAD: Transaction open for too long
            // channel.txSelect();
            // channel.basicPublish("exchange", "routing.key", null, message1.getBytes());
            // 
            // // ❌ Do slow operations
            // Thread.sleep(60000);  // 60 seconds
            // 
            // channel.basicPublish("exchange", "routing.key", null, message2.getBytes());
            // channel.txCommit();
            
            // ❌ PROBLEM:
            // - Blocks other operations
            // - High memory usage
            // - Poor performance
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - No Error Handling
     */
    static class NoErrorHandlingAntiPattern {
        
        public void noErrorHandling() {
            // ❌ BAD: No error handling
            // channel.txSelect();
            // channel.basicPublish("exchange", "routing.key", null, message.getBytes());
            // channel.txCommit();  // ❌ May fail, no handling
            
            // ❌ PROBLEM:
            // - Silent failures
            // - Inconsistent state
            // - No recovery
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== RabbitMQ Transactions ===\n");
        System.out.println("1. Transactional Publishing - Atomic message sending");
        System.out.println("2. Publisher Confirms - Lightweight alternative");
        System.out.println("3. Async Publisher Confirms - Non-blocking confirms");
        System.out.println("4. Transactional Consumption - Read-process-write");
    }
}

/**
 * KEY CONCEPTS:
 * 
 * TRANSACTIONS:
 * - Atomic operations
 * - All or nothing
 * - Higher overhead
 * - Use for multiple messages
 * 
 * PUBLISHER CONFIRMS:
 * - Lightweight alternative
 * - Better performance
 * - Asynchronous
 * - Recommended over transactions
 * 
 * WHEN TO USE TRANSACTIONS:
 * - Multiple messages must be atomic
 * - Read-process-write pattern
 * - Need strict consistency
 * 
 * WHEN TO USE CONFIRMS:
 * - Single or multiple messages
 * - Better performance needed
 * - Asynchronous processing
 * 
 * BEST PRACTICES:
 * 1. Prefer publisher confirms over transactions
 * 2. Keep transactions short
 * 3. Handle errors properly
 * 4. Use async confirms for better performance
 * 5. Don't use transactions for single messages
 */

