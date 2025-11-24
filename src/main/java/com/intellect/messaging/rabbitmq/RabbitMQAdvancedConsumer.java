package com.intellect.messaging.rabbitmq;

import java.util.*;

/**
 * RABBITMQ ADVANCED CONSUMER
 * 
 * Memory Aid: "Mail Reader" - Reads messages from mailbox (queue) and acknowledges
 * 
 * Key Concepts:
 * 1. Queues - Store messages
 * 2. Bindings - Connect queues to exchanges
 * 3. Acknowledgments - Confirm message processing
 * 4. Prefetch - Control how many unacked messages
 * 5. Consumer Tags - Identify consumers
 * 6. QoS - Quality of Service settings
 */
public class RabbitMQAdvancedConsumer {
    
    /**
     * ✅ GOOD: Queue Declaration
     * 
     * Declare queues with properties
     */
    static class QueueDeclarationExample {
        
        public void declareQueue() {
            // ✅ GOOD: Declare durable queue
            // boolean durable = true;  // Survives broker restart
            // boolean exclusive = false;  // Only this connection
            // boolean autoDelete = false;  // Delete when unused
            // Map<String, Object> arguments = new HashMap<>();
            // 
            // channel.queueDeclare("order-queue", durable, exclusive, autoDelete, arguments);
            
            // ✅ Queue properties:
            // - durable: Survives broker restart
            // - exclusive: Only this connection can use
            // - autoDelete: Delete when no consumers
        }
    }
    
    /**
     * ✅ GOOD: Queue Binding
     * 
     * Bind queue to exchange
     */
    static class QueueBindingExample {
        
        public void bindQueue() {
            // ✅ GOOD: Bind queue to exchange
            // channel.queueBind("order-queue", "order-exchange", "order.created");
            // 
            // // Queue "order-queue" receives messages from "order-exchange"
            // // with routing key "order.created"
            
            // ✅ Multiple bindings:
            // channel.queueBind("order-queue", "order-exchange", "order.created");
            // channel.queueBind("order-queue", "order-exchange", "order.updated");
            // // Queue receives messages with either routing key
        }
    }
    
    /**
     * ✅ GOOD: Manual Acknowledgment
     * 
     * Acknowledge after processing
     */
    static class ManualAcknowledgmentExample {
        
        public void manualAcknowledgment() {
            // ✅ GOOD: Manual acknowledgment
            // boolean autoAck = false;  // Manual ack
            // 
            // channel.basicConsume("order-queue", autoAck, (consumerTag, delivery) -> {
            //     try {
            //         String message = new String(delivery.getBody(), "UTF-8");
            //         processMessage(message);
            //         
            //         // ✅ Acknowledge after successful processing
            //         channel.basicAck(delivery.getEnvelope().getDeliveryTag(), false);
            //     } catch (Exception e) {
            //         // ✅ Reject and requeue on error
            //         channel.basicNack(delivery.getEnvelope().getDeliveryTag(), false, true);
            //     }
            // });
            
            // ✅ Benefits:
            // - Acknowledge only after processing
            // - Handle errors properly
            // - At-least-once delivery
        }
    }
    
    /**
     * ✅ GOOD: Prefetch (QoS)
     * 
     * Control how many unacked messages
     */
    static class PrefetchExample {
        
        public void prefetch() {
            // ✅ GOOD: Set prefetch count
            // int prefetchCount = 10;  // Max 10 unacked messages
            // channel.basicQos(prefetchCount);
            // 
            // // Consumer receives max 10 messages at a time
            // // Must acknowledge before receiving more
            
            // ✅ Benefits:
            // - Fair distribution among consumers
            // - Prevent consumer overload
            // - Better load balancing
        }
    }
    
    /**
     * ✅ GOOD: Message Rejection
     * 
     * Reject messages with different strategies
     */
    static class MessageRejectionExample {
        
        public void messageRejection() {
            // ✅ GOOD: Reject strategies
            // 
            // // Strategy 1: Reject and requeue
            // channel.basicNack(deliveryTag, false, true);
            // // Message goes back to queue
            // 
            // // Strategy 2: Reject and discard
            // channel.basicNack(deliveryTag, false, false);
            // // Message is discarded
            // 
            // // Strategy 3: Reject single message
            // channel.basicReject(deliveryTag, true);  // requeue
            // channel.basicReject(deliveryTag, false);  // discard
            
            // ✅ Use cases:
            // - Transient error: Requeue
            // - Permanent error: Discard or send to DLQ
        }
    }
    
    /**
     * ✅ GOOD: Consumer Tags
     * 
     * Identify and manage consumers
     */
    static class ConsumerTagsExample {
        
        public void consumerTags() {
            // ✅ GOOD: Use consumer tags
            // String consumerTag = channel.basicConsume("order-queue", false, (tag, delivery) -> {
            //     // Process message
            // });
            // 
            // // Later, cancel consumer
            // channel.basicCancel(consumerTag);
            
            // ✅ Benefits:
            // - Identify consumers
            // - Cancel specific consumers
            // - Manage consumer lifecycle
        }
    }
    
    /**
     * ✅ GOOD: Multiple Consumers
     * 
     * Multiple consumers for load balancing
     */
    static class MultipleConsumersExample {
        
        public void multipleConsumers() {
            // ✅ GOOD: Multiple consumers on same queue
            // channel.basicQos(10);  // Fair distribution
            // 
            // // Consumer 1
            // channel.basicConsume("order-queue", false, (tag, delivery) -> {
            //     processMessage(delivery);
            //     channel.basicAck(delivery.getEnvelope().getDeliveryTag(), false);
            // });
            // 
            // // Consumer 2
            // channel.basicConsume("order-queue", false, (tag, delivery) -> {
            //     processMessage(delivery);
            //     channel.basicAck(delivery.getEnvelope().getDeliveryTag(), false);
            // });
            
            // ✅ Benefits:
            // - Load balancing
            // - Parallel processing
            // - Higher throughput
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Auto Acknowledgment
     */
    static class AutoAcknowledgmentAntiPattern {
        
        public void autoAcknowledgment() {
            // ❌ BAD: Auto acknowledgment
            // boolean autoAck = true;  // ❌ Auto ack
            // 
            // channel.basicConsume("order-queue", autoAck, (tag, delivery) -> {
            //     processMessage(delivery);
            //     // ❌ Already acknowledged
            //     // If processing fails, message is lost
            // });
            
            // ❌ PROBLEM:
            // - Message lost if processing fails
            // - No error recovery
            // - Not reliable
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - No Prefetch Limit
     */
    static class NoPrefetchLimitAntiPattern {
        
        public void noPrefetchLimit() {
            // ❌ BAD: No prefetch limit
            // // Consumer receives all messages
            // // Can overwhelm consumer
            // // Unfair distribution
            
            // ❌ PROBLEM:
            // - Consumer overload
            // - Unfair distribution
            // - Memory issues
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Acknowledge Before Processing
     */
    static class AcknowledgeBeforeProcessingAntiPattern {
        
        public void acknowledgeBeforeProcessing() {
            // ❌ BAD: Acknowledge before processing
            // channel.basicConsume("order-queue", false, (tag, delivery) -> {
            //     channel.basicAck(delivery.getEnvelope().getDeliveryTag(), false);  // ❌ Ack first
            //     processMessage(delivery);  // If fails, message is lost
            // });
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== RabbitMQ Advanced Consumer ===\n");
        System.out.println("1. Queue Declaration - Durable, exclusive, auto-delete");
        System.out.println("2. Queue Binding - Bind to exchanges");
        System.out.println("3. Manual Acknowledgment - Ack after processing");
        System.out.println("4. Prefetch (QoS) - Control unacked messages");
        System.out.println("5. Message Rejection - Reject with strategies");
        System.out.println("6. Consumer Tags - Identify consumers");
        System.out.println("7. Multiple Consumers - Load balancing");
    }
}

/**
 * KEY CONCEPTS:
 * 
 * QUEUE PROPERTIES:
 * - durable: Survives broker restart
 * - exclusive: Only this connection
 * - autoDelete: Delete when unused
 * 
 * ACKNOWLEDGMENT:
 * - Manual: Ack after processing
 * - Auto: Ack on delivery
 * - Nack: Reject message
 * 
 * PREFETCH:
 * - Control unacked messages
 * - Fair distribution
 * - Prevent overload
 * 
 * BEST PRACTICES:
 * 1. Use durable queues
 * 2. Use manual acknowledgment
 * 3. Set appropriate prefetch
 * 4. Handle errors properly
 * 5. Use multiple consumers for load balancing
 */

