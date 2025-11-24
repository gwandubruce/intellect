package com.intellect.systemdesign.patterns;

import java.util.*;

/**
 * EVENT-DRIVEN ARCHITECTURE PATTERN
 * 
 * Memory Aid: "Newspaper Subscription" - Publisher publishes, subscribers receive
 * 
 * Pattern: Services communicate through events (asynchronous messaging)
 * 
 * Key Components:
 * 1. Event Producer - Publishes events
 * 2. Event Broker - Routes events (Message Queue)
 * 3. Event Consumer - Subscribes to and processes events
 * 
 * Benefits:
 * - Loose coupling
 * - Asynchronous processing
 * - Scalability
 * - Fault tolerance
 */
public class EventDrivenPattern {
    
    /**
     * ✅ GOOD: Event-Driven Architecture
     */
    static class GoodEventDrivenArchitecture {
        
        // Event Producer
        public class OrderService {
            private final EventPublisher eventPublisher;
            
            public void createOrder(Order order) {
                // Business logic
                orderRepository.save(order);
                
                // ✅ GOOD: Publish event (fire and forget)
                eventPublisher.publish(new OrderCreatedEvent(
                    order.getId(),
                    order.getUserId(),
                    order.getTotal()
                ));
                
                // ✅ Service doesn't wait for consumers
                // ✅ Loose coupling
            }
        }
        
        // Event Consumer 1: Inventory Service
        public class InventoryService {
            @EventListener
            public void handleOrderCreated(OrderCreatedEvent event) {
                // ✅ Asynchronously process event
                reserveItems(event.getOrderId(), event.getItems());
            }
        }
        
        // Event Consumer 2: Payment Service
        public class PaymentService {
            @EventListener
            public void handleOrderCreated(OrderCreatedEvent event) {
                // ✅ Asynchronously process event
                processPayment(event.getOrderId(), event.getTotal());
            }
        }
        
        // Event Consumer 3: Notification Service
        public class NotificationService {
            @EventListener
            public void handleOrderCreated(OrderCreatedEvent event) {
                // ✅ Asynchronously send notification
                sendOrderConfirmation(event.getUserId(), event.getOrderId());
            }
        }
        
        // ✅ BENEFITS:
        // - OrderService doesn't know about consumers
        // - Consumers can be added/removed without changing OrderService
        // - Asynchronous processing
        // - Fault isolation
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Synchronous Event Processing
     */
    static class SynchronousEventAntiPattern {
        
        public class OrderService {
            private final InventoryService inventoryService;
            private final PaymentService paymentService;
            private final NotificationService notificationService;
            
            public void createOrder(Order order) {
                orderRepository.save(order);
                
                // ❌ BAD: Synchronous calls (not event-driven)
                inventoryService.reserveItems(order);  // Waits for response
                paymentService.processPayment(order);  // Waits for response
                notificationService.sendConfirmation(order);  // Waits for response
                
                // ❌ PROBLEM:
                // - Tight coupling
                // - Blocking calls
                // - If one service is slow, all are slow
                // - Not fault tolerant
            }
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Lost Events
     */
    static class LostEventsAntiPattern {
        
        public class OrderService {
            private final EventPublisher eventPublisher;
            
            public void createOrder(Order order) {
                orderRepository.save(order);
                
                // ❌ BAD: No guarantee event is delivered
                try {
                    eventPublisher.publish(new OrderCreatedEvent(order.getId()));
                } catch (Exception e) {
                    // ❌ BAD: Event lost if publish fails
                    // Order created but no one knows about it
                }
            }
        }
        
        // ✅ GOOD: Use transactional outbox pattern
        // Save event to database in same transaction
        // Separate process publishes events
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Event Ordering Issues
     */
    static class EventOrderingAntiPattern {
        
        public class OrderService {
            public void updateOrder(Order order) {
                // ❌ BAD: Publishing events that might arrive out of order
                eventPublisher.publish(new OrderUpdatedEvent(order.getId(), "status", "processing"));
                eventPublisher.publish(new OrderUpdatedEvent(order.getId(), "status", "shipped"));
                eventPublisher.publish(new OrderUpdatedEvent(order.getId(), "status", "delivered"));
                
                // ❌ PROBLEM: Events might arrive in wrong order
                // Consumer might see: delivered -> processing -> shipped
            }
        }
        
        // ✅ GOOD: Use event versioning or sequence numbers
        // Include timestamp or sequence number in event
    }
    
    // Helper classes
    static class Order {
        Long getId() { return null; }
        Long getUserId() { return null; }
        double getTotal() { return null; }
        List<Item> getItems() { return null; }
    }
    static class Item {}
    static class OrderRepository {
        void save(Order o) {}
    }
    static class EventPublisher {
        void publish(Object event) {}
    }
    static class OrderCreatedEvent {
        OrderCreatedEvent(Long id, Long userId, double total) {}
        Long getOrderId() { return null; }
        Long getUserId() { return null; }
        double getTotal() { return null; }
        List<Item> getItems() { return null; }
    }
    static class OrderUpdatedEvent {
        OrderUpdatedEvent(Long id, String field, String value) {}
    }
    @interface EventListener {}
    static class InventoryService {
        void reserveItems(Long orderId, List<Item> items) {}
    }
    static class PaymentService {
        void processPayment(Long orderId, double total) {}
    }
    static class NotificationService {
        void sendConfirmation(Long userId, Long orderId) {}
    }
}

/**
 * KEY POINTS TO REMEMBER:
 * 
 * 1. Events are immutable (can't change after publishing)
 * 2. Event producers don't know about consumers
 * 3. Events are asynchronous (fire and forget)
 * 4. Use message broker for reliable delivery
 * 5. Handle event ordering if needed
 * 
 * WHEN TO USE:
 * - Need loose coupling
 * - Asynchronous processing required
 * - Multiple consumers for same event
 * - High scalability needs
 * - Event sourcing systems
 * 
 * WHEN NOT TO USE:
 * - Need immediate response
 * - Simple request-response flows
 * - Can't handle eventual consistency
 * - Event ordering is critical
 * 
 * COMMON MISTAKES:
 * 1. Making events synchronous
 * 2. Losing events (no persistence)
 * 3. Ignoring event ordering
 * 4. Events too large
 * 5. No event versioning
 */

