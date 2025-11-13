package com.intellect.designpatterns.creational.factory;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

/**
 * ADVANCED EXAMPLE: Factory with Registry and Strategy Pattern
 * 
 * Advanced scenario: Plugin-based Factory System
 * - Factory registry (dynamic registration)
 * - Supplier-based creation (functional approach)
 * - Plugin architecture
 * - Factory with caching
 * 
 * This demonstrates advanced factory patterns
 */
public class AdvancedExample {
    
    interface NotificationService {
        void send(String recipient, String message);
        String getType();
    }
    
    static class EmailService implements NotificationService {
        @Override
        public void send(String recipient, String message) {
            System.out.println("Sending email to " + recipient + ": " + message);
        }
        
        @Override
        public String getType() {
            return "email";
        }
    }
    
    static class SMSService implements NotificationService {
        @Override
        public void send(String recipient, String message) {
            System.out.println("Sending SMS to " + recipient + ": " + message);
        }
        
        @Override
        public String getType() {
            return "sms";
        }
    }
    
    static class PushNotificationService implements NotificationService {
        @Override
        public void send(String recipient, String message) {
            System.out.println("Sending push notification to " + recipient + ": " + message);
        }
        
        @Override
        public String getType() {
            return "push";
        }
    }
    
    // ✅ Advanced Factory with Registry Pattern
    static class NotificationServiceFactory {
        // Registry: Map of type -> supplier (factory function)
        private static final Map<String, Supplier<NotificationService>> registry = new HashMap<>();
        private static final Map<String, NotificationService> cache = new HashMap<>();
        
        // Register default services
        static {
            register("email", EmailService::new);
            register("sms", SMSService::new);
            register("push", PushNotificationService::new);
        }
        
        // ✅ Dynamic registration (plugin architecture)
        public static void register(String type, Supplier<NotificationService> supplier) {
            registry.put(type.toLowerCase(), supplier);
        }
        
        // ✅ Factory with caching (singleton per type)
        public static NotificationService getService(String type) {
            return cache.computeIfAbsent(type.toLowerCase(), t -> {
                Supplier<NotificationService> supplier = registry.get(t);
                if (supplier == null) {
                    throw new IllegalArgumentException("Unknown notification type: " + type);
                }
                return supplier.get();
            });
        }
        
        // ✅ Factory without caching (new instance each time)
        public static NotificationService createService(String type) {
            Supplier<NotificationService> supplier = registry.get(type.toLowerCase());
            if (supplier == null) {
                throw new IllegalArgumentException("Unknown notification type: " + type);
            }
            return supplier.get();
        }
        
        // Get all registered types
        public static java.util.Set<String> getRegisteredTypes() {
            return registry.keySet();
        }
    }
    
    // Custom notification service (plugin)
    static class SlackService implements NotificationService {
        @Override
        public void send(String recipient, String message) {
            System.out.println("Sending Slack message to " + recipient + ": " + message);
        }
        
        @Override
        public String getType() {
            return "slack";
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Advanced Factory: Registry Pattern ===");
        
        // Use registered services
        NotificationService email = NotificationServiceFactory.getService("email");
        email.send("user@example.com", "Hello via email");
        
        NotificationService sms = NotificationServiceFactory.getService("sms");
        sms.send("+1234567890", "Hello via SMS");
        
        // ✅ Dynamic registration (plugin)
        System.out.println("\n--- Dynamic Registration ---");
        NotificationServiceFactory.register("slack", SlackService::new);
        NotificationService slack = NotificationServiceFactory.getService("slack");
        slack.send("#general", "Hello via Slack");
        
        // Caching demonstration
        System.out.println("\n--- Caching ---");
        NotificationService email1 = NotificationServiceFactory.getService("email");
        NotificationService email2 = NotificationServiceFactory.getService("email");
        System.out.println("Same instance (cached): " + (email1 == email2));
        
        NotificationService email3 = NotificationServiceFactory.createService("email");
        System.out.println("Different instance (new): " + (email1 != email3));
        
        System.out.println("\nRegistered types: " + NotificationServiceFactory.getRegisteredTypes());
        
        // ✅ Benefits:
        // 1. Dynamic registration - plugin architecture
        // 2. Caching - singleton per type
        // 3. Functional approach - supplier-based
        // 4. Extensible - easy to add new services
    }
}

