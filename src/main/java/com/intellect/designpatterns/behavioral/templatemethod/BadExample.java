package com.intellect.designpatterns.behavioral.templatemethod;

/**
 * BAD EXAMPLE: Not Using Template Method Pattern
 * 
 * Problem: Code duplication, no algorithm structure
 */
public class BadExample {
    
    // ❌ BAD: Code duplication in each class
    static class CSVProcessor {
        public void process() {
            // ❌ PROBLEM: Duplicated code
            System.out.println("Reading data from source...");
            System.out.println("Processing CSV data...");
            System.out.println("Saving processed data...");
        }
    }
    
    static class XMLProcessor {
        public void process() {
            // ❌ PROBLEM: Same code duplicated!
            System.out.println("Reading data from source...");
            System.out.println("Processing XML data...");
            System.out.println("Saving processed data...");
        }
    }
    
    static class JSONProcessor {
        public void process() {
            // ❌ PROBLEM: Code duplicated again!
            System.out.println("Reading data from source...");
            System.out.println("Processing JSON data...");
            System.out.println("Saving processed data...");
        }
    }
    
    public static void main(String[] args) {
        System.out.println("❌ Problems without Template Method:");
        System.out.println("1. Code duplication");
        System.out.println("2. No algorithm structure");
        System.out.println("3. Hard to maintain");
        System.out.println("4. Violates DRY principle");
    }
}

/**
 * SOLUTION:
 * Use Template Method - define algorithm structure in base class
 * Subclasses only implement variable steps
 */

