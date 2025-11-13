package com.intellect.designpatterns.behavioral.state;

/**
 * BAD EXAMPLE: State Flags with If-Else Chains
 * 
 * Problem: Using flags and if-else chains for state management
 * 
 * Anti-patterns demonstrated:
 * - State flags instead of state objects
 * - Large if-else chains
 * - Hard to maintain
 * - Violates Open/Closed Principle
 */
public class BadExample {
    
    // ❌ BAD: Using flags for state
    static class VendingMachine {
        // ❌ PROBLEM: State represented as flags
        private boolean hasCoin = false;
        private boolean productSelected = false;
        private boolean isDispensing = false;
        
        public void insertCoin() {
            // ❌ PROBLEM: Large if-else chain
            if (isDispensing) {
                System.out.println("Please wait, product is dispensing");
            } else if (hasCoin) {
                System.out.println("Coin already inserted");
            } else {
                System.out.println("Coin inserted");
                hasCoin = true;
            }
        }
        
        public void selectProduct() {
            // ❌ PROBLEM: More if-else chains
            if (isDispensing) {
                System.out.println("Please wait, product is dispensing");
            } else if (!hasCoin) {
                System.out.println("Please insert coin first");
            } else if (productSelected) {
                System.out.println("Product already selected");
            } else {
                System.out.println("Product selected");
                productSelected = true;
                isDispensing = true;
            }
        }
        
        public void dispense() {
            // ❌ PROBLEM: Even more if-else chains
            if (!hasCoin) {
                System.out.println("Please insert coin first");
            } else if (!productSelected) {
                System.out.println("Please select product first");
            } else if (!isDispensing) {
                System.out.println("Product not ready");
            } else {
                System.out.println("Product dispensed");
                hasCoin = false;
                productSelected = false;
                isDispensing = false;
            }
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Bad Example: State Flags ===");
        
        VendingMachine machine = new VendingMachine();
        
        machine.insertCoin();
        machine.selectProduct();
        machine.dispense();
        
        // ❌ PROBLEMS:
        // 1. State flags - hard to manage
        // 2. Large if-else chains - hard to read and maintain
        // 3. Hard to extend - adding new state requires modifying all methods
        // 4. Error-prone - easy to have invalid state combinations
        // 5. Violates Open/Closed - must modify to add states
    }
}

/**
 * WHY THIS IS BAD:
 * 
 * 1. State Flags: Hard to manage multiple flags
 * 2. Large If-Else Chains: Hard to read and maintain
 * 3. Hard to Extend: Adding new state requires modifying all methods
 * 4. Error-Prone: Easy to have invalid state combinations
 * 5. Violates Open/Closed: Must modify to add states
 * 
 * SOLUTION: Use State Pattern with state objects!
 */

