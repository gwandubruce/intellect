package com.intellect.designpatterns.creational.abstractfactory;

/**
 * BAD EXAMPLE: Not Using Abstract Factory
 * 
 * Problem: Creating furniture pieces directly leads to mismatched sets
 * 
 * Anti-patterns demonstrated:
 * - Direct instantiation of concrete classes
 * - No guarantee of family consistency
 * - Client knows about all concrete classes
 * - Easy to create mismatched sets (modern sofa + vintage table)
 */
public class BadExample {
    
    // Same interfaces as good example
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
    
    // Concrete implementations
    static class ModernSofa implements Sofa {
        @Override
        public void sit() {
            System.out.println("Sitting on modern sofa");
        }
        
        @Override
        public String getStyle() {
            return "Modern";
        }
    }
    
    static class VintageTable implements Table {
        @Override
        public void place() {
            System.out.println("Placing on vintage table");
        }
        
        @Override
        public String getStyle() {
            return "Vintage";
        }
    }
    
    static class ModernChair implements Chair {
        @Override
        public void sit() {
            System.out.println("Sitting on modern chair");
        }
        
        @Override
        public String getStyle() {
            return "Modern";
        }
    }
    
    // ❌ BAD: Client creates objects directly
    // No factory to ensure matching sets
    static class LivingRoom {
        private Sofa sofa;
        private Table table;
        private Chair chair;
        
        // ❌ PROBLEM: Client must know all concrete classes
        // ❌ PROBLEM: Easy to create mismatched sets
        public LivingRoom() {
            // Oops! Mixed styles - modern sofa with vintage table
            this.sofa = new ModernSofa();      // Modern
            this.table = new VintageTable();   // Vintage - MISMATCH!
            this.chair = new ModernChair();    // Modern
        }
        
        // ❌ PROBLEM: No way to ensure consistency
        public void setSofa(Sofa sofa) {
            this.sofa = sofa;  // Could be any style!
        }
        
        public void display() {
            System.out.println("Living Room Set:");
            System.out.println("  Sofa: " + sofa.getStyle());
            System.out.println("  Table: " + table.getStyle());
            System.out.println("  Chair: " + chair.getStyle());
            
            // Check for mismatches
            if (!sofa.getStyle().equals(table.getStyle()) || 
                !table.getStyle().equals(chair.getStyle())) {
                System.out.println("❌ MISMATCHED SET! Pieces don't match!");
            }
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Bad Example: Direct Instantiation ===");
        LivingRoom room = new LivingRoom();
        room.display();
        
        // ❌ PROBLEM: Easy to create mismatched sets
        System.out.println("\n=== Another Mismatched Set ===");
        LivingRoom room2 = new LivingRoom();
        room2.setSofa(new ModernSofa());
        // Table and chair are still mismatched from constructor
        room2.display();
        
        // ❌ PROBLEMS:
        // 1. No guarantee of family consistency
        // 2. Client must know all concrete classes
        // 3. Easy to create mismatched sets
        // 4. Hard to switch entire families
        // 5. Violates Dependency Inversion Principle
    }
}

/**
 * WHY THIS IS BAD:
 * 
 * 1. No Family Consistency: Nothing prevents mismatched sets
 * 2. Tight Coupling: Client depends on concrete classes
 * 3. Hard to Switch: Changing entire family requires changing multiple lines
 * 4. Error-Prone: Easy to accidentally mix styles
 * 5. Violates Open/Closed: Adding new families requires changing client code
 */

