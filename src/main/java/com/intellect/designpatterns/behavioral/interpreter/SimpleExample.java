package com.intellect.designpatterns.behavioral.interpreter;

/**
 * SIMPLE EXAMPLE: Interpreter Pattern
 * 
 * Story: Simple Math Expression Evaluator
 * Interprets expressions like "3 + 5" or "10 - 2"
 * Each expression is evaluated according to grammar rules
 * 
 * This demonstrates evaluating language expressions
 */
public class SimpleExample {
    
    // ========== EXPRESSION INTERFACE ==========
    interface Expression {
        int interpret();  // ✅ KEY: Interpret/evaluate expression
    }
    
    // ========== TERMINAL EXPRESSION ==========
    // Represents terminal symbols (numbers)
    
    static class Number implements Expression {
        private int value;
        
        public Number(int value) {
            this.value = value;
        }
        
        @Override
        public int interpret() {
            return value;  // ✅ Terminal: Just return the value
        }
    }
    
    // ========== NON-TERMINAL EXPRESSIONS ==========
    // Represents grammar rules (operations)
    
    static class Add implements Expression {
        private Expression left;
        private Expression right;
        
        public Add(Expression left, Expression right) {
            this.left = left;
            this.right = right;
        }
        
        @Override
        public int interpret() {
            // ✅ Non-terminal: Evaluate children and combine
            return left.interpret() + right.interpret();
        }
    }
    
    static class Subtract implements Expression {
        private Expression left;
        private Expression right;
        
        public Subtract(Expression left, Expression right) {
            this.left = left;
            this.right = right;
        }
        
        @Override
        public int interpret() {
            return left.interpret() - right.interpret();
        }
    }
    
    static class Multiply implements Expression {
        private Expression left;
        private Expression right;
        
        public Multiply(Expression left, Expression right) {
            this.left = left;
            this.right = right;
        }
        
        @Override
        public int interpret() {
            return left.interpret() * right.interpret();
        }
    }
    
    // ========== CLIENT CODE ==========
    // Builds expression tree and interprets
    
    public static void main(String[] args) {
        System.out.println("=== Interpreter Pattern: Math Expression Evaluator ===");
        
        // ✅ GOOD: Build expression tree
        // Expression: 3 + 5
        Expression expr1 = new Add(new Number(3), new Number(5));
        System.out.println("3 + 5 = " + expr1.interpret());
        
        // Expression: 10 - 2
        Expression expr2 = new Subtract(new Number(10), new Number(2));
        System.out.println("10 - 2 = " + expr2.interpret());
        
        // Expression: 4 * 3
        Expression expr3 = new Multiply(new Number(4), new Number(3));
        System.out.println("4 * 3 = " + expr3.interpret());
        
        // Expression: (3 + 5) * 2
        Expression expr4 = new Multiply(
            new Add(new Number(3), new Number(5)),
            new Number(2)
        );
        System.out.println("(3 + 5) * 2 = " + expr4.interpret());
        
        // ✅ Benefits:
        // 1. Represents grammar as classes
        // 2. Easy to add new operations
        // 3. Expression tree structure
        // 4. Recursive evaluation
    }
}

/**
 * KEY BENEFITS:
 * 
 * 1. Grammar as Classes: Grammar rules represented as classes
 * 2. Easy Extension: Add new operations easily
 * 3. Expression Tree: Natural tree structure
 * 4. Recursive Evaluation: Recursive interpretation
 * 
 * USE WHEN:
 * - Have a language to interpret
 * - Grammar is simple
 * - Efficiency is not critical
 * - Want to represent grammar as classes
 */

