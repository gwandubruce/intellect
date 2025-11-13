package com.intellect.springboot.advanced;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

/**
 * EVENT-DRIVEN ARCHITECTURE
 * 
 * Demonstrates Spring's event publishing and listening mechanism
 * 
 * Analogy: Events = News broadcast - publisher sends, listeners receive
 * 
 * Benefits:
 * - Loose coupling between components
 * - Asynchronous processing
 * - Easy to add new listeners
 * - Better separation of concerns
 */
@Service
public class EventDrivenExample {
    
    private final ApplicationEventPublisher eventPublisher;
    
    public EventDrivenExample(ApplicationEventPublisher eventPublisher) {
        this.eventPublisher = eventPublisher;
    }
    
    /**
     * Publish custom event
     */
    public void createUser(String username, String email) {
        // Business logic
        System.out.println("Creating user: " + username);
        
        // Publish event
        UserCreatedEvent event = new UserCreatedEvent(this, username, email);
        eventPublisher.publishEvent(event);
    }
    
    /**
     * Publish order event
     */
    public void placeOrder(Long orderId, Double amount) {
        System.out.println("Placing order: " + orderId);
        
        OrderPlacedEvent event = new OrderPlacedEvent(this, orderId, amount);
        eventPublisher.publishEvent(event);
    }
}

/**
 * Custom Event Classes
 */
class UserCreatedEvent {
    private final Object source;
    private final String username;
    private final String email;
    
    public UserCreatedEvent(Object source, String username, String email) {
        this.source = source;
        this.username = username;
        this.email = email;
    }
    
    public String getUsername() { return username; }
    public String getEmail() { return email; }
}

class OrderPlacedEvent {
    private final Object source;
    private final Long orderId;
    private final Double amount;
    
    public OrderPlacedEvent(Object source, Long orderId, Double amount) {
        this.source = source;
        this.orderId = orderId;
        this.amount = amount;
    }
    
    public Long getOrderId() { return orderId; }
    public Double getAmount() { return amount; }
}

/**
 * Event Listeners
 */
@Component
class UserEventListener {
    
    /**
     * @EventListener - Listen to specific event type
     */
    @EventListener
    public void handleUserCreated(UserCreatedEvent event) {
        System.out.println("Listener 1: User created - " + event.getUsername());
        // Send welcome email, create profile, etc.
    }
    
    /**
     * Multiple listeners for same event
     */
    @EventListener
    public void sendWelcomeEmail(UserCreatedEvent event) {
        System.out.println("Sending welcome email to: " + event.getEmail());
    }
    
    /**
     * Async event listener - Non-blocking
     */
    @Async
    @EventListener
    public void handleUserCreatedAsync(UserCreatedEvent event) {
        System.out.println("Async: Processing user creation: " + event.getUsername());
        // Long-running operation
    }
    
    /**
     * Conditional event listener
     */
    @EventListener(condition = "#event.amount > 100")
    public void handleLargeOrder(OrderPlacedEvent event) {
        System.out.println("Large order detected: " + event.getOrderId() + 
            " - Amount: " + event.getAmount());
    }
    
    /**
     * Listen to multiple event types
     */
    @EventListener
    public void handleGenericEvent(Object event) {
        System.out.println("Generic event received: " + event.getClass().getSimpleName());
    }
}

/**
 * Transactional Event Listener
 * 
 * Only fires after transaction commits
 */
@Component
class TransactionalEventListener {
    
    /**
     * @TransactionalEventListener - Fires after transaction commits
     * 
     * phase = TransactionPhase.AFTER_COMMIT (default)
     * phase = TransactionPhase.AFTER_ROLLBACK
     * phase = TransactionPhase.BEFORE_COMMIT
     */
    @org.springframework.transaction.event.TransactionalEventListener
    public void handleAfterCommit(UserCreatedEvent event) {
        System.out.println("Transaction committed - Processing: " + event.getUsername());
        // Safe to perform operations that require committed data
    }
}

/**
 * KEY CONCEPTS:
 * 
 * 1. ApplicationEventPublisher - Publish events
 * 2. @EventListener - Listen to events
 * 3. @Async - Process events asynchronously
 * 4. @TransactionalEventListener - Transaction-aware events
 * 5. Custom Events - Extend ApplicationEvent or use POJOs
 * 
 * USE CASES:
 * 
 * - User registration (send email, create profile)
 * - Order processing (inventory, notifications)
 * - Audit logging
 * - Cache invalidation
 * - Integration with external systems
 * 
 * BEST PRACTICES:
 * 
 * 1. Keep events immutable
 * 2. Use specific event types
 * 3. Handle exceptions in listeners
 * 4. Use async for long-running operations
 * 5. Use transactional listeners for database operations
 */

