package com.intellect.designpatterns.behavioral.interpreter;

import java.util.*;

/**
 * INTERMEDIATE EXAMPLE: Interpreter Pattern with Expression Parser
 * 
 * Real-world scenario: SQL WHERE clause parser
 * - Parse and evaluate SQL conditions
 * - Support AND, OR, NOT operators
 * - Support comparison operators (=, >, <, >=, <=)
 * - Expression tree evaluation
 * 
 * This demonstrates interpreter in a production scenario
 */
public class IntermediateExample {
    
    // Expression interface
    interface Expression {
        boolean interpret(Map<String, Object> context);
    }
    
    // Terminal expression - Variable
    static class VariableExpression implements Expression {
        private String variable;
        
        public VariableExpression(String variable) {
            this.variable = variable;
        }
        
        @Override
        public boolean interpret(Map<String, Object> context) {
            return context.containsKey(variable) && (Boolean) context.get(variable);
        }
    }
    
    // Terminal expression - Comparison
    static class ComparisonExpression implements Expression {
        private String variable;
        private String operator;
        private Object value;
        
        public ComparisonExpression(String variable, String operator, Object value) {
            this.variable = variable;
            this.operator = operator;
            this.value = value;
        }
        
        @Override
        public boolean interpret(Map<String, Object> context) {
            Object contextValue = context.get(variable);
            if (contextValue == null) {
                return false;
            }
            
            return switch (operator) {
                case "=" -> contextValue.equals(value);
                case ">" -> ((Comparable) contextValue).compareTo(value) > 0;
                case "<" -> ((Comparable) contextValue).compareTo(value) < 0;
                case ">=" -> ((Comparable) contextValue).compareTo(value) >= 0;
                case "<=" -> ((Comparable) contextValue).compareTo(value) <= 0;
                default -> false;
            };
        }
    }
    
    // Non-terminal expression - AND
    static class AndExpression implements Expression {
        private Expression left;
        private Expression right;
        
        public AndExpression(Expression left, Expression right) {
            this.left = left;
            this.right = right;
        }
        
        @Override
        public boolean interpret(Map<String, Object> context) {
            return left.interpret(context) && right.interpret(context);
        }
    }
    
    // Non-terminal expression - OR
    static class OrExpression implements Expression {
        private Expression left;
        private Expression right;
        
        public OrExpression(Expression left, Expression right) {
            this.left = left;
            this.right = right;
        }
        
        @Override
        public boolean interpret(Map<String, Object> context) {
            return left.interpret(context) || right.interpret(context);
        }
    }
    
    // Non-terminal expression - NOT
    static class NotExpression implements Expression {
        private Expression expression;
        
        public NotExpression(Expression expression) {
            this.expression = expression;
        }
        
        @Override
        public boolean interpret(Map<String, Object> context) {
            return !expression.interpret(context);
        }
    }
    
    // ✅ Expression builder (simplified parser)
    static class ExpressionBuilder {
        public static Expression build(String expression) {
            // Simplified parser - in real scenario, use proper parser
            if (expression.contains("AND")) {
                String[] parts = expression.split(" AND ");
                return new AndExpression(build(parts[0].trim()), build(parts[1].trim()));
            } else if (expression.contains("OR")) {
                String[] parts = expression.split(" OR ");
                return new OrExpression(build(parts[0].trim()), build(parts[1].trim()));
            } else if (expression.startsWith("NOT")) {
                return new NotExpression(build(expression.substring(3).trim()));
            } else if (expression.contains(">=")) {
                String[] parts = expression.split(">=");
                return new ComparisonExpression(parts[0].trim(), ">=", Integer.parseInt(parts[1].trim()));
            } else if (expression.contains("<=")) {
                String[] parts = expression.split("<=");
                return new ComparisonExpression(parts[0].trim(), "<=", Integer.parseInt(parts[1].trim()));
            } else if (expression.contains(">")) {
                String[] parts = expression.split(">");
                return new ComparisonExpression(parts[0].trim(), ">", Integer.parseInt(parts[1].trim()));
            } else if (expression.contains("<")) {
                String[] parts = expression.split("<");
                return new ComparisonExpression(parts[0].trim(), "<", Integer.parseInt(parts[1].trim()));
            } else if (expression.contains("=")) {
                String[] parts = expression.split("=");
                return new ComparisonExpression(parts[0].trim(), "=", parts[1].trim());
            }
            return new VariableExpression(expression);
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Intermediate Interpreter: SQL Condition Parser ===");
        
        // Build expression tree
        Expression expr = ExpressionBuilder.build("age >= 18 AND status = active");
        
        // Evaluate with context
        Map<String, Object> context1 = Map.of("age", 20, "status", "active");
        System.out.println("Context 1: " + expr.interpret(context1));
        
        Map<String, Object> context2 = Map.of("age", 15, "status", "active");
        System.out.println("Context 2: " + expr.interpret(context2));
        
        // ✅ Benefits:
        // 1. Expression tree - represents grammar
        // 2. Recursive evaluation
        // 3. Easy to extend - add new operators
        // 4. Grammar as classes
    }
}

