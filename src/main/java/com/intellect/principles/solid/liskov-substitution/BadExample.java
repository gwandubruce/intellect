package com.intellect.principles.solid.liskov.substitution;

/**
 * BAD EXAMPLE: Violating Liskov Substitution Principle
 * 
 * Story: Square extends Rectangle but breaks the contract
 * - Rectangle allows independent width/height
 * - Square enforces width == height
 * - Can't substitute Square for Rectangle without breaking code
 */
public class BadExample {
    
    // ❌ BAD: Rectangle class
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
    
    // ❌ BAD: Square extends Rectangle but violates LSP
    static class Square extends Rectangle {
        public Square(int side) {
            super(side, side);
        }
        
        // ❌ PROBLEM: This breaks the contract!
        // Rectangle users expect independent width/height
        @Override
        public void setWidth(int width) {
            this.width = width;
            this.height = width;  // Enforces square property
        }
        
        @Override
        public void setHeight(int height) {
            this.width = height;
            this.height = height;  // Enforces square property
        }
    }
    
    // ❌ PROBLEM: This function expects Rectangle behavior
    // But breaks when given Square!
    static void testRectangle(Rectangle rect) {
        rect.setWidth(5);
        rect.setHeight(4);
        
        // Expects area = 5 * 4 = 20
        // But if rect is Square, area = 4 * 4 = 16 (wrong!)
        int expectedArea = 20;
        int actualArea = rect.getArea();
        
        if (actualArea != expectedArea) {
            System.out.println("❌ LSP Violation! Expected: " + expectedArea + ", Got: " + actualArea);
        }
    }
    
    public static void main(String[] args) {
        Rectangle rectangle = new Rectangle(5, 4);
        testRectangle(rectangle);  // Works fine
        
        // ❌ PROBLEM: Square can't substitute for Rectangle!
        Rectangle square = new Square(5);
        testRectangle(square);  // Breaks! Violates LSP
        
        System.out.println("\n❌ LSP Violation:");
        System.out.println("Square cannot substitute Rectangle");
        System.out.println("Breaks the contract of Rectangle");
    }
}

/**
 * PROBLEM:
 * Square extends Rectangle but violates substitutability
 * Can't use Square where Rectangle is expected
 */

