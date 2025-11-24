package com.intellect.messaging.scenarios;

import java.util.*;

/**
 * EVENT SOURCING WITH KAFKA
 * 
 * Memory Aid: "Event Journal" - Store all events, rebuild state from events
 * 
 * Pattern: Store events instead of current state, rebuild state by replaying events
 * 
 * Benefits:
 * - Complete audit trail
 * - Time travel (replay to any point)
 * - Event replay for new consumers
 * - Decoupled from state storage
 */
public class EventSourcingExample {
    
    /**
     * ✅ GOOD: Event Sourcing Implementation
     */
    static class EventSourcingImplementation {
        
        // Event Store (Kafka Topic)
        private final String eventStoreTopic = "order-events";
        
        /**
         * ✅ GOOD: Store events instead of state
         */
        public void createOrder(Order order) {
            // ✅ GOOD: Publish event instead of updating state
            OrderCreatedEvent event = new OrderCreatedEvent(
                order.getId(),
                order.getUserId(),
                order.getItems(),
                System.currentTimeMillis()
            );
            
            // Publish to Kafka
            // kafkaTemplate.send(eventStoreTopic, order.getId().toString(), event);
            
            // ✅ State is rebuilt from events
            // No direct state updates
        }
        
        /**
         * ✅ GOOD: Rebuild state from events
         */
        public Order rebuildOrderState(Long orderId) {
            // ✅ GOOD: Replay events to rebuild state
            // List<OrderEvent> events = getAllEventsForOrder(orderId);
            // 
            // Order order = new Order();
            // for (OrderEvent event : events) {
            //     order.apply(event);  // Apply each event
            // }
            // 
            // return order;
            return null;
        }
        
        /**
         * ✅ GOOD: Event replay for new consumers
         */
        public void replayEventsForNewConsumer() {
            // ✅ GOOD: New consumer can replay all events
            // KafkaConsumer consumer = new KafkaConsumer(config);
            // consumer.subscribe(Collections.singletonList("order-events"));
            // consumer.seekToBeginning(consumer.assignment());  // Start from beginning
            // 
            // // Process all events from beginning
            // // Rebuild complete state
        }
    }
    
    /**
     * ✅ GOOD: Event Types
     */
    static class OrderEvent {
        private final String eventType;
        private final Long orderId;
        private final long timestamp;
        
        public OrderEvent(String eventType, Long orderId, long timestamp) {
            this.eventType = eventType;
            this.orderId = orderId;
            this.timestamp = timestamp;
        }
        
        public String getEventType() { return eventType; }
        public Long getOrderId() { return orderId; }
        public long getTimestamp() { return timestamp; }
    }
    
    static class OrderCreatedEvent extends OrderEvent {
        private final Long userId;
        private final List<Item> items;
        
        public OrderCreatedEvent(Long orderId, Long userId, List<Item> items, long timestamp) {
            super("OrderCreated", orderId, timestamp);
            this.userId = userId;
            this.items = items;
        }
        
        public Long getUserId() { return userId; }
        public List<Item> getItems() { return items; }
    }
    
    static class OrderUpdatedEvent extends OrderEvent {
        private final String field;
        private final Object value;
        
        public OrderUpdatedEvent(Long orderId, String field, Object value, long timestamp) {
            super("OrderUpdated", orderId, timestamp);
            this.field = field;
            this.value = value;
        }
        
        public String getField() { return field; }
        public Object getValue() { return value; }
    }
    
    /**
     * ✅ GOOD: State Rebuilding
     */
    static class Order {
        private Long id;
        private Long userId;
        private List<Item> items;
        private String status;
        
        public void apply(OrderEvent event) {
            if (event instanceof OrderCreatedEvent) {
                OrderCreatedEvent created = (OrderCreatedEvent) event;
                this.id = created.getOrderId();
                this.userId = created.getUserId();
                this.items = created.getItems();
                this.status = "CREATED";
            } else if (event instanceof OrderUpdatedEvent) {
                OrderUpdatedEvent updated = (OrderUpdatedEvent) event;
                if ("status".equals(updated.getField())) {
                    this.status = (String) updated.getValue();
                }
            }
        }
        
        // Getters
        public Long getId() { return id; }
        public Long getUserId() { return userId; }
        public List<Item> getItems() { return items; }
        public String getStatus() { return status; }
    }
    
    static class Item {}
    
    public static void main(String[] args) {
        System.out.println("=== Event Sourcing with Kafka ===\n");
        System.out.println("1. Store events instead of state");
        System.out.println("2. Rebuild state from events");
        System.out.println("3. Event replay for new consumers");
        System.out.println("4. Complete audit trail");
    }
}

/**
 * KEY CONCEPTS:
 * 
 * EVENT STORE:
 * - Kafka topic stores all events
 * - Immutable event log
 * - Append-only
 * 
 * STATE REBUILDING:
 * - Replay events to rebuild state
 * - Apply events in order
 * - Can rebuild to any point in time
 * 
 * EVENT REPLAY:
 * - New consumers can replay all events
 * - Rebuild complete state
 * - No data loss
 * 
 * BENEFITS:
 * - Complete audit trail
 * - Time travel
 * - Event replay
 * - Decoupled from state
 * 
 * USE CASES:
 * - Financial systems
 * - Audit requirements
 * - Complex state machines
 * - Event-driven architecture
 */

