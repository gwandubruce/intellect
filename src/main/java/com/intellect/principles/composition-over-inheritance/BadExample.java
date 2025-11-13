package com.intellect.principles.composition.over.inheritance;

/**
 * BAD EXAMPLE: Using Inheritance Instead of Composition
 * 
 * Story: Car IS-A Engine (wrong relationship!)
 * 
 * Inheritance creates tight coupling and inflexibility
 */
public class BadExample {
    
    // ❌ BAD: Car extends Engine (wrong relationship!)
    static class Engine {
        public void start() {
            System.out.println("Engine started");
        }
    }
    
    // ❌ PROBLEM: Car IS-NOT an Engine!
    static class Car extends Engine {
        private String brand;
        
        public Car(String brand) {
            this.brand = brand;
        }
        
        // Inherits start() from Engine, but relationship is wrong
    }
    
    // ❌ PROBLEM: Can't swap engines - tightly coupled!
    // Can't have electric engine, gas engine, etc.
    
    public static void main(String[] args) {
        System.out.println("❌ Inheritance Problem:");
        System.out.println("Car IS-NOT an Engine");
        System.out.println("Can't swap engines");
        System.out.println("Tightly coupled");
        System.out.println("\nSolution: Use composition - Car HAS-A Engine");
    }
}

