package com.intellect.designpatterns.behavioral.state;

/**
 * SIMPLE EXAMPLE: State Pattern
 * 
 * Story: Vending Machine - Different states, different behavior
 * Idle → HasMoney → Dispensing → Idle
 * Each state has different behavior
 * 
 * This demonstrates behavior changing with state
 */
public class SimpleExample {
    
    // ========== STATE INTERFACE ==========
    interface VendingMachineState {
        void insertCoin();
        void selectProduct();
        void dispense();
    }
    
    // ========== CONTEXT ==========
    static class VendingMachine {
        private VendingMachineState currentState;
        
        public VendingMachine() {
            this.currentState = new IdleState(this);
        }
        
        public void setState(VendingMachineState state) {
            this.currentState = state;
        }
        
        public void insertCoin() {
            currentState.insertCoin();
        }
        
        public void selectProduct() {
            currentState.selectProduct();
        }
        
        public void dispense() {
            currentState.dispense();
        }
    }
    
    // ========== CONCRETE STATES ==========
    static class IdleState implements VendingMachineState {
        private VendingMachine machine;
        
        public IdleState(VendingMachine machine) {
            this.machine = machine;
        }
        
        @Override
        public void insertCoin() {
            System.out.println("Coin inserted. State: Idle → HasMoney");
            machine.setState(new HasMoneyState(machine));
        }
        
        @Override
        public void selectProduct() {
            System.out.println("Please insert coin first");
        }
        
        @Override
        public void dispense() {
            System.out.println("Please insert coin and select product first");
        }
    }
    
    static class HasMoneyState implements VendingMachineState {
        private VendingMachine machine;
        
        public HasMoneyState(VendingMachine machine) {
            this.machine = machine;
        }
        
        @Override
        public void insertCoin() {
            System.out.println("Coin already inserted");
        }
        
        @Override
        public void selectProduct() {
            System.out.println("Product selected. State: HasMoney → Dispensing");
            machine.setState(new DispensingState(machine));
        }
        
        @Override
        public void dispense() {
            System.out.println("Please select product first");
        }
    }
    
    static class DispensingState implements VendingMachineState {
        private VendingMachine machine;
        
        public DispensingState(VendingMachine machine) {
            this.machine = machine;
        }
        
        @Override
        public void insertCoin() {
            System.out.println("Please wait, product is dispensing");
        }
        
        @Override
        public void selectProduct() {
            System.out.println("Please wait, product is dispensing");
        }
        
        @Override
        public void dispense() {
            System.out.println("Product dispensed. State: Dispensing → Idle");
            machine.setState(new IdleState(machine));
        }
    }
    
    // ========== CLIENT CODE ==========
    public static void main(String[] args) {
        System.out.println("=== State Pattern: Vending Machine ===");
        
        VendingMachine machine = new VendingMachine();
        
        // ✅ GOOD: Behavior changes with state
        machine.insertCoin();      // Idle → HasMoney
        machine.selectProduct();   // HasMoney → Dispensing
        machine.dispense();        // Dispensing → Idle
        
        System.out.println("\n--- Invalid Operations ---");
        machine.selectProduct();   // Can't select in Idle state
        
        // ✅ Benefits:
        // 1. Clear state transitions
        // 2. State-specific behavior
        // 3. No if-else chains
        // 4. Easy to add new states
    }
}

/**
 * KEY BENEFITS:
 * 
 * 1. Clear State Transitions: Well-defined state changes
 * 2. State-Specific Behavior: Each state has its own behavior
 * 3. No If-Else Chains: Replaced with polymorphism
 * 4. Easy to Extend: Add new states easily
 * 
 * USE WHEN:
 * - Object behavior depends on state
 * - Have many state-dependent conditionals
 * - State transitions are well-defined
 * - Want to avoid large if-else chains
 */

