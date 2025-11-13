package com.intellect.designpatterns.behavioral.visitor;

import java.util.*;

/**
 * ADVANCED EXAMPLE: Visitor with Double Dispatch and Accumulation
 * 
 * Advanced scenario: AST (Abstract Syntax Tree) processing
 * - Complex tree structure (expressions, statements)
 * - Multiple operations (evaluate, optimize, generate code)
 * - Visitor with accumulation
 * - Composite visitor pattern
 * 
 * This demonstrates advanced visitor patterns
 */
public class AdvancedExample {
    
    // Element interface
    interface ASTNode {
        void accept(ASTVisitor visitor);
    }
    
    // Visitor interface
    interface ASTVisitor {
        void visit(NumberNode node);
        void visit(AddNode node);
        void visit(MultiplyNode node);
        void visit(VariableNode node);
    }
    
    // Concrete nodes
    static class NumberNode implements ASTNode {
        private int value;
        
        public NumberNode(int value) {
            this.value = value;
        }
        
        @Override
        public void accept(ASTVisitor visitor) {
            visitor.visit(this);
        }
        
        public int getValue() { return value; }
    }
    
    static class AddNode implements ASTNode {
        private ASTNode left;
        private ASTNode right;
        
        public AddNode(ASTNode left, ASTNode right) {
            this.left = left;
            this.right = right;
        }
        
        @Override
        public void accept(ASTVisitor visitor) {
            visitor.visit(this);
        }
        
        public ASTNode getLeft() { return left; }
        public ASTNode getRight() { return right; }
    }
    
    static class MultiplyNode implements ASTNode {
        private ASTNode left;
        private ASTNode right;
        
        public MultiplyNode(ASTNode left, ASTNode right) {
            this.left = left;
            this.right = right;
        }
        
        @Override
        public void accept(ASTVisitor visitor) {
            visitor.visit(this);
        }
        
        public ASTNode getLeft() { return left; }
        public ASTNode getRight() { return right; }
    }
    
    static class VariableNode implements ASTNode {
        private String name;
        
        public VariableNode(String name) {
            this.name = name;
        }
        
        @Override
        public void accept(ASTVisitor visitor) {
            visitor.visit(this);
        }
        
        public String getName() { return name; }
    }
    
    // ✅ Evaluator visitor with accumulation
    static class Evaluator implements ASTVisitor {
        private Map<String, Integer> variables = new HashMap<>();
        private Stack<Integer> stack = new Stack<>();
        
        public void setVariable(String name, int value) {
            variables.put(name, value);
        }
        
        @Override
        public void visit(NumberNode node) {
            stack.push(node.getValue());
        }
        
        @Override
        public void visit(AddNode node) {
            node.getLeft().accept(this);
            node.getRight().accept(this);
            int right = stack.pop();
            int left = stack.pop();
            stack.push(left + right);
        }
        
        @Override
        public void visit(MultiplyNode node) {
            node.getLeft().accept(this);
            node.getRight().accept(this);
            int right = stack.pop();
            int left = stack.pop();
            stack.push(left * right);
        }
        
        @Override
        public void visit(VariableNode node) {
            Integer value = variables.get(node.getName());
            if (value == null) {
                throw new IllegalArgumentException("Variable not found: " + node.getName());
            }
            stack.push(value);
        }
        
        public int getResult() {
            return stack.pop();
        }
    }
    
    // ✅ Code generator visitor
    static class CodeGenerator implements ASTVisitor {
        private StringBuilder code = new StringBuilder();
        
        @Override
        public void visit(NumberNode node) {
            code.append(node.getValue());
        }
        
        @Override
        public void visit(AddNode node) {
            code.append("(");
            node.getLeft().accept(this);
            code.append(" + ");
            node.getRight().accept(this);
            code.append(")");
        }
        
        @Override
        public void visit(MultiplyNode node) {
            code.append("(");
            node.getLeft().accept(this);
            code.append(" * ");
            node.getRight().accept(this);
            code.append(")");
        }
        
        @Override
        public void visit(VariableNode node) {
            code.append(node.getName());
        }
        
        public String getCode() {
            return code.toString();
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Advanced Visitor: AST Processing ===");
        
        // Build AST: (2 + 3) * x
        ASTNode expr = new MultiplyNode(
            new AddNode(new NumberNode(2), new NumberNode(3)),
            new VariableNode("x")
        );
        
        // ✅ Evaluate expression
        Evaluator evaluator = new Evaluator();
        evaluator.setVariable("x", 4);
        expr.accept(evaluator);
        System.out.println("Result: " + evaluator.getResult());
        
        // ✅ Generate code
        CodeGenerator generator = new CodeGenerator();
        expr.accept(generator);
        System.out.println("Generated code: " + generator.getCode());
        
        // ✅ Benefits:
        // 1. Double dispatch - visitor + element type
        // 2. Accumulation - visitor can accumulate results
        // 3. Multiple operations - different visitors
        // 4. Tree traversal - visitor traverses tree
    }
}

