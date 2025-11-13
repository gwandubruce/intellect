package com.intellect.oop.concepts.inheritance;

/**
 * BAD EXAMPLE: Inheritance Anti-Patterns
 * 
 * This demonstrates common mistakes with inheritance:
 * 
 * ❌ Using inheritance for HAS-A relationship (should use composition)
 * ❌ Deep inheritance hierarchies (hard to maintain)
 * ❌ Breaking Liskov Substitution Principle
 * ❌ Tight coupling between parent and child
 * ❌ Using inheritance just for code reuse
 * 
 * Analogy: Trying to make a Car inherit from Engine (wrong relationship!)
 */
public class BadExample {
    
    // ❌ ANTI-PATTERN 1: Inheritance for HAS-A relationship
    // Car HAS-A Engine, not Car IS-A Engine!
    static class Engine {
        private int horsepower;
        
        public Engine(int horsepower) {
            this.horsepower = horsepower;
        }
        
        public void start() {
            System.out.println("Engine started with " + horsepower + " HP");
        }
    }
    
    // ❌ BAD: Car extends Engine (wrong relationship!)
    // Car IS-NOT an Engine, Car HAS an Engine
    static class Car extends Engine {
        private String brand;
        
        public Car(String brand, int horsepower) {
            super(horsepower);  // This doesn't make sense!
            this.brand = brand;
        }
        
        // Now Car has start() from Engine, but it's confusing
        // What does "start a car" mean vs "start an engine"?
    }
    
    // ❌ ANTI-PATTERN 2: Deep inheritance hierarchy
    // Too many levels make code hard to understand and maintain
    static class Animal {
        protected String name;
    }
    
    static class Mammal extends Animal {
        protected boolean hasFur;
    }
    
    static class Dog extends Mammal {
        protected String breed;
    }
    
    static class WorkingDog extends Dog {
        protected String job;
    }
    
    static class PoliceDog extends WorkingDog {
        protected String badgeNumber;
    }
    
    // ❌ PROBLEM: Too many levels! Hard to understand what PoliceDog actually is
    // Better: Use composition or interfaces
    
    // ❌ ANTI-PATTERN 3: Breaking Liskov Substitution Principle
    // Child class should be substitutable for parent without breaking functionality
    static class Rectangle {
        protected int width;
        protected int height;
        
        public Rectangle(int width, int height) {
            this.width = width;
            this.height = height;
        }
        
        public void setWidth(int width) {
            this.width = width;
        }
        
        public void setHeight(int height) {
            this.height = height;
        }
        
        public int getArea() {
            return width * height;
        }
    }
    
    // ❌ BAD: Square extends Rectangle, but violates LSP
    // Square should always have width == height
    // But Rectangle allows independent width/height
    static class Square extends Rectangle {
        public Square(int side) {
            super(side, side);
        }
        
        // ❌ PROBLEM: This breaks the contract!
        // If someone sets width, height should also change
        // But parent class doesn't enforce this
        @Override
        public void setWidth(int width) {
            this.width = width;
            this.height = width;  // Try to maintain square property
        }
        
        @Override
        public void setHeight(int height) {
            this.width = height;
            this.height = height;
        }
    }
    
    // ❌ ANTI-PATTERN 4: Using inheritance just for code reuse
    // Stack IS-NOT a Vector, but Java's Stack extends Vector (bad design!)
    static class MyStack extends java.util.Vector<Object> {
        // ❌ PROBLEM: Stack inherits all Vector methods (add, remove, etc.)
        // But Stack should only have push, pop, peek
        // This violates encapsulation - exposes methods that shouldn't exist
        
        public void push(Object item) {
            addElement(item);  // Using inherited method
        }
        
        public Object pop() {
            if (isEmpty()) {
                throw new RuntimeException("Stack is empty");
            }
            Object item = lastElement();
            removeElementAt(size() - 1);
            return item;
        }
        
        // ❌ PROBLEM: Users can call add(), remove(), etc. from Vector
        // This breaks the stack abstraction!
    }
    
    // ❌ ANTI-PATTERN 5: Fragile base class problem
    static class BaseClass {
        protected java.util.List<String> items = new java.util.ArrayList<>();
        
        public void addItem(String item) {
            items.add(item);
            System.out.println("Added: " + item);
        }
        
        // If we add this method later, it might break child classes!
        public void addAllItems(java.util.List<String> newItems) {
            for (String item : newItems) {
                addItem(item);  // Calls addItem, which child might override
            }
        }
    }
    
    static class ChildClass extends BaseClass {
        private int count = 0;
        
        // Override to count items
        @Override
        public void addItem(String item) {
            super.addItem(item);
            count++;
            System.out.println("Total items: " + count);
        }
        
        // ❌ PROBLEM: If parent's addAllItems() calls addItem(),
        // it will call child's overridden version, which might cause issues
        // This is the "fragile base class" problem
    }
    
    public static void main(String[] args) {
        System.out.println("=== Problem 1: Wrong Relationship ===");
        Car car = new Car("Toyota", 200);
        car.start();  // Confusing - are we starting a car or an engine?
        
        System.out.println("\n=== Problem 2: Deep Hierarchy ===");
        PoliceDog dog = new PoliceDog();
        dog.name = "Rex";  // From Animal
        dog.hasFur = true;  // From Mammal
        dog.breed = "German Shepherd";  // From Dog
        dog.job = "Police";  // From WorkingDog
        dog.badgeNumber = "PD-001";  // From PoliceDog
        // Too many levels to understand!
        
        System.out.println("\n=== Problem 3: LSP Violation ===");
        Rectangle rect = new Square(5);
        rect.setWidth(10);  // This should work for Rectangle
        // But Square tries to maintain square property
        // This breaks the contract - Rectangle users expect independent width/height
        
        System.out.println("\n=== Problem 4: Wrong Abstraction ===");
        MyStack stack = new MyStack();
        stack.push("First");
        stack.push("Second");
        
        // ❌ PROBLEM: Can use Vector methods that shouldn't exist!
        stack.add("Third");  // Should use push()!
        stack.remove(0);  // Breaks stack order!
        // Stack abstraction is broken!
        
        System.out.println("\n=== Problem 5: Fragile Base Class ===");
        ChildClass child = new ChildClass();
        child.addItem("Item 1");
        child.addAllItems(java.util.List.of("Item 2", "Item 3"));
        // addAllItems calls addItem, which calls child's overridden version
        // This might cause unexpected behavior
    }
}

/**
 * SUMMARY OF ANTI-PATTERNS:
 * 
 * 1. ❌ Inheritance for HAS-A → Use composition instead
 * 2. ❌ Deep hierarchies → Keep inheritance shallow (2-3 levels max)
 * 3. ❌ Breaking LSP → Child must be substitutable for parent
 * 4. ❌ Wrong abstraction → Stack shouldn't extend Vector
 * 5. ❌ Fragile base class → Changes in parent break children
 * 
 * BETTER ALTERNATIVES:
 * - Use composition for HAS-A relationships
 * - Use interfaces for contracts
 * - Keep inheritance hierarchies shallow
 * - Follow Liskov Substitution Principle
 * - Prefer composition over inheritance
 */

