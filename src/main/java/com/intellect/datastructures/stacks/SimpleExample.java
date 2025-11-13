package com.intellect.datastructures.stacks;

import java.util.ArrayList;
import java.util.List;

/**
 * SIMPLE EXAMPLE: Stack Implementation
 * 
 * Analogy: Stack of plates - LIFO (Last In, First Out)
 */
public class SimpleExample {
    
    static class Stack {
        private List<Integer> items;
        
        public Stack() {
            this.items = new ArrayList<>();
        }
        
        // Push: O(1) - Add to top
        public void push(int item) {
            items.add(item);
        }
        
        // Pop: O(1) - Remove from top
        public int pop() {
            if (isEmpty()) {
                throw new RuntimeException("Stack is empty");
            }
            return items.remove(items.size() - 1);
        }
        
        // Peek: O(1) - View top without removing
        public int peek() {
            if (isEmpty()) {
                throw new RuntimeException("Stack is empty");
            }
            return items.get(items.size() - 1);
        }
        
        public boolean isEmpty() {
            return items.isEmpty();
        }
        
        public int size() {
            return items.size();
        }
    }
    
    // Example: Valid parentheses using stack
    public static boolean isValidParentheses(String s) {
        Stack stack = new Stack();
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } else {
                if (stack.isEmpty()) return false;
                char top = (char) stack.pop();
                if ((c == ')' && top != '(') ||
                    (c == ']' && top != '[') ||
                    (c == '}' && top != '{')) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
    
    public static void main(String[] args) {
        Stack stack = new Stack();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        System.out.println("Top: " + stack.peek());
        System.out.println("Pop: " + stack.pop());
        System.out.println("Top: " + stack.peek());
        
        System.out.println("\nValid parentheses:");
        System.out.println("()[]{}: " + isValidParentheses("()[]{}"));
        System.out.println("([)]: " + isValidParentheses("([)]"));
    }
}

