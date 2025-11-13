package com.intellect.designpatterns.creational.abstractfactory;

/**
 * SIMPLE EXAMPLE: Abstract Factory Pattern
 * 
 * Story: Furniture Showroom - You want a "Modern Living Room Set"
 * The showroom creates matching furniture: modern sofa, modern table, modern chair
 * All pieces work together in the same style
 * 
 * This demonstrates creating families of related objects
 */
public class SimpleExample {
    
    // ========== PRODUCT INTERFACES ==========
    // These define what products we need in a set
    
    interface Sofa {
        void sit();
        String getStyle();
    }
    
    interface Table {
        void place();
        String getStyle();
    }
    
    interface Chair {
        void sit();
        String getStyle();
    }
    
    // ========== MODERN FURNITURE FAMILY ==========
    // All modern pieces match each other
    
    static class ModernSofa implements Sofa {
        @Override
        public void sit() {
            System.out.println("Sitting on sleek modern sofa");
        }
        
        @Override
        public String getStyle() {
            return "Modern";
        }
    }
    
    static class ModernTable implements Table {
        @Override
        public void place() {
            System.out.println("Placing items on minimalist modern table");
        }
        
        @Override
        public String getStyle() {
            return "Modern";
        }
    }
    
    static class ModernChair implements Chair {
        @Override
        public void sit() {
            System.out.println("Sitting on ergonomic modern chair");
        }
        
        @Override
        public String getStyle() {
            return "Modern";
        }
    }
    
    // ========== VINTAGE FURNITURE FAMILY ==========
    // All vintage pieces match each other
    
    static class VintageSofa implements Sofa {
        @Override
        public void sit() {
            System.out.println("Sitting on classic vintage sofa");
        }
        
        @Override
        public String getStyle() {
            return "Vintage";
        }
    }
    
    static class VintageTable implements Table {
        @Override
        public void place() {
            System.out.println("Placing items on ornate vintage table");
        }
        
        @Override
        public String getStyle() {
            return "Vintage";
        }
    }
    
    static class VintageChair implements Chair {
        @Override
        public void sit() {
            System.out.println("Sitting on elegant vintage chair");
        }
        
        @Override
        public String getStyle() {
            return "Vintage";
        }
    }
    
    // ========== ABSTRACT FACTORY INTERFACE ==========
    // Defines methods to create families of related objects
    
    interface FurnitureFactory {
        Sofa createSofa();
        Table createTable();
        Chair createChair();
    }
    
    // ========== CONCRETE FACTORIES ==========
    // Each factory creates a complete matching set
    
    static class ModernFurnitureFactory implements FurnitureFactory {
        @Override
        public Sofa createSofa() {
            return new ModernSofa();
        }
        
        @Override
        public Table createTable() {
            return new ModernTable();
        }
        
        @Override
        public Chair createChair() {
            return new ModernChair();
        }
    }
    
    static class VintageFurnitureFactory implements FurnitureFactory {
        @Override
        public Sofa createSofa() {
            return new VintageSofa();
        }
        
        @Override
        public Table createTable() {
            return new VintageTable();
        }
        
        @Override
        public Chair createChair() {
            return new VintageChair();
        }
    }
    
    // ========== CLIENT CODE ==========
    // Client uses abstract factory - doesn't know concrete classes
    
    static class LivingRoom {
        private Sofa sofa;
        private Table table;
        private Chair chair;
        
        public LivingRoom(FurnitureFactory factory) {
            // Factory creates matching set - all pieces work together
            this.sofa = factory.createSofa();
            this.table = factory.createTable();
            this.chair = factory.createChair();
        }
        
        public void display() {
            System.out.println("Living Room Set:");
            System.out.println("  Sofa: " + sofa.getStyle());
            System.out.println("  Table: " + table.getStyle());
            System.out.println("  Chair: " + chair.getStyle());
            System.out.println("All pieces match! ✓");
        }
    }
    
    public static void main(String[] args) {
        // Create modern living room - all pieces match
        System.out.println("=== Modern Living Room ===");
        FurnitureFactory modernFactory = new ModernFurnitureFactory();
        LivingRoom modernRoom = new LivingRoom(modernFactory);
        modernRoom.display();
        
        System.out.println("\n=== Vintage Living Room ===");
        // Create vintage living room - all pieces match
        FurnitureFactory vintageFactory = new VintageFurnitureFactory();
        LivingRoom vintageRoom = new LivingRoom(vintageFactory);
        vintageRoom.display();
        
        // ✅ Benefits:
        // 1. Ensures objects work together (same style)
        // 2. Easy to switch entire families (change factory)
        // 3. Client doesn't know concrete classes
        // 4. Adding new furniture families is easy
    }
}

/**
 * KEY BENEFITS:
 * 
 * 1. Family Consistency: All objects in a family work together
 * 2. Easy Family Switching: Change factory to get different family
 * 3. Decoupling: Client doesn't depend on concrete classes
 * 4. Extensibility: Add new families without changing client code
 * 
 * USE WHEN:
 * - You need families of related objects
 * - Objects must be compatible (same theme, same OS)
 * - You want to switch entire families at runtime
 */

