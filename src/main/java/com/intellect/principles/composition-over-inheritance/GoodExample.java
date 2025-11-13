package com.intellect.principles.composition.over.inheritance;

/**
 * GOOD EXAMPLE: Composition over Inheritance
 * 
 * Story: Car HAS-A Engine (composition) is better than Car IS-A Engine (inheritance)
 * 
 * Use composition for flexibility
 */
public class GoodExample {
    
    // ✅ GOOD: Use composition
    interface Engine {
        void start();
    }
    
    static class GasEngine implements Engine {
        @Override
        public void start() {
            System.out.println("Gas engine started");
        }
    }
    
    static class ElectricEngine implements Engine {
        @Override
        public void start() {
            System.out.println("Electric engine started");
        }
    }
    
    // ✅ GOOD: Car HAS-A Engine (composition)
    static class Car {
        private Engine engine;  // Composition!
        
        public Car(Engine engine) {
            this.engine = engine;  // Can swap engines!
        }
        
        public void start() {
            engine.start();
        }
        
        // Can change engine at runtime
        public void setEngine(Engine engine) {
            this.engine = engine;
        }
    }
    
    public static void main(String[] args) {
        // ✅ Flexible - can use different engines
        Car gasCar = new Car(new GasEngine());
        gasCar.start();
        
        Car electricCar = new Car(new ElectricEngine());
        electricCar.start();
        
        // ✅ Can even swap engines at runtime!
        Car hybridCar = new Car(new GasEngine());
        hybridCar.start();
        hybridCar.setEngine(new ElectricEngine());
        hybridCar.start();
        
        System.out.println("\n✅ Composition Benefits:");
        System.out.println("1. More flexible");
        System.out.println("2. Can swap implementations");
        System.out.println("3. Avoids inheritance problems");
    }
}

