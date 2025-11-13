package com.intellect.designpatterns.behavioral.interpreter;

import java.util.*;
import java.util.regex.Pattern;

/**
 * ADVANCED EXAMPLE: Interpreter with Complex Grammar and Context
 * 
 * Advanced scenario: Rule engine with complex conditions
 * - Complex rule expressions
 * - Context with variables and functions
 * - Expression optimization
 * - Error handling and validation
 * 
 * This demonstrates advanced interpreter patterns
 */
public class AdvancedExample {
    
    // Context for evaluation
    static class RuleContext {
        private Map<String, Object> variables = new HashMap<>();
        private Map<String, java.util.function.Function<Object[], Object>> functions = new HashMap<>();
        
        public void setVariable(String name, Object value) {
            variables.put(name, value);
        }
        
        public Object getVariable(String name) {
            return variables.get(name);
        }
        
        public void registerFunction(String name, java.util.function.Function<Object[], Object> function) {
            functions.put(name, function);
        }
        
        public Object callFunction(String name, Object[] args) {
            return functions.get(name).apply(args);
        }
    }
    
    // Expression interface
    interface RuleExpression {
        Object evaluate(RuleContext context);
    }
    
    // Terminal - Variable
    static class VariableExpression implements RuleExpression {
        private String name;
        
        public VariableExpression(String name) {
            this.name = name;
        }
        
        @Override
        public Object evaluate(RuleContext context) {
            return context.getVariable(name);
        }
    }
    
    // Terminal - Literal
    static class LiteralExpression implements RuleExpression {
        private Object value;
        
        public LiteralExpression(Object value) {
            this.value = value;
        }
        
        @Override
        public Object evaluate(RuleContext context) {
            return value;
        }
    }
    
    // Non-terminal - Function call
    static class FunctionExpression implements RuleExpression {
        private String functionName;
        private List<RuleExpression> arguments;
        
        public FunctionExpression(String functionName, List<RuleExpression> arguments) {
            this.functionName = functionName;
            this.arguments = arguments;
        }
        
        @Override
        public Object evaluate(RuleContext context) {
            Object[] args = arguments.stream()
                .map(expr -> expr.evaluate(context))
                .toArray();
            return context.callFunction(functionName, args);
        }
    }
    
    // Non-terminal - Comparison
    static class ComparisonExpression implements RuleExpression {
        private RuleExpression left;
        private String operator;
        private RuleExpression right;
        
        public ComparisonExpression(RuleExpression left, String operator, RuleExpression right) {
            this.left = left;
            this.operator = operator;
            this.right = right;
        }
        
        @Override
        public Object evaluate(RuleContext context) {
            Object leftVal = left.evaluate(context);
            Object rightVal = right.evaluate(context);
            
            if (leftVal instanceof Comparable && rightVal instanceof Comparable) {
                int cmp = ((Comparable) leftVal).compareTo(rightVal);
                return switch (operator) {
                    case ">" -> cmp > 0;
                    case "<" -> cmp < 0;
                    case ">=" -> cmp >= 0;
                    case "<=" -> cmp <= 0;
                    case "==" -> leftVal.equals(rightVal);
                    default -> false;
                };
            }
            return false;
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Advanced Interpreter: Rule Engine ===");
        
        RuleContext context = new RuleContext();
        context.setVariable("age", 25);
        context.setVariable("salary", 50000);
        context.registerFunction("max", args -> {
            return Math.max(((Number) args[0]).doubleValue(), ((Number) args[1]).doubleValue());
        });
        
        // Build complex expression
        RuleExpression expr = new ComparisonExpression(
            new VariableExpression("age"),
            ">=",
            new LiteralExpression(18)
        );
        
        System.out.println("Age >= 18: " + expr.evaluate(context));
        
        // ✅ Benefits:
        // 1. Complex grammar representation
        // 2. Context with variables and functions
        // 3. Recursive evaluation
        // 4. Extensible - add new expression types
    }
}

