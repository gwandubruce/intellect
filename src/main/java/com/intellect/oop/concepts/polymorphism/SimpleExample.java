package com.intellect.oop.concepts.polymorphism;

/**
 * SIMPLE EXAMPLE: Polymorphism Basics
 * 
 * Demonstrates:
 * - Runtime polymorphism (method overriding)
 * - One reference, multiple object types
 * - Same method call, different behaviors
 * 
 * Analogy: One remote control (Animal reference) controlling different devices (Dog, Cat, Bird)
 */
public class SimpleExample {
    
    // Base class
    static class Animal {
        protected String name;
        
        public Animal(String name) {
            this.name = name;
        }
        
        // Method that will be overridden
        public void makeSound() {
            System.out.println(name + " makes a sound");
        }
    }
    
    // Child class 1
    static class Dog extends Animal {
        public Dog(String name) {
            super(name);
        }
        
        @Override
        public void makeSound() {
            System.out.println(name + " barks: Woof! Woof!");
        }
    }
    
    // Child class 2
    static class Cat extends Animal {
        public Cat(String name) {
            super(name);
        }
        
        @Override
        public void makeSound() {
            System.out.println(name + " meows: Meow! Meow!");
        }
    }
    
    // Child class 3
    static class Bird extends Animal {
        public Bird(String name) {
            super(name);
        }
        
        @Override
        public void makeSound() {
            System.out.println(name + " tweets: Tweet! Tweet!");
        }
    }
    
    public static void main(String[] args) {
        // POLYMORPHISM: Same reference type (Animal), different object types
        Animal animal1 = new Dog("Buddy");      // Animal reference, Dog object
        Animal animal2 = new Cat("Whiskers");   // Animal reference, Cat object
        Animal animal3 = new Bird("Tweety");    // Animal reference, Bird object
        
        // Same method call, different behaviors (RUNTIME POLYMORPHISM)
        animal1.makeSound();  // Calls Dog's makeSound() → "Woof! Woof!"
        animal2.makeSound();  // Calls Cat's makeSound() → "Meow! Meow!"
        animal3.makeSound();  // Calls Bird's makeSound() → "Tweet! Tweet!"
        
        System.out.println("\n--- Using Array ---");
        // Can store different types in same array
        Animal[] animals = {
            new Dog("Max"),
            new Cat("Fluffy"),
            new Bird("Polly")
        };
        
        // Polymorphism in action - same loop, different behaviors
        for (Animal animal : animals) {
            animal.makeSound();  // Each calls its own implementation!
        }
        
        // Method overloading example (COMPILE-TIME POLYMORPHISM)
        System.out.println("\n--- Method Overloading ---");
        Calculator calc = new Calculator();
        System.out.println(calc.add(5, 3));        // Calls add(int, int)
        System.out.println(calc.add(5.5, 3.2));    // Calls add(double, double)
        System.out.println(calc.add("Hello", "World")); // Calls add(String, String)
    }
    
    // Example of method overloading (compile-time polymorphism)
    static class Calculator {
        // Same method name, different parameters
        public int add(int a, int b) {
            System.out.print("Adding integers: ");
            return a + b;
        }
        
        public double add(double a, double b) {
            System.out.print("Adding doubles: ");
            return a + b;
        }
        
        public String add(String a, String b) {
            System.out.print("Concatenating strings: ");
            return a + " " + b;
        }
    }
}

/**
 * KEY TAKEAWAYS:
 * 
 * 1. Runtime Polymorphism: Same reference, different object types
 * 2. Method Overriding: Child classes provide their own implementation
 * 3. Method Overloading: Same name, different parameters (compile-time)
 * 4. Flexibility: Code works with base type, actual behavior at runtime
 */

