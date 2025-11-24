package com.intellect.messaging.scenarios;

import java.util.*;

/**
 * SAGA PATTERN WITH MESSAGING
 * 
 * Memory Aid: "Transaction Chain" - Series of transactions with compensation
 * 
 * Pattern: Manage distributed transactions using compensating actions
 * 
 * Types:
 * 1. Choreography - Each service knows what to do next
 * 2. Orchestration - Central orchestrator coordinates
 * 
 * Benefits:
 * - Distributed transactions without 2PC
 * - Fault tolerance
 * - Eventual consistency
 */
public class SagaPatternExample {
    
    /**
     * ✅ GOOD: Saga Choreography (Event-Driven)
     * 
     * Each service publishes events, others react
     */
    static class SagaChoreographyExample {
        
        // Order Service
        public class OrderService {
            private final OrderRepository orderRepository = new OrderRepository();
            private final EventPublisher eventPublisher = new EventPublisher();
            
            public void createOrder(Order order) {
                // ✅ Step 1: Create order
                orderRepository.save(order);
                
                // ✅ Publish event
                eventPublisher.publish(new OrderCreatedEvent(order.getId(), order.getTotal()));
            }
            
            @EventListener
            public void handlePaymentFailed(PaymentFailedEvent event) {
                // ✅ Compensate: Cancel order
                orderRepository.cancel(event.getOrderId());
            }
        }
        
        // Payment Service
        public class PaymentService {
            private final EventPublisher eventPublisher = new EventPublisher();
            
            @EventListener
            public void handleOrderCreated(OrderCreatedEvent event) {
                try {
                    // ✅ Step 2: Process payment
                    processPaymentInternal(event.getOrderId(), event.getAmount());
                    eventPublisher.publish(new PaymentSucceededEvent(event.getOrderId()));
                } catch (Exception e) {
                    // ✅ Compensate: Publish failure
                    eventPublisher.publish(new PaymentFailedEvent(event.getOrderId()));
                }
            }
            
            private void processPaymentInternal(Long orderId, double amount) {
                // Process payment
            }
        }
        
        // Inventory Service
        public class InventoryService {
            private final EventPublisher eventPublisher = new EventPublisher();
            
            @EventListener
            public void handlePaymentSucceeded(PaymentSucceededEvent event) {
                try {
                    // ✅ Step 3: Reserve inventory
                    reserveInventoryInternal(event.getOrderId());
                    eventPublisher.publish(new InventoryReservedEvent(event.getOrderId()));
                } catch (Exception e) {
                    // ✅ Compensate: Refund payment
                    eventPublisher.publish(new RefundPaymentEvent(event.getOrderId()));
                }
            }
            
            @EventListener
            public void handleRefundPayment(RefundPaymentEvent event) {
                // ✅ Compensate: Release inventory
                releaseInventoryInternal(event.getOrderId());
            }
            
            private void reserveInventoryInternal(Long orderId) {
                // Reserve inventory
            }
            
            private void releaseInventoryInternal(Long orderId) {
                // Release inventory
            }
        }
    }
    
    /**
     * ✅ GOOD: Saga Orchestration (Centralized)
     * 
     * Central orchestrator coordinates steps
     */
    static class SagaOrchestrationExample {
        
        public class OrderOrchestrator {
            private final OrderService orderService = new OrderService();
            private final PaymentService paymentService = new PaymentService();
            private final InventoryService inventoryService = new InventoryService();
            
            public void createOrder(Order order) {
                SagaStateManagement.SagaContext context = new SagaStateManagement.SagaContext(order.getId());
                
                try {
                    // ✅ Step 1: Create order
                    orderService.createOrder(order);
                    context.addStep("order-created");
                    
                    // ✅ Step 2: Process payment
                    paymentService.processPayment(order.getId(), order.getTotal());
                    context.addStep("payment-processed");
                    
                    // ✅ Step 3: Reserve inventory
                    inventoryService.reserveInventory(order.getId());
                    context.addStep("inventory-reserved");
                    
                    // ✅ Success
                    context.complete();
                } catch (Exception e) {
                    // ✅ Compensate: Rollback in reverse order
                    compensate(context);
                }
            }
            
            private void compensate(SagaStateManagement.SagaContext context) {
                // ✅ Compensate in reverse order
                if (context.hasStep("inventory-reserved")) {
                    inventoryService.releaseInventory(context.getOrderId());
                }
                if (context.hasStep("payment-processed")) {
                    paymentService.refundPayment(context.getOrderId());
                }
                if (context.hasStep("order-created")) {
                    orderService.cancelOrder(context.getOrderId());
                }
            }
        }
    }
    
    /**
     * ✅ GOOD: Saga State Management
     */
    static class SagaStateManagement {
        
        public class SagaContext {
            private final Long orderId;
            private final List<String> completedSteps = new ArrayList<>();
            private SagaStatus status = SagaStatus.PENDING;
            
            public SagaContext(Long orderId) {
                this.orderId = orderId;
            }
            
            public void addStep(String step) {
                completedSteps.add(step);
            }
            
            public boolean hasStep(String step) {
                return completedSteps.contains(step);
            }
            
            public void complete() {
                this.status = SagaStatus.COMPLETED;
            }
            
            public void fail() {
                this.status = SagaStatus.FAILED;
            }
            
            public Long getOrderId() { return orderId; }
            public SagaStatus getStatus() { return status; }
            
            enum SagaStatus {
                PENDING, COMPLETED, FAILED, COMPENSATING
            }
        }
    }
    
    // Helper classes
    static class Order {
        Order(Long id, double total) {}
        Long getId() { return null; }
        double getTotal() { return 0; }
    }
    static class OrderRepository {
        void save(Order o) {}
        void cancel(Long id) {}
    }
    static class OrderService {
        void createOrder(Order o) {}
        void cancelOrder(Long id) {}
    }
    static class PaymentService {
        void processPayment(Long id, double amount) {}
        void refundPayment(Long id) {}
    }
    static class InventoryService {
        void reserveInventory(Long id) {}
        void releaseInventory(Long id) {}
    }
    static class EventPublisher {
        void publish(Object event) {}
    }
    @interface EventListener {}
    static class OrderCreatedEvent {
        OrderCreatedEvent(Long id, double amount) {}
        Long getOrderId() { return null; }
        double getAmount() { return 0; }
    }
    static class PaymentSucceededEvent {
        PaymentSucceededEvent(Long id) {}
        Long getOrderId() { return null; }
    }
    static class PaymentFailedEvent {
        PaymentFailedEvent(Long id) {}
        Long getOrderId() { return null; }
    }
    static class InventoryReservedEvent {
        InventoryReservedEvent(Long id) {}
    }
    static class RefundPaymentEvent {
        RefundPaymentEvent(Long id) {}
        Long getOrderId() { return null; }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Saga Pattern with Messaging ===\n");
        System.out.println("1. Choreography - Event-driven coordination");
        System.out.println("2. Orchestration - Centralized coordination");
        System.out.println("3. Compensation - Rollback actions");
        System.out.println("4. State Management - Track saga progress");
    }
}

/**
 * KEY CONCEPTS:
 * 
 * SAGA:
 * - Series of transactions
 * - Compensating actions
 * - No 2PC needed
 * 
 * CHOREOGRAPHY:
 * - Event-driven
 * - Decentralized
 * - Services react to events
 * 
 * ORCHESTRATION:
 * - Centralized
 * - Orchestrator coordinates
 * - More control
 * 
 * COMPENSATION:
 * - Reverse actions
 * - Rollback in reverse order
 * - Handle failures
 * 
 * USE CASES:
 * - Distributed transactions
 * - Long-running processes
 * - Microservices coordination
 */

