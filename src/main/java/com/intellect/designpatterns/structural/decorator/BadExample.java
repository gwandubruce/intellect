package com.intellect.designpatterns.structural.decorator;

/**
 * BAD EXAMPLE: Not Using Decorator Pattern
 * 
 * Problem: Subclass explosion - need class for every combination
 */
public class BadExample {
    
    // ❌ BAD: Need separate class for each combination!
    static class SimpleCoffee {
        public double getCost() { return 2.0; }
    }
    
    static class CoffeeWithMilk {
        public double getCost() { return 2.5; }
    }
    
    static class CoffeeWithSugar {
        public double getCost() { return 2.2; }
    }
    
    static class CoffeeWithMilkAndSugar {
        public double getCost() { return 2.7; }
    }
    
    static class CoffeeWithMilkAndWhippedCream {
        public double getCost() { return 3.2; }
    }
    
    // ❌ PROBLEM: Need class for EVERY combination!
    // With 3 toppings, need 2³ = 8 classes!
    // With 4 toppings, need 2⁴ = 16 classes!
    // This is subclass explosion!
    
    public static void main(String[] args) {
        System.out.println("❌ Problems without Decorator:");
        System.out.println("1. Subclass explosion - need class for each combination");
        System.out.println("2. Can't combine decorators dynamically");
        System.out.println("3. Hard to maintain");
        System.out.println("4. Violates Open/Closed Principle");
    }
}

/**
 * SOLUTION:
 * Use Decorator pattern - can combine decorators dynamically
 * No need for separate classes for each combination
 */

