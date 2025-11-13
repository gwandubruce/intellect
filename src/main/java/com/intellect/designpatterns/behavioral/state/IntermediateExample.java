package com.intellect.designpatterns.behavioral.state;

import java.util.*;

/**
 * INTERMEDIATE EXAMPLE: State Pattern with State Machine
 * 
 * Real-world scenario: Order processing system
 * - Order states: Pending → Processing → Shipped → Delivered
 * - Each state has different behavior and allowed transitions
 * - State transitions with validation
 * - State history tracking
 * 
 * This demonstrates state pattern in a production scenario
 */
public class IntermediateExample {
    
    // State interface
    interface OrderState {
        void process(Order order);
        void ship(Order order);
        void deliver(Order order);
        void cancel(Order order);
        String getStateName();
    }
    
    // Context - Order
    static class Order {
        private OrderState currentState;
        private String orderId;
        private List<String> stateHistory;
        
        public Order(String orderId) {
            this.orderId = orderId;
            this.currentState = new PendingState();
            this.stateHistory = new ArrayList<>();
            stateHistory.add("Pending");
        }
        
        public void setState(OrderState state) {
            this.currentState = state;
            stateHistory.add(state.getStateName());
            System.out.println("Order " + orderId + " transitioned to: " + state.getStateName());
        }
        
        public void process() {
            currentState.process(this);
        }
        
        public void ship() {
            currentState.ship(this);
        }
        
        public void deliver() {
            currentState.deliver(this);
        }
        
        public void cancel() {
            currentState.cancel(this);
        }
        
        public OrderState getCurrentState() {
            return currentState;
        }
        
        public List<String> getStateHistory() {
            return new ArrayList<>(stateHistory);
        }
    }
    
    // Concrete states
    static class PendingState implements OrderState {
        @Override
        public void process(Order order) {
            System.out.println("Processing order...");
            order.setState(new ProcessingState());
        }
        
        @Override
        public void ship(Order order) {
            System.out.println("Cannot ship - order not processed yet");
        }
        
        @Override
        public void deliver(Order order) {
            System.out.println("Cannot deliver - order not shipped yet");
        }
        
        @Override
        public void cancel(Order order) {
            System.out.println("Order cancelled");
            order.setState(new CancelledState());
        }
        
        @Override
        public String getStateName() {
            return "Pending";
        }
    }
    
    static class ProcessingState implements OrderState {
        @Override
        public void process(Order order) {
            System.out.println("Order already being processed");
        }
        
        @Override
        public void ship(Order order) {
            System.out.println("Shipping order...");
            order.setState(new ShippedState());
        }
        
        @Override
        public void deliver(Order order) {
            System.out.println("Cannot deliver - order not shipped yet");
        }
        
        @Override
        public void cancel(Order order) {
            System.out.println("Order cancelled during processing");
            order.setState(new CancelledState());
        }
        
        @Override
        public String getStateName() {
            return "Processing";
        }
    }
    
    static class ShippedState implements OrderState {
        @Override
        public void process(Order order) {
            System.out.println("Order already shipped");
        }
        
        @Override
        public void ship(Order order) {
            System.out.println("Order already shipped");
        }
        
        @Override
        public void deliver(Order order) {
            System.out.println("Delivering order...");
            order.setState(new DeliveredState());
        }
        
        @Override
        public void cancel(Order order) {
            System.out.println("Cannot cancel - order already shipped");
        }
        
        @Override
        public String getStateName() {
            return "Shipped";
        }
    }
    
    static class DeliveredState implements OrderState {
        @Override
        public void process(Order order) {
            System.out.println("Order already delivered");
        }
        
        @Override
        public void ship(Order order) {
            System.out.println("Order already delivered");
        }
        
        @Override
        public void deliver(Order order) {
            System.out.println("Order already delivered");
        }
        
        @Override
        public void cancel(Order order) {
            System.out.println("Cannot cancel - order already delivered");
        }
        
        @Override
        public String getStateName() {
            return "Delivered";
        }
    }
    
    static class CancelledState implements OrderState {
        @Override
        public void process(Order order) {
            System.out.println("Cannot process - order cancelled");
        }
        
        @Override
        public void ship(Order order) {
            System.out.println("Cannot ship - order cancelled");
        }
        
        @Override
        public void deliver(Order order) {
            System.out.println("Cannot deliver - order cancelled");
        }
        
        @Override
        public void cancel(Order order) {
            System.out.println("Order already cancelled");
        }
        
        @Override
        public String getStateName() {
            return "Cancelled";
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Intermediate State: Order Processing ===");
        
        Order order = new Order("ORD-001");
        
        // ✅ State transitions
        order.process();
        order.ship();
        order.deliver();
        
        System.out.println("\nState history: " + order.getStateHistory());
        
        // Try invalid transition
        System.out.println("\n--- Invalid Transition ---");
        order.cancel();  // Already delivered, can't cancel
        
        // ✅ Benefits:
        // 1. State-specific behavior - each state has different behavior
        // 2. Validated transitions - states control transitions
        // 3. Clear state machine - easy to understand flow
        // 4. Extensible - easy to add new states
    }
}

