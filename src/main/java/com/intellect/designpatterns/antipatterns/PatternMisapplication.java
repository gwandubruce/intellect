package com.intellect.designpatterns.antipatterns;

/**
 * ANTI-PATTERN: Pattern Misapplication
 * 
 * Problem: Using the wrong pattern for the problem
 * 
 * Common mistakes:
 * - Using Singleton when you need Factory
 * - Using Strategy when you need State
 * - Using Observer when you need Mediator
 * - Not understanding pattern differences
 */
public class PatternMisapplication {
    
    // ❌ BAD: Using Singleton instead of Factory
    // Problem: Need to create different types of connections
    static class DatabaseConnectionSingleton {
        private static DatabaseConnectionSingleton instance;
        private String type;  // ❌ PROBLEM: Can only have one type
        
        private DatabaseConnectionSingleton(String type) {
            this.type = type;
        }
        
        public static DatabaseConnectionSingleton getInstance(String type) {
            if (instance == null) {
                instance = new DatabaseConnectionSingleton(type);
            }
            // ❌ PROBLEM: Can't change type after first creation
            return instance;
        }
    }
    
    // ✅ GOOD: Use Factory instead
    // ConnectionFactory.createConnection("mysql")
    // ConnectionFactory.createConnection("postgres")
    
    // ❌ BAD: Using Strategy instead of State
    // Problem: Vending machine behavior changes with state
    static class VendingMachineStrategy {
        private PaymentStrategy strategy;  // ❌ Wrong pattern
        
        public void setStrategy(PaymentStrategy strategy) {
            this.strategy = strategy;
        }
        
        public void insertCoin() {
            // ❌ PROBLEM: Strategy doesn't handle state transitions
            strategy.pay(0);  // Doesn't make sense
        }
    }
    
    interface PaymentStrategy {
        void pay(double amount);
    }
    
    // ✅ GOOD: Use State pattern instead
    // VendingMachine has states: Idle, HasMoney, Dispensing
    
    // ❌ BAD: Using Observer instead of Mediator
    // Problem: Multiple objects need to communicate
    static class ChatRoomObserver {
        private java.util.List<Observer> observers;
        
        public ChatRoomObserver() {
            this.observers = new java.util.ArrayList<>();
        }
        
        public void addObserver(Observer observer) {
            observers.add(observer);
        }
        
        public void sendMessage(String message, Observer sender) {
            // ❌ PROBLEM: Observer is one-to-many, not many-to-many
            // Can't handle complex communication between multiple objects
            for (Observer observer : observers) {
                if (observer != sender) {
                    observer.update(message);
                }
            }
        }
    }
    
    interface Observer {
        void update(String message);
    }
    
    // ✅ GOOD: Use Mediator for many-to-many communication
    
    // ❌ BAD: Using Adapter instead of Decorator
    // Problem: Want to add behavior to existing object
    static class CoffeeAdapter {
        private OldCoffeeMachine oldMachine;
        
        public CoffeeAdapter(OldCoffeeMachine oldMachine) {
            this.oldMachine = oldMachine;
        }
        
        public void makeCoffee() {
            // ❌ PROBLEM: Adapter changes interface, not adds behavior
            oldMachine.brew();  // Just wrapping, not adding functionality
        }
    }
    
    static class OldCoffeeMachine {
        public void brew() {
            System.out.println("Brewing coffee");
        }
    }
    
    // ✅ GOOD: Use Decorator to add behavior (e.g., add milk, sugar)
    
    public static void main(String[] args) {
        System.out.println("=== Pattern Misapplication Examples ===");
        
        System.out.println("\n=== Common Mistakes ===");
        System.out.println("1. Singleton for Factory: Need multiple instances");
        System.out.println("2. Strategy for State: Behavior changes with state");
        System.out.println("3. Observer for Mediator: Need many-to-many communication");
        System.out.println("4. Adapter for Decorator: Want to add behavior");
        System.out.println("5. Not Understanding: Study pattern differences");
    }
}

/**
 * SOLUTIONS:
 * 
 * 1. Understand Patterns: Know when to use each pattern
 * 2. Understand Problem: Analyze the problem first
 * 3. Pattern Differences: Know differences between similar patterns
 * 4. Start Simple: Use simple solution, add pattern when needed
 * 5. Learn Examples: Study real-world examples of each pattern
 */

