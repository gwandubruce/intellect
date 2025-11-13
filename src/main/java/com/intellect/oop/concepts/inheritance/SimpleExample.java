package com.intellect.oop.concepts.inheritance;

/**
 * SIMPLE EXAMPLE: Inheritance Basics
 * 
 * This demonstrates the fundamental concept of inheritance:
 * - Parent class (Animal)
 * - Child class (Dog) that extends Animal
 * - Inherited fields and methods
 * - Method overriding
 * 
 * Analogy: Dog IS-A Animal - inherits traits from Animal
 */
public class SimpleExample {
    
    // PARENT CLASS (Superclass)
    // Think of this as the "Animal" category
    static class Animal {
        // Fields that all animals have
        protected String name;  // protected = accessible to child classes
        protected int age;
        
        // Constructor
        public Animal(String name, int age) {
            this.name = name;
            this.age = age;
        }
        
        // Methods that all animals can do
        public void eat() {
            System.out.println(name + " is eating.");
        }
        
        public void sleep() {
            System.out.println(name + " is sleeping.");
        }
        
        // Method that can be overridden
        public void makeSound() {
            System.out.println(name + " makes a sound.");
        }
        
        // Method to display animal info
        public void displayInfo() {
            System.out.println("Animal: " + name + ", Age: " + age);
        }
    }
    
    // CHILD CLASS (Subclass)
    // Dog IS-A Animal - inherits everything from Animal
    static class Dog extends Animal {
        // Additional field specific to Dog
        private String breed;
        
        // Constructor - must call parent constructor using super()
        public Dog(String name, int age, String breed) {
            super(name, age);  // Call parent constructor
            this.breed = breed;
        }
        
        // Additional method specific to Dog
        public void bark() {
            System.out.println(name + " barks: Woof! Woof!");
        }
        
        // METHOD OVERRIDING - Dog provides its own implementation
        @Override
        public void makeSound() {
            bark();  // Dogs make sound by barking
        }
        
        // Override displayInfo to include breed
        @Override
        public void displayInfo() {
            super.displayInfo();  // Call parent method first
            System.out.println("Breed: " + breed);
        }
    }
    
    // Another child class
    static class Cat extends Animal {
        private String color;
        
        public Cat(String name, int age, String color) {
            super(name, age);
            this.color = color;
        }
        
        public void meow() {
            System.out.println(name + " meows: Meow! Meow!");
        }
        
        @Override
        public void makeSound() {
            meow();  // Cats make sound by meowing
        }
        
        @Override
        public void displayInfo() {
            super.displayInfo();
            System.out.println("Color: " + color);
        }
    }
    
    public static void main(String[] args) {
        // Create a Dog (child class)
        Dog myDog = new Dog("Buddy", 3, "Golden Retriever");
        
        // ✅ Dog can use inherited methods from Animal
        myDog.eat();        // Inherited from Animal
        myDog.sleep();      // Inherited from Animal
        myDog.bark();       // Dog-specific method
        
        // ✅ Method overriding in action
        myDog.makeSound();  // Calls Dog's overridden version (bark)
        
        // ✅ Display info (overridden to include breed)
        myDog.displayInfo();
        
        System.out.println("\n---\n");
        
        // Create a Cat (another child class)
        Cat myCat = new Cat("Whiskers", 2, "Orange");
        
        // ✅ Cat also inherits from Animal
        myCat.eat();        // Inherited from Animal
        myCat.sleep();      // Inherited from Animal
        myCat.meow();       // Cat-specific method
        
        // ✅ Method overriding - Cat's version
        myCat.makeSound();  // Calls Cat's overridden version (meow)
        
        myCat.displayInfo();
        
        System.out.println("\n---\n");
        
        // ✅ Polymorphism: Treat Dog as Animal
        Animal animal = new Dog("Max", 5, "German Shepherd");
        animal.eat();       // Works - inherited method
        animal.makeSound(); // Calls Dog's overridden method (polymorphism!)
        // animal.bark();   // ❌ Won't compile - Animal doesn't have bark()
        
        // ✅ Access inherited fields
        System.out.println("Dog's name: " + myDog.name);  // protected field accessible
        System.out.println("Dog's age: " + myDog.age);
    }
}

/**
 * KEY TAKEAWAYS:
 * 
 * 1. Dog extends Animal = Dog IS-A Animal
 * 2. Dog inherits name, age, eat(), sleep() from Animal
 * 3. Dog adds its own: breed field and bark() method
 * 4. Dog overrides makeSound() with its own implementation
 * 5. super() calls parent constructor
 * 6. super.method() calls parent method
 * 7. @Override annotation indicates method overriding
 */

