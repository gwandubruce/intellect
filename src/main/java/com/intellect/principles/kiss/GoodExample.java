package com.intellect.principles.kiss;

/**
 * GOOD EXAMPLE: KISS Principle Applied
 * 
 * Story: Simple solutions are better than complex ones
 * 
 * Use the simplest solution that works
 */
public class GoodExample {
    
    // ✅ GOOD: Simple, clear solution
    public static int findMax(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            throw new IllegalArgumentException("Array cannot be empty");
        }
        
        int max = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }
        return max;
    }
    
    // ✅ GOOD: Simple validation
    public static boolean isValidEmail(String email) {
        return email != null && email.contains("@") && email.contains(".");
    }
    
    public static void main(String[] args) {
        int[] numbers = {3, 7, 2, 9, 1};
        System.out.println("Max: " + findMax(numbers));
        
        System.out.println("✅ KISS Benefits:");
        System.out.println("1. Simple code is easy to understand");
        System.out.println("2. Easy to maintain");
        System.out.println("3. Less prone to bugs");
    }
}

