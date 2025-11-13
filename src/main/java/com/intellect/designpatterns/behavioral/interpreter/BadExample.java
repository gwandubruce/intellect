package com.intellect.designpatterns.behavioral.interpreter;

/**
 * BAD EXAMPLE: Hard-coded Expression Evaluation
 * 
 * Problem: Hard-coded evaluation logic, not extensible
 * 
 * Anti-patterns demonstrated:
 * - Hard-coded parsing logic
 * - Not extensible
 * - Violates Open/Closed Principle
 * - No grammar representation
 */
public class BadExample {
    
    // ❌ BAD: Hard-coded expression evaluator
    static class ExpressionEvaluator {
        // ❌ PROBLEM: Hard-coded parsing and evaluation
        public int evaluate(String expression) {
            // ❌ PROBLEM: Simple string parsing, not extensible
            if (expression.contains("+")) {
                String[] parts = expression.split("\\+");
                return Integer.parseInt(parts[0].trim()) + Integer.parseInt(parts[1].trim());
            } else if (expression.contains("-")) {
                String[] parts = expression.split("-");
                return Integer.parseInt(parts[0].trim()) - Integer.parseInt(parts[1].trim());
            } else if (expression.contains("*")) {
                String[] parts = expression.split("\\*");
                return Integer.parseInt(parts[0].trim()) * Integer.parseInt(parts[1].trim());
            }
            // ❌ PROBLEM: What about division? Parentheses? Complex expressions?
            throw new IllegalArgumentException("Unsupported expression: " + expression);
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Bad Example: Hard-coded Evaluator ===");
        
        ExpressionEvaluator evaluator = new ExpressionEvaluator();
        
        System.out.println("3 + 5 = " + evaluator.evaluate("3 + 5"));
        System.out.println("10 - 2 = " + evaluator.evaluate("10 - 2"));
        System.out.println("4 * 3 = " + evaluator.evaluate("4 * 3"));
        
        // ❌ PROBLEM: Can't handle complex expressions
        // System.out.println("(3 + 5) * 2 = " + evaluator.evaluate("(3 + 5) * 2"));
        // ❌ PROBLEM: Can't add new operations without modifying code
        
        // ❌ PROBLEMS:
        // 1. Not extensible - can't add new operations easily
        // 2. Hard-coded logic - parsing logic mixed with evaluation
        // 3. Violates Open/Closed - must modify to add features
        // 4. No grammar representation - can't represent complex expressions
        // 5. Error-prone - string parsing is fragile
    }
}

/**
 * WHY THIS IS BAD:
 * 
 * 1. Not Extensible: Can't add new operations easily
 * 2. Hard-coded Logic: Parsing logic mixed with evaluation
 * 3. Violates Open/Closed: Must modify to add features
 * 4. No Grammar Representation: Can't represent complex expressions
 * 5. Error-Prone: String parsing is fragile
 * 
 * SOLUTION: Use Interpreter Pattern to represent grammar as classes!
 */

