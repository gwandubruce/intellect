package com.intellect.principles.kiss;

import java.util.*;
import java.util.stream.Collectors;

/**
 * BAD EXAMPLE: Violating KISS Principle
 * 
 * Story: Overcomplicating a simple problem
 * 
 * Using complex solution when simple one would work
 */
public class BadExample {
    
    // ❌ BAD: Overcomplicated solution
    public static int findMax(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            throw new IllegalArgumentException("Array cannot be empty");
        }
        
        // ❌ PROBLEM: Using streams, collectors, optionals for simple problem!
        return Arrays.stream(numbers)
            .boxed()
            .collect(Collectors.toList())
            .stream()
            .max(Comparator.naturalOrder())
            .orElseThrow(() -> new IllegalStateException("No max found"))
            .intValue();
    }
    
    // ❌ BAD: Overcomplicated validation
    public static boolean isValidEmail(String email) {
        if (email == null) return false;
        
        // ❌ PROBLEM: Using regex for simple check!
        String regex = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
        return email.matches(regex);
    }
    
    public static void main(String[] args) {
        System.out.println("❌ KISS Violation:");
        System.out.println("Overcomplicated simple problems");
        System.out.println("Harder to understand and maintain");
    }
}

