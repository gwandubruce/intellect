package com.intellect.messaging.rabbitmq;

import java.util.*;

/**
 * RABBITMQ ADVANCED PRODUCER
 * 
 * Memory Aid: "Mail Sorting Center" - Routes messages to correct mailboxes (queues)
 * 
 * Key Concepts:
 * 1. Exchanges - Route messages to queues
 * 2. Exchange Types - Direct, Topic, Fanout, Headers
 * 3. Routing Keys - Determine message routing
 * 4. Bindings - Connect exchanges to queues
 * 5. Publisher Confirms - Guarantee message delivery
 */
public class RabbitMQAdvancedProducer {
    
    /**
     * ✅ GOOD: Direct Exchange
     * 
     * Routes messages based on exact routing key match
     */
    static class DirectExchangeExample {
        
        public void directExchange() {
            // ✅ GOOD: Direct exchange
            // Exchange: "orders"
            // Queue: "order-processing"
            // Binding: routing key "order.created"
            // 
            // Message with routing key "order.created" → Queue "order-processing"
            // Message with routing key "order.cancelled" → No match (discarded)
            
            // ✅ Use case: Point-to-point messaging
            // - One routing key → one queue
            // - Exact match required
        }
    }
    
    /**
     * ✅ GOOD: Topic Exchange
     * 
     * Routes messages based on pattern matching
     */
    static class TopicExchangeExample {
        
        public void topicExchange() {
            // ✅ GOOD: Topic exchange with patterns
            // Exchange: "events"
            // Queue 1: "order.*" (matches order.created, order.updated, etc.)
            // Queue 2: "*.email" (matches order.email, user.email, etc.)
            // Queue 3: "order.#" (matches order.created, order.created.email, etc.)
            // 
            // Patterns:
            // - * (star): Matches one word
            // - # (hash): Matches zero or more words
            // 
            // Examples:
            // - "order.created" matches "order.*"
            // - "order.created.email" matches "order.#"
            // - "user.email" matches "*.email"
            
            // ✅ Use case: Event routing
            // - Flexible routing patterns
            // - Multiple queues can receive same message
        }
    }
    
    /**
     * ✅ GOOD: Fanout Exchange
     * 
     * Routes messages to all bound queues
     */
    static class FanoutExchangeExample {
        
        public void fanoutExchange() {
            // ✅ GOOD: Fanout exchange
            // Exchange: "notifications"
            // Queue 1: "email-queue"
            // Queue 2: "sms-queue"
            // Queue 3: "push-queue"
            // 
            // Message → All queues (broadcast)
            // Routing key is ignored
            
            // ✅ Use case: Broadcast messages
            // - Same message to all queues
            // - No routing key needed
            // - Pub/Sub pattern
        }
    }
    
    /**
     * ✅ GOOD: Headers Exchange
     * 
     * Routes messages based on headers
     */
    static class HeadersExchangeExample {
        
        public void headersExchange() {
            // ✅ GOOD: Headers exchange
            // Exchange: "routing"
            // Queue binding: headers match {"type": "order", "priority": "high"}
            // 
            // Message headers:
            // - {"type": "order", "priority": "high"} → Matches queue
            // - {"type": "order", "priority": "low"} → No match
            // 
            // Match types:
            // - all: All headers must match
            // - any: Any header must match
            
            // ✅ Use case: Complex routing logic
            // - Route based on message properties
            // - Not just routing key
        }
    }
    
    /**
     * ✅ GOOD: Publisher Confirms
     * 
     * Guarantee message delivery
     */
    static class PublisherConfirmsExample {
        
        public void publisherConfirms() {
            // ✅ GOOD: Enable publisher confirms
            // channel.confirmSelect();
            // 
            // // Send message
            // channel.basicPublish("exchange", "routing.key", null, message.getBytes());
            // 
            // // Wait for confirmation
            // if (channel.waitForConfirms(5000)) {
            //     System.out.println("Message confirmed");
            // } else {
            //     System.out.println("Message not confirmed");
            // }
            
            // ✅ Benefits:
            // - Know if message was accepted
            // - Handle failures
            // - Reliable delivery
        }
    }
    
    /**
     * ✅ GOOD: Message Properties
     * 
     * Set message properties for routing and handling
     */
    static class MessagePropertiesExample {
        
        public void messageProperties() {
            // ✅ GOOD: Set message properties
            // AMQP.BasicProperties props = new AMQP.BasicProperties.Builder()
            //     .contentType("application/json")
            //     .deliveryMode(2)  // Persistent (survives broker restart)
            //     .priority(5)  // Message priority
            //     .expiration("60000")  // TTL in milliseconds
            //     .messageId(UUID.randomUUID().toString())
            //     .timestamp(new Date())
            //     .headers(Map.of("source", "order-service"))
            //     .build();
            // 
            // channel.basicPublish("exchange", "routing.key", props, message.getBytes());
            
            // ✅ Properties:
            // - deliveryMode: 1 (non-persistent) or 2 (persistent)
            // - priority: 0-255
            // - expiration: TTL in milliseconds
            // - headers: Custom headers
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - No Exchange (Default Exchange)
     */
    static class NoExchangeAntiPattern {
        
        public void noExchange() {
            // ❌ BAD: Using default exchange
            // channel.basicPublish("", "queue-name", null, message.getBytes());
            // // Empty exchange = default exchange
            // // Routing key = queue name
            
            // ❌ PROBLEM:
            // - No flexibility
            // - Can't route to multiple queues
            // - Limited routing options
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - No Publisher Confirms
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
     * ❌ BAD: Anti-Pattern - Non-Persistent Messages
     */
    static class NonPersistentMessagesAntiPattern {
        
        public void nonPersistentMessages() {
            // ❌ BAD: Non-persistent messages
            // AMQP.BasicProperties props = new AMQP.BasicProperties.Builder()
            //     .deliveryMode(1)  // ❌ Non-persistent
            //     .build();
            // 
            // // ❌ PROBLEM:
            // // - Lost on broker restart
            // // - Not durable
            // // - Risk of message loss
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== RabbitMQ Advanced Producer ===\n");
        System.out.println("1. Direct Exchange - Exact routing key match");
        System.out.println("2. Topic Exchange - Pattern matching");
        System.out.println("3. Fanout Exchange - Broadcast to all queues");
        System.out.println("4. Headers Exchange - Header-based routing");
        System.out.println("5. Publisher Confirms - Delivery guarantee");
        System.out.println("6. Message Properties - TTL, priority, persistence");
    }
}

/**
 * KEY CONCEPTS:
 * 
 * EXCHANGE TYPES:
 * - Direct: Exact routing key match
 * - Topic: Pattern matching (*, #)
 * - Fanout: Broadcast to all queues
 * - Headers: Header-based routing
 * 
 * ROUTING KEY:
 * - Direct: Exact match
 * - Topic: Pattern match
 * - Fanout: Ignored
 * - Headers: Not used
 * 
 * PUBLISHER CONFIRMS:
 * - Guarantee message acceptance
 * - Handle failures
 * - Reliable delivery
 * 
 * MESSAGE PROPERTIES:
 * - deliveryMode: Persistence
 * - priority: Message priority
 * - expiration: TTL
 * - headers: Custom headers
 * 
 * BEST PRACTICES:
 * 1. Use appropriate exchange type
 * 2. Enable publisher confirms
 * 3. Use persistent messages
 * 4. Set appropriate TTL
 * 5. Use routing keys effectively
 */

