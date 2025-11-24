package com.intellect.messaging.scenarios;

import java.util.*;

/**
 * CQRS WITH MESSAGING
 * 
 * Memory Aid: "Separate Read/Write Doors" - Different paths for reading and writing
 * 
 * Pattern: Separate read and write models, use messaging to sync
 * 
 * Benefits:
 * - Optimize read and write independently
 * - Scale read and write separately
 * - Event-driven updates
 */
public class CQRSWithMessaging {
    
    /**
     * ✅ GOOD: CQRS with Event-Driven Updates
     */
    static class CQRSWithEvents {
        
        // Command Side (Write Model)
        public class OrderCommandService {
            private final OrderWriteRepository writeRepository = new OrderWriteRepository();
            private final EventPublisher eventPublisher = new EventPublisher();
            
            public void createOrder(CreateOrderCommand command) {
                // ✅ GOOD: Write to write model
                Order order = new Order(command.getUserId(), command.getItems());
                writeRepository.save(order);
                
                // ✅ GOOD: Publish event for read model update
                eventPublisher.publish(new OrderCreatedEvent(
                    order.getId(),
                    order.getUserId(),
                    order.getItems()
                ));
            }
        }
        
        // Query Side (Read Model) - Updated via Events
        public class OrderReadService {
            private final OrderReadRepository readRepository = new OrderReadRepository();
            
            @EventListener
            public void handleOrderCreated(OrderCreatedEvent event) {
                // ✅ GOOD: Update read model from event
                OrderView view = new OrderView(
                    event.getOrderId(),
                    event.getUserId(),
                    event.getItems(),
                    "CREATED"
                );
                readRepository.save(view);
            }
            
            public OrderView getOrder(Long id) {
                // ✅ GOOD: Read from optimized read model
                return readRepository.findById(id);
            }
        }
    }
    
    /**
     * ✅ GOOD: Separate Databases
     */
    static class SeparateDatabasesExample {
        
        // ✅ GOOD: Write database (normalized)
        public class WriteDatabase {
            // Normalized schema
            // Optimized for writes
            // ACID transactions
        }
        
        // ✅ GOOD: Read database (denormalized)
        public class ReadDatabase {
            // Denormalized schema
            // Optimized for reads
            // Materialized views
            // Updated via events
        }
    }
    
    /**
     * ✅ GOOD: Event-Driven Read Model Updates
     */
    static class EventDrivenReadModelUpdates {
        
        public class OrderReadModelUpdater {
            @EventListener
            public void handleOrderCreated(OrderCreatedEvent event) {
                // Update read model
            }
            
            @EventListener
            public void handleOrderUpdated(OrderUpdatedEvent event) {
                // Update read model
            }
            
            @EventListener
            public void handleOrderCancelled(OrderCancelledEvent event) {
                // Update read model
            }
            
            // ✅ Read model stays in sync via events
        }
    }
    
    // Helper classes
    static class CreateOrderCommand {
        Long getUserId() { return null; }
        List<Item> getItems() { return null; }
    }
    static class Order {
        Order(Long userId, List<Item> items) {}
        Long getId() { return null; }
        Long getUserId() { return null; }
        List<Item> getItems() { return null; }
    }
    static class OrderView {
        OrderView(Long id, Long userId, List<Item> items, String status) {}
    }
    static class OrderCreatedEvent {
        OrderCreatedEvent(Long id, Long userId, List<Item> items) {}
        Long getOrderId() { return null; }
        Long getUserId() { return null; }
        List<Item> getItems() { return null; }
    }
    static class OrderUpdatedEvent {}
    static class OrderCancelledEvent {}
    static class Item {}
    static class OrderWriteRepository {
        void save(Order o) {}
    }
    static class OrderReadRepository {
        void save(OrderView v) {}
        OrderView findById(Long id) { return null; }
    }
    static class EventPublisher {
        void publish(Object event) {}
    }
    @interface EventListener {}
    
    public static void main(String[] args) {
        System.out.println("=== CQRS with Messaging ===\n");
        System.out.println("1. Separate read and write models");
        System.out.println("2. Events sync read model");
        System.out.println("3. Optimize independently");
        System.out.println("4. Scale separately");
    }
}

/**
 * KEY CONCEPTS:
 * 
 * COMMAND SIDE:
 * - Write model
 * - Normalized
 * - Optimized for writes
 * - Publishes events
 * 
 * QUERY SIDE:
 * - Read model
 * - Denormalized
 * - Optimized for reads
 * - Updated via events
 * 
 * EVENT SYNC:
 * - Events update read model
 * - Eventually consistent
 * - Async updates
 * 
 * BENEFITS:
 * - Independent optimization
 * - Independent scaling
 * - Better performance
 * - Flexible read models
 */

