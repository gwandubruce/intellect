package com.intellect.principles.solid.open.closed;

/**
 * GOOD EXAMPLE: Open/Closed Principle Applied
 * 
 * Story: LEGO blocks - extend by adding new blocks, don't modify existing ones
 * 
 * Add new features (extend) without modifying existing code (closed)
 */
public class GoodExample {
    
    // ✅ GOOD: Abstract base class - closed for modification
    // New shapes can be added by extending, without modifying this class
    abstract static class Shape {
        public abstract double calculateArea();
    }
    
    // ✅ GOOD: Concrete implementations - extend base class
    static class Rectangle extends Shape {
        private double width;
        private double height;
        
        public Rectangle(double width, double height) {
            this.width = width;
            this.height = height;
        }
        
        @Override
        public double calculateArea() {
            return width * height;
        }
    }
    
    static class Circle extends Shape {
        private double radius;
        
        public Circle(double radius) {
            this.radius = radius;
        }
        
        @Override
        public double calculateArea() {
            return Math.PI * radius * radius;
        }
    }
    
    // ✅ GOOD: New shape added WITHOUT modifying existing code
    static class Triangle extends Shape {
        private double base;
        private double height;
        
        public Triangle(double base, double height) {
            this.base = base;
            this.height = height;
        }
        
        @Override
        public double calculateArea() {
            return 0.5 * base * height;
        }
    }
    
    // ✅ GOOD: Area calculator - closed for modification
    // Works with any Shape, doesn't need to change when new shapes added
    static class AreaCalculator {
        public double calculateTotalArea(Shape[] shapes) {
            double total = 0;
            for (Shape shape : shapes) {
                total += shape.calculateArea();  // Polymorphism!
            }
            return total;
        }
    }
    
    // ✅ GOOD: Payment processing example
    interface PaymentProcessor {
        void processPayment(double amount);
    }
    
    static class CreditCardProcessor implements PaymentProcessor {
        @Override
        public void processPayment(double amount) {
            System.out.println("Processing credit card payment: $" + amount);
        }
    }
    
    static class PayPalProcessor implements PaymentProcessor {
        @Override
        public void processPayment(double amount) {
            System.out.println("Processing PayPal payment: $" + amount);
        }
    }
    
    // ✅ GOOD: New payment method added WITHOUT modifying existing code
    static class BitcoinProcessor implements PaymentProcessor {
        @Override
        public void processPayment(double amount) {
            System.out.println("Processing Bitcoin payment: $" + amount);
        }
    }
    
    static class PaymentService {
        public void processPayment(PaymentProcessor processor, double amount) {
            processor.processPayment(amount);  // Works with any processor!
        }
    }
    
    public static void main(String[] args) {
        // Shape example - add new shapes without modifying calculator
        Shape[] shapes = {
            new Rectangle(5, 4),
            new Circle(3),
            new Triangle(4, 6)  // New shape added easily!
        };
        
        AreaCalculator calculator = new AreaCalculator();
        double totalArea = calculator.calculateTotalArea(shapes);
        System.out.println("Total area: " + totalArea);
        
        // Payment example - add new payment methods without modifying service
        PaymentService paymentService = new PaymentService();
        paymentService.processPayment(new CreditCardProcessor(), 100.0);
        paymentService.processPayment(new PayPalProcessor(), 50.0);
        paymentService.processPayment(new BitcoinProcessor(), 25.0);  // New method added easily!
        
        System.out.println("\n✅ Benefits of OCP:");
        System.out.println("1. Add new features without modifying existing code");
        System.out.println("2. Existing code remains stable and tested");
        System.out.println("3. Reduced risk of breaking existing functionality");
        System.out.println("4. Easy to extend with new implementations");
    }
}

/**
 * KEY BENEFITS:
 * 
 * 1. **Stability**: Existing code doesn't change, reducing bugs
 * 2. **Extensibility**: Easy to add new features
 * 3. **Testability**: Existing tests don't break
 * 4. **Flexibility**: Can swap implementations easily
 */

