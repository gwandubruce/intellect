package com.intellect.messaging.rabbitmq;

import java.util.*;

/**
 * RABBITMQ ANTI-PATTERNS
 * 
 * Common mistakes and anti-patterns when using RabbitMQ
 * 
 * These patterns work in small scale but fail at production scale
 */
public class RabbitMQAntiPatterns {
    
    /**
     * ANTI-PATTERN 1: Auto Acknowledgment
     * 
     * Problem: Messages lost if processing fails
     */
    static class AutoAcknowledgmentAntiPattern {
        
        public void autoAcknowledgment() {
            // ❌ BAD: Auto acknowledgment
            // boolean autoAck = true;  // ❌ Auto ack
            // 
            // channel.basicConsume("queue", autoAck, (tag, delivery) -> {
            //     processMessage(delivery);
            //     // ❌ Already acknowledged
            //     // If processing fails, message is lost
            // });
        }
    }
    
    /**
     * ANTI-PATTERN 2: No Dead Letter Exchange
     * 
     * Problem: Failed messages lost
     */
    static class NoDLXAntiPattern {
        
        public void noDLX() {
            // ❌ BAD: No DLX configured
            // channel.queueDeclare("queue", true, false, false, null);
            // // No x-dead-letter-exchange
            
            // ❌ PROBLEM:
            // - Failed messages are lost
            // - No way to recover
            // - No visibility
        }
    }
    
    /**
     * ANTI-PATTERN 3: Creating Connections Per Message
     * 
     * Problem: High overhead, poor performance
     */
    static class ConnectionPerMessageAntiPattern {
        
        public void connectionPerMessage() {
            // ❌ BAD: New connection per message
            // for (String message : messages) {
            //     Connection conn = factory.newConnection();  // ❌ Overhead
            //     Channel channel = conn.createChannel();
            //     channel.basicPublish("exchange", "key", null, message.getBytes());
            //     channel.close();
            //     conn.close();
            // }
        }
    }
    
    /**
     * ANTI-PATTERN 4: No Publisher Confirms
     * 
     * Problem: Don't know if message was accepted
     */
    static class NoPublisherConfirmsAntiPattern {
        
        public void noPublisherConfirms() {
            // ❌ BAD: No confirmation
            // channel.basicPublish("exchange", "routing.key", null, message.getBytes());
            // // Don't know if message was accepted
            
            // ❌ PROBLEM:
            // - No delivery guarantee
            // - Silent failures
            // - Can't handle errors
        }
    }
    
    /**
     * ANTI-PATTERN 5: Non-Persistent Critical Messages
     * 
     * Problem: Messages lost on broker restart
     */
    static class NonPersistentCriticalMessagesAntiPattern {
        
        public void nonPersistentCriticalMessages() {
            // ❌ BAD: Non-persistent critical messages
            // AMQP.BasicProperties props = new AMQP.BasicProperties.Builder()
            //     .deliveryMode(1)  // ❌ Non-persistent
            //     .build();
            // 
            // // ❌ PROBLEM:
            // // - Lost on broker restart
            // // - Not durable
        }
    }
    
    /**
     * ANTI-PATTERN 6: No Prefetch Limit
     * 
     * Problem: Consumer overload, unfair distribution
     */
    static class NoPrefetchLimitAntiPattern {
        
        public void noPrefetchLimit() {
            // ❌ BAD: No prefetch limit
            // // Consumer receives all messages
            // // Can overwhelm consumer
            // // Unfair distribution
        }
    }
    
    /**
     * ANTI-PATTERN 7: Infinite Retries
     * 
     * Problem: Infinite loop, wastes resources
     */
    static class InfiniteRetriesAntiPattern {
        
        public void infiniteRetries() {
            // ❌ BAD: Always requeue
            // channel.basicConsume("queue", false, (tag, delivery) -> {
            //     try {
            //         processMessage(delivery);
            //         channel.basicAck(delivery.getEnvelope().getDeliveryTag(), false);
            //     } catch (Exception e) {
            //         // ❌ Always requeue
            //         channel.basicNack(delivery.getEnvelope().getDeliveryTag(), false, true);
            //         // Infinite loop
            //     }
            // });
        }
    }
    
    /**
     * ANTI-PATTERN 8: Single Node in Production
     * 
     * Problem: Single point of failure
     */
    static class SingleNodeAntiPattern {
        
        public void singleNode() {
            // ❌ BAD: Single RabbitMQ node
            // - Single point of failure
            // - No redundancy
            // - Downtime on failure
        }
    }
    
    /**
     * ANTI-PATTERN 9: No Queue Mirroring
     * 
     * Problem: Queue lost if node fails
     */
    static class NoQueueMirroringAntiPattern {
        
        public void noQueueMirroring() {
            // ❌ BAD: Queues not mirrored
            // channel.queueDeclare("queue", true, false, false, null);
            // // No x-ha-policy
            
            // ❌ PROBLEM:
            // - Queue lost on node failure
            // - No redundancy
        }
    }
    
    /**
     * ANTI-PATTERN 10: Wrong Exchange Type
     * 
     * Problem: Messages not routed correctly
     */
    static class WrongExchangeTypeAntiPattern {
        
        public void wrongExchangeType() {
            // ❌ BAD: Using wrong exchange type
            // // Need pub/sub but using direct exchange
            // // Need point-to-point but using fanout exchange
            
            // ❌ PROBLEM:
            // - Messages not routed correctly
            // - Wrong messaging pattern
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== RabbitMQ Anti-Patterns ===\n");
        System.out.println("1. Auto Acknowledgment - Message loss");
        System.out.println("2. No Dead Letter Exchange - Lost messages");
        System.out.println("3. Connection Per Message - Poor performance");
        System.out.println("4. No Publisher Confirms - No delivery guarantee");
        System.out.println("5. Non-Persistent Critical Messages - Data loss");
        System.out.println("6. No Prefetch Limit - Consumer overload");
        System.out.println("7. Infinite Retries - Resource waste");
        System.out.println("8. Single Node - Single point of failure");
        System.out.println("9. No Queue Mirroring - No redundancy");
        System.out.println("10. Wrong Exchange Type - Routing issues");
    }
}

/**
 * COMMON ANTI-PATTERNS SUMMARY:
 * 
 * CONSUMER:
 * - Auto acknowledgment
 * - No prefetch limit
 * - Infinite retries
 * - Acknowledge before processing
 * 
 * PRODUCER:
 * - No publisher confirms
 * - Connection per message
 * - Non-persistent critical messages
 * 
 * INFRASTRUCTURE:
 * - Single node
 * - No queue mirroring
 * - No DLX
 * 
 * CONFIGURATION:
 * - Wrong exchange type
 * - No error handling
 * - No monitoring
 * 
 * HOW TO AVOID:
 * 1. Use manual acknowledgment
 * 2. Configure DLX
 * 3. Pool connections
 * 4. Use publisher confirms
 * 5. Use persistent messages
 * 6. Set prefetch limits
 * 7. Limit retries
 * 8. Use cluster
 * 9. Mirror queues
 * 10. Choose correct exchange type
 */

