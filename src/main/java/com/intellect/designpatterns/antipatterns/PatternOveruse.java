package com.intellect.designpatterns.antipatterns;

/**
 * ANTI-PATTERN: Pattern Overuse
 * 
 * Problem: Using design patterns when simple code would work
 * 
 * Common mistakes:
 * - Using patterns for simple problems
 * - Over-engineering with patterns
 * - Using patterns because they're "cool"
 * - Not understanding when to use patterns
 */
public class PatternOveruse {
    
    // ❌ BAD: Using Factory pattern for simple object creation
    interface Animal {
        void makeSound();
    }
    
    static class Dog implements Animal {
        @Override
        public void makeSound() {
            System.out.println("Woof!");
        }
    }
    
    static class Cat implements Animal {
        @Override
        public void makeSound() {
            System.out.println("Meow!");
        }
    }
    
    // ❌ PROBLEM: Factory pattern for simple case
    static class AnimalFactory {
        public static Animal createAnimal(String type) {
            return switch (type) {
                case "dog" -> new Dog();
                case "cat" -> new Cat();
                default -> throw new IllegalArgumentException("Unknown animal");
            };
        }
    }
    
    // ✅ GOOD: Simple direct instantiation
    // Animal dog = new Dog();  // Much simpler!
    
    // ❌ BAD: Using Strategy pattern for simple if-else
    interface PaymentStrategy {
        void pay(double amount);
    }
    
    static class CreditCardStrategy implements PaymentStrategy {
        @Override
        public void pay(double amount) {
            System.out.println("Paid $" + amount + " with credit card");
        }
    }
    
    static class PayPalStrategy implements PaymentStrategy {
        @Override
        public void pay(double amount) {
            System.out.println("Paid $" + amount + " with PayPal");
        }
    }
    
    static class PaymentProcessor {
        private PaymentStrategy strategy;
        
        public PaymentProcessor(PaymentStrategy strategy) {
            this.strategy = strategy;
        }
        
        public void processPayment(double amount) {
            strategy.pay(amount);
        }
    }
    
    // ❌ PROBLEM: Strategy pattern for simple case
    // ✅ GOOD: Simple if-else or switch would work
    // if (paymentType.equals("credit")) { ... } else { ... }
    
    // ❌ BAD: Using Observer pattern for simple callback
    interface Observer {
        void update(String message);
    }
    
    static class Subject {
        private Observer observer;
        
        public void setObserver(Observer observer) {
            this.observer = observer;
        }
        
        public void doSomething() {
            // Do something
            if (observer != null) {
                observer.update("Done!");
            }
        }
    }
    
    // ❌ PROBLEM: Observer pattern for single callback
    // ✅ GOOD: Simple callback interface would work
    
    public static void main(String[] args) {
        System.out.println("=== Pattern Overuse Examples ===");
        
        // ❌ Over-engineered: Factory for simple case
        Animal dog = AnimalFactory.createAnimal("dog");
        dog.makeSound();
        // ✅ Simpler: Animal dog = new Dog();
        
        // ❌ Over-engineered: Strategy for simple case
        PaymentProcessor processor = new PaymentProcessor(new CreditCardStrategy());
        processor.processPayment(100.0);
        // ✅ Simpler: if (type.equals("credit")) { ... }
        
        System.out.println("\n=== When NOT to Use Patterns ===");
        System.out.println("1. Simple problems - use simple code");
        System.out.println("2. Premature optimization - solve real problems first");
        System.out.println("3. Over-engineering - keep it simple");
        System.out.println("4. Pattern for pattern's sake - understand the problem");
        System.out.println("5. Small codebase - patterns add complexity");
    }
}

/**
 * SOLUTIONS:
 * 
 * 1. Start Simple: Use simple code first, add patterns when needed
 * 2. Understand Problem: Use patterns to solve real problems
 * 3. YAGNI Principle: You Aren't Gonna Need It - don't over-engineer
 * 4. Refactor When Needed: Add patterns when complexity grows
 * 5. Keep It Simple: Simple code is better than complex patterns
 */

