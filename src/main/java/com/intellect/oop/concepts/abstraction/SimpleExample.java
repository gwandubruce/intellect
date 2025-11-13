package com.intellect.oop.concepts.abstraction;

/**
 * SIMPLE EXAMPLE: Abstraction Basics
 * 
 * Demonstrates:
 * - Abstract classes
 * - Interfaces
 * - Hiding implementation details
 * - Showing only what's needed
 * 
 * Analogy: Car dashboard - you use pedals/buttons, don't see engine internals
 */
public class SimpleExample {
    
    // ABSTRACT CLASS: Cannot be instantiated, defines common structure
    abstract static class Shape {
        protected String name;
        
        public Shape(String name) {
            this.name = name;
        }
        
        // Concrete method (has implementation)
        public void displayName() {
            System.out.println("Shape: " + name);
        }
        
        // Abstract method (no implementation - must be provided by child)
        public abstract double calculateArea();
        
        public abstract double calculatePerimeter();
    }
    
    // CONCRETE CLASS: Implements abstract methods
    static class Circle extends Shape {
        private double radius;
        
        public Circle(String name, double radius) {
            super(name);
            this.radius = radius;
        }
        
        @Override
        public double calculateArea() {
            return Math.PI * radius * radius;
        }
        
        @Override
        public double calculatePerimeter() {
            return 2 * Math.PI * radius;
        }
    }
    
    static class Rectangle extends Shape {
        private double width;
        private double height;
        
        public Rectangle(String name, double width, double height) {
            super(name);
            this.width = width;
            this.height = height;
        }
        
        @Override
        public double calculateArea() {
            return width * height;
        }
        
        @Override
        public double calculatePerimeter() {
            return 2 * (width + height);
        }
    }
    
    // INTERFACE: Pure contract (what, not how)
    interface PaymentMethod {
        // Abstract method (implicitly public abstract)
        void processPayment(double amount);
        
        // Default method (Java 8+) - has implementation
        default void validateAmount(double amount) {
            if (amount <= 0) {
                throw new IllegalArgumentException("Amount must be positive");
            }
        }
    }
    
    // IMPLEMENTATIONS: Hide how payment is processed
    static class CreditCardPayment implements PaymentMethod {
        private String cardNumber;
        
        public CreditCardPayment(String cardNumber) {
            this.cardNumber = cardNumber;
        }
        
        @Override
        public void processPayment(double amount) {
            validateAmount(amount);  // Use default method
            // Implementation details hidden from user
            System.out.println("Processing credit card payment of $" + amount);
            System.out.println("Card: ****" + cardNumber.substring(cardNumber.length() - 4));
            // Actual payment processing logic here (hidden)
        }
    }
    
    static class PayPalPayment implements PaymentMethod {
        private String email;
        
        public PayPalPayment(String email) {
            this.email = email;
        }
        
        @Override
        public void processPayment(double amount) {
            validateAmount(amount);
            // Different implementation, same interface
            System.out.println("Processing PayPal payment of $" + amount);
            System.out.println("Email: " + email);
            // PayPal API calls here (hidden)
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Abstract Classes ===");
        // Cannot instantiate abstract class
        // Shape shape = new Shape("Generic");  // ❌ Compilation error!
        
        // But can use concrete implementations
        Shape circle = new Circle("My Circle", 5.0);
        Shape rectangle = new Rectangle("My Rectangle", 4.0, 6.0);
        
        // User only sees what they need (calculateArea, calculatePerimeter)
        // Implementation details (formulas) are hidden
        circle.displayName();
        System.out.println("Area: " + circle.calculateArea());
        System.out.println("Perimeter: " + circle.calculatePerimeter());
        
        rectangle.displayName();
        System.out.println("Area: " + rectangle.calculateArea());
        System.out.println("Perimeter: " + rectangle.calculatePerimeter());
        
        System.out.println("\n=== Interfaces ===");
        // User only sees processPayment() - implementation is hidden
        PaymentMethod creditCard = new CreditCardPayment("1234567890123456");
        PaymentMethod paypal = new PayPalPayment("user@example.com");
        
        // Same interface, different implementations
        creditCard.processPayment(100.0);
        paypal.processPayment(50.0);
        
        // User doesn't need to know:
        // - How credit card processing works
        // - How PayPal API is called
        // - Database operations
        // - Network requests
        // All hidden behind the interface!
    }
}

/**
 * KEY TAKEAWAYS:
 * 
 * 1. Abstraction hides complexity (how) and shows essentials (what)
 * 2. Abstract classes: Cannot instantiate, can have implementation
 * 3. Interfaces: Pure contract, implementation provided by classes
 * 4. User code works with interface, doesn't care about implementation
 * 5. Implementation can change without affecting user code
 */

