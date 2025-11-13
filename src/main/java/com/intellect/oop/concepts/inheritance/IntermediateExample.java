package com.intellect.oop.concepts.inheritance;

import java.util.ArrayList;
import java.util.List;

/**
 * INTERMEDIATE EXAMPLE: Multi-level Inheritance and Abstract Classes
 * 
 * This demonstrates:
 * - Multi-level inheritance (Grandparent → Parent → Child)
 * - Abstract classes and methods
 * - Protected access modifier
 * - Constructor chaining
 * - Method overriding with super
 * 
 * Analogy: Vehicle → Car → SportsCar (increasing specialization)
 */
public class IntermediateExample {
    
    // GRANDPARENT: Abstract base class
    // Abstract = Cannot be instantiated, meant to be extended
    abstract static class Vehicle {
        protected String brand;
        protected String model;
        protected int year;
        protected double speed;  // km/h
        
        public Vehicle(String brand, String model, int year) {
            this.brand = brand;
            this.model = model;
            this.year = year;
            this.speed = 0;
        }
        
        // Concrete methods (have implementation)
        public void start() {
            System.out.println(brand + " " + model + " is starting...");
        }
        
        public void stop() {
            speed = 0;
            System.out.println(brand + " " + model + " has stopped.");
        }
        
        public void accelerate(double increment) {
            speed += increment;
            System.out.println(brand + " " + model + " accelerated to " + speed + " km/h");
        }
        
        // Abstract method (must be implemented by child classes)
        public abstract void honk();
        
        // Abstract method for displaying vehicle-specific info
        public abstract String getVehicleInfo();
        
        // Getter methods
        public String getBrand() { return brand; }
        public String getModel() { return model; }
        public int getYear() { return year; }
        public double getSpeed() { return speed; }
    }
    
    // PARENT: Concrete class extending Vehicle
    static class Car extends Vehicle {
        protected int numberOfDoors;
        protected String fuelType;
        
        public Car(String brand, String model, int year, int numberOfDoors, String fuelType) {
            super(brand, model, year);  // Call parent constructor
            this.numberOfDoors = numberOfDoors;
            this.fuelType = fuelType;
        }
        
        // Implement abstract method from Vehicle
        @Override
        public void honk() {
            System.out.println(brand + " " + model + " honks: Beep! Beep!");
        }
        
        // Car-specific method
        public void openTrunk() {
            System.out.println(brand + " " + model + " trunk is opening...");
        }
        
        // Override to include car-specific info
        @Override
        public String getVehicleInfo() {
            return String.format("%s %s (%d) - %d doors, %s fuel, Speed: %.1f km/h",
                brand, model, year, numberOfDoors, fuelType, speed);
        }
    }
    
    // CHILD: SportsCar extends Car (multi-level inheritance)
    static class SportsCar extends Car {
        private boolean turboEnabled;
        private double maxSpeed;
        
        public SportsCar(String brand, String model, int year, int numberOfDoors, 
                        String fuelType, double maxSpeed) {
            super(brand, model, year, numberOfDoors, fuelType);  // Call Car constructor
            this.maxSpeed = maxSpeed;
            this.turboEnabled = false;
        }
        
        // SportsCar-specific method
        public void enableTurbo() {
            turboEnabled = true;
            System.out.println(brand + " " + model + " turbo enabled! Maximum power!");
        }
        
        public void disableTurbo() {
            turboEnabled = false;
            System.out.println(brand + " " + model + " turbo disabled.");
        }
        
        // Override accelerate to include turbo boost
        @Override
        public void accelerate(double increment) {
            double boost = turboEnabled ? increment * 1.5 : increment;
            super.accelerate(boost);  // Call parent method with boost
            if (speed > maxSpeed) {
                speed = maxSpeed;
                System.out.println("Maximum speed reached: " + maxSpeed + " km/h");
            }
        }
        
        // Override honk (sports cars have different sound)
        @Override
        public void honk() {
            System.out.println(brand + " " + model + " honks: VROOM! VROOM!");
        }
        
        // Override to include sports car info
        @Override
        public String getVehicleInfo() {
            return super.getVehicleInfo() + 
                   String.format(" | Max Speed: %.1f km/h | Turbo: %s",
                       maxSpeed, turboEnabled ? "ON" : "OFF");
        }
    }
    
    // Another child of Vehicle
    static class Motorcycle extends Vehicle {
        private int engineCC;
        private boolean hasSidecar;
        
        public Motorcycle(String brand, String model, int year, int engineCC, boolean hasSidecar) {
            super(brand, model, year);
            this.engineCC = engineCC;
            this.hasSidecar = hasSidecar;
        }
        
        @Override
        public void honk() {
            System.out.println(brand + " " + model + " honks: Beep!");
        }
        
        public void wheelie() {
            System.out.println(brand + " " + model + " is doing a wheelie!");
        }
        
        @Override
        public String getVehicleInfo() {
            return String.format("%s %s (%d) - %d CC engine, Sidecar: %s, Speed: %.1f km/h",
                brand, model, year, engineCC, hasSidecar ? "Yes" : "No", speed);
        }
    }
    
    public static void main(String[] args) {
        // Cannot instantiate abstract class
        // Vehicle vehicle = new Vehicle(...);  // ❌ Compilation error!
        
        // Create a Car (parent class)
        Car sedan = new Car("Toyota", "Camry", 2023, 4, "Gasoline");
        System.out.println("=== Car ===");
        sedan.start();
        sedan.accelerate(50);
        sedan.honk();
        sedan.openTrunk();
        System.out.println(sedan.getVehicleInfo());
        sedan.stop();
        
        System.out.println("\n=== Sports Car (Multi-level inheritance) ===");
        SportsCar ferrari = new SportsCar("Ferrari", "488", 2023, 2, "Gasoline", 330);
        ferrari.start();
        ferrari.accelerate(100);
        ferrari.enableTurbo();
        ferrari.accelerate(50);  // Turbo boost applied!
        ferrari.honk();  // Sports car honk
        System.out.println(ferrari.getVehicleInfo());
        ferrari.stop();
        
        System.out.println("\n=== Motorcycle ===");
        Motorcycle harley = new Motorcycle("Harley-Davidson", "Sportster", 2023, 1200, false);
        harley.start();
        harley.accelerate(80);
        harley.honk();
        harley.wheelie();
        System.out.println(harley.getVehicleInfo());
        harley.stop();
        
        // Polymorphism: Treat all as Vehicles
        System.out.println("\n=== Polymorphism ===");
        List<Vehicle> vehicles = new ArrayList<>();
        vehicles.add(sedan);
        vehicles.add(ferrari);
        vehicles.add(harley);
        
        for (Vehicle vehicle : vehicles) {
            System.out.println("\n" + vehicle.getBrand() + " " + vehicle.getModel());
            vehicle.start();
            vehicle.honk();  // Each calls its own implementation
            vehicle.accelerate(30);
        }
    }
}

/**
 * KEY CONCEPTS DEMONSTRATED:
 * 
 * 1. Abstract Class: Vehicle cannot be instantiated
 * 2. Abstract Method: honk() must be implemented by children
 * 3. Multi-level Inheritance: SportsCar → Car → Vehicle
 * 4. Constructor Chaining: super() calls parent constructor
 * 5. Method Overriding: Each class provides its own honk() implementation
 * 6. Protected Fields: Accessible to child classes
 * 7. Polymorphism: Treat different types as Vehicle
 */

