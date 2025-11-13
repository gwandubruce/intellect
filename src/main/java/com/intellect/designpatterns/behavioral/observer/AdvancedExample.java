package com.intellect.designpatterns.behavioral.observer;

import java.util.*;
import java.util.concurrent.*;
import java.util.function.Consumer;

/**
 * ADVANCED EXAMPLE: Observer with Event Bus and Async Notifications
 * 
 * Advanced scenario: Event-driven architecture
 * - Event bus for decoupled communication
 * - Async observer notifications
 * - Event filtering and routing
 * - Observer priority and ordering
 * 
 * This demonstrates advanced observer patterns
 */
public class AdvancedExample {
    
    // Event interface
    interface Event {
        String getType();
        Object getData();
        long getTimestamp();
    }
    
    // Generic event implementation
    static class GenericEvent implements Event {
        private final String type;
        private final Object data;
        private final long timestamp;
        
        public GenericEvent(String type, Object data) {
            this.type = type;
            this.data = data;
            this.timestamp = System.currentTimeMillis();
        }
        
        @Override
        public String getType() { return type; }
        @Override
        public Object getData() { return data; }
        @Override
        public long getTimestamp() { return timestamp; }
    }
    
    // Observer with priority
    interface EventObserver {
        void onEvent(Event event);
        String getObserverId();
        int getPriority();  // Higher priority = notified first
        boolean accepts(String eventType);  // Event filtering
    }
    
    // ✅ Event Bus - Advanced observer pattern
    static class EventBus {
        private final List<EventObserver> observers = new CopyOnWriteArrayList<>();
        private final ExecutorService executor = Executors.newFixedThreadPool(5);
        
        public void subscribe(EventObserver observer) {
            observers.add(observer);
            // Sort by priority (higher first)
            observers.sort((a, b) -> Integer.compare(b.getPriority(), a.getPriority()));
            System.out.println("Observer subscribed: " + observer.getObserverId());
        }
        
        public void unsubscribe(EventObserver observer) {
            observers.remove(observer);
            System.out.println("Observer unsubscribed: " + observer.getObserverId());
        }
        
        // ✅ Async notification
        public void publish(Event event) {
            System.out.println("\nPublishing event: " + event.getType());
            for (EventObserver observer : observers) {
                if (observer.accepts(event.getType())) {
                    // ✅ Async notification
                    executor.submit(() -> {
                        try {
                            observer.onEvent(event);
                        } catch (Exception e) {
                            System.err.println("Error in observer " + observer.getObserverId() + ": " + e.getMessage());
                        }
                    });
                }
            }
        }
        
        public void shutdown() {
            executor.shutdown();
        }
    }
    
    // Concrete observers
    static class LoggingObserver implements EventObserver {
        @Override
        public void onEvent(Event event) {
            System.out.println(String.format(
                "[LOG] Event: %s, Data: %s, Time: %d",
                event.getType(), event.getData(), event.getTimestamp()
            ));
        }
        
        @Override
        public String getObserverId() {
            return "Logger";
        }
        
        @Override
        public int getPriority() {
            return 100;  // High priority - log first
        }
        
        @Override
        public boolean accepts(String eventType) {
            return true;  // Accept all events
        }
    }
    
    static class EmailNotificationObserver implements EventObserver {
        @Override
        public void onEvent(Event event) {
            System.out.println(String.format(
                "[EMAIL] Sending email notification for: %s",
                event.getType()
            ));
        }
        
        @Override
        public String getObserverId() {
            return "EmailNotifier";
        }
        
        @Override
        public int getPriority() {
            return 50;
        }
        
        @Override
        public boolean accepts(String eventType) {
            return eventType.startsWith("user.");  // Only user events
        }
    }
    
    static class AnalyticsObserver implements EventObserver {
        @Override
        public void onEvent(Event event) {
            System.out.println(String.format(
                "[ANALYTICS] Recording event: %s for analysis",
                event.getType()
            ));
        }
        
        @Override
        public String getObserverId() {
            return "Analytics";
        }
        
        @Override
        public int getPriority() {
            return 10;  // Low priority
        }
        
        @Override
        public boolean accepts(String eventType) {
            return true;
        }
    }
    
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Advanced Observer: Event Bus ===");
        
        EventBus eventBus = new EventBus();
        
        // Subscribe observers
        eventBus.subscribe(new LoggingObserver());
        eventBus.subscribe(new EmailNotificationObserver());
        eventBus.subscribe(new AnalyticsObserver());
        
        // Publish events
        eventBus.publish(new GenericEvent("user.created", "User ID: 123"));
        eventBus.publish(new GenericEvent("order.placed", "Order ID: 456"));
        eventBus.publish(new GenericEvent("user.updated", "User ID: 123"));
        
        // Wait for async processing
        Thread.sleep(500);
        
        eventBus.shutdown();
        
        // ✅ Benefits:
        // 1. Event-driven architecture
        // 2. Async notifications - non-blocking
        // 3. Event filtering - observers choose events
        // 4. Priority-based ordering
        // 5. Decoupled communication
    }
}

