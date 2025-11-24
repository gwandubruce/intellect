package com.intellect.messaging.scenarios;

import java.util.*;

/**
 * MICROSERVICES COMMUNICATION WITH MESSAGE BROKERS
 * 
 * Memory Aid: "Service Network" - Services communicate via message broker
 * 
 * Patterns:
 * 1. Request-Reply - Request and wait for response
 * 2. Pub/Sub - Publish events, multiple subscribers
 * 3. Message Queue - Task distribution
 * 4. Event-Driven - Services react to events
 */
public class MicroservicesCommunication {
    
    /**
     * ✅ GOOD: Request-Reply Pattern
     * 
     * Request and wait for response
     */
    static class RequestReplyPattern {
        
        public class OrderService {
            private final MessageBroker broker = new MessageBroker();
            
            public OrderResponse createOrder(OrderRequest request) {
                // ✅ GOOD: Send request
                String correlationId = UUID.randomUUID().toString();
                broker.send("order-request-queue", correlationId, request);
                
                // ✅ GOOD: Wait for response
                return broker.receive("order-response-queue", correlationId, 5000);
            }
        }
        
        public class OrderProcessor {
            private final MessageBroker broker = new MessageBroker();
            
            @MessageListener(queue = "order-request-queue")
            public void processOrder(OrderRequest request, String correlationId) {
                // ✅ GOOD: Process and reply
                OrderResponse response = process(request);
                broker.send("order-response-queue", correlationId, response);
            }
        }
    }
    
    /**
     * ✅ GOOD: Pub/Sub Pattern
     * 
     * Publish events, multiple subscribers
     */
    static class PubSubPattern {
        
        public class OrderService {
            private final EventPublisher eventPublisher = new EventPublisher();
            
            public void createOrder(Order order) {
                // ✅ GOOD: Publish event
                eventPublisher.publish("order.created", new OrderCreatedEvent(order));
                
                // Multiple services react:
                // - InventoryService: Reserve items
                // - PaymentService: Process payment
                // - NotificationService: Send email
            }
        }
        
        public class InventoryService {
            @EventListener(topic = "order.created")
            public void handleOrderCreated(OrderCreatedEvent event) {
                // ✅ React to event
                reserveItemsInternal(event.getOrder().getItems());
            }
            
            private void reserveItemsInternal(List<Item> items) {
                // Reserve items
            }
        }
        
        public class PaymentService {
            @EventListener(topic = "order.created")
            public void handleOrderCreated(OrderCreatedEvent event) {
                // ✅ React to event
                processPaymentInternal(event.getOrder().getId(), event.getOrder().getTotal());
            }
            
            private void processPaymentInternal(Long orderId, double total) {
                // Process payment
            }
        }
    }
    
    /**
     * ✅ GOOD: Message Queue Pattern
     * 
     * Task distribution
     */
    static class MessageQueuePattern {
        
        public class TaskService {
            private final MessageBroker broker = new MessageBroker();
            
            public void submitTask(Task task) {
                // ✅ GOOD: Submit task to queue
                broker.send("task-queue", task);
                
                // Multiple workers process tasks
            }
        }
        
        public class TaskWorker {
            @MessageListener(queue = "task-queue")
            public void processTask(Task task) {
                // ✅ GOOD: Process task
                executeTask(task);
            }
        }
    }
    
    /**
     * ✅ GOOD: Event-Driven Architecture
     * 
     * Services communicate via events
     */
    static class EventDrivenArchitecture {
        
        // ✅ GOOD: Loose coupling via events
        public class OrderService {
            private final EventPublisher eventPublisher = new EventPublisher();
            
            public void createOrder(Order order) {
                // Publish event
                eventPublisher.publish(new OrderCreatedEvent(order));
                // Doesn't know who consumes
            }
        }
        
        public class InventoryService {
            @EventListener
            public void handleOrderCreated(OrderCreatedEvent event) {
                // React to event
            }
        }
        
        // ✅ Benefits:
        // - Loose coupling
        // - Scalability
        // - Fault tolerance
        // - Easy to add new consumers
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Direct Service Calls
     */
    static class DirectServiceCallsAntiPattern {
        
        public class OrderService {
            private final InventoryService inventoryService = new InventoryService();  // ❌ Direct dependency
            private final PaymentService paymentService = new PaymentService();  // ❌ Direct dependency
            
            public void createOrder(Order order) {
                // ❌ BAD: Direct synchronous calls
                inventoryService.reserveItems(order.getItems());
                paymentService.processPayment(order.getId(), order.getTotal());
                
                // ❌ PROBLEM:
                // - Tight coupling
                // - Synchronous blocking
                // - Cascading failures
            }
        }
    }
    
    // Helper classes
    static class OrderRequest {}
    static class OrderResponse {}
    static class Order {
        Order(Long id, double total, List<Item> items) {}
        Long getId() { return null; }
        double getTotal() { return 0; }
        List<Item> getItems() { return null; }
    }
    static class OrderCreatedEvent {
        OrderCreatedEvent(Order o) {}
        Order getOrder() { return null; }
    }
    static class Task {}
    static class Item {}
    static class MessageBroker {
        void send(String queue, Object message) {}
        void send(String queue, String correlationId, Object message) {}
        <T> T receive(String queue, String correlationId, long timeout) { return null; }
    }
    static class EventPublisher {
        void publish(String topic, Object event) {}
        void publish(Object event) {}
    }
    @interface MessageListener {
        String queue() default "";
    }
    @interface EventListener {
        String topic() default "";
    }
    static class InventoryService {
        void reserveItems(List<Item> items) {}
    }
    static class PaymentService {
        void processPayment(Long id, double total) {}
    }
    static void executeTask(Task t) {}
    static void process(Object o) {}
    
    public static void main(String[] args) {
        System.out.println("=== Microservices Communication ===\n");
        System.out.println("1. Request-Reply - Request and wait");
        System.out.println("2. Pub/Sub - Publish events");
        System.out.println("3. Message Queue - Task distribution");
        System.out.println("4. Event-Driven - Loose coupling");
    }
}

/**
 * KEY PATTERNS:
 * 
 * REQUEST-REPLY:
 * - Request and wait for response
 * - Use correlation ID
 * - Synchronous-like behavior
 * 
 * PUB/SUB:
 * - Publish events
 * - Multiple subscribers
 * - Loose coupling
 * 
 * MESSAGE QUEUE:
 * - Task distribution
 * - Load balancing
 * - One consumer per message
 * 
 * EVENT-DRIVEN:
 * - Services react to events
 * - Asynchronous
 * - Decoupled
 * 
 * BEST PRACTICES:
 * 1. Use messaging for inter-service communication
 * 2. Prefer events over direct calls
 * 3. Use appropriate pattern
 * 4. Handle failures
 * 5. Monitor communication
 */

