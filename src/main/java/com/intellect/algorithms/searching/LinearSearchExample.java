package com.intellect.algorithms.searching;

/**
 * LINEAR SEARCH - Simple Search
 * 
 * Analogy: Looking through a list one by one
 * 
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 * 
 * Works on unsorted arrays
 */
public class LinearSearchExample {
    
    // Linear search: Check each element
    public static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;  // Found at index i
            }
        }
        return -1;  // Not found
    }
    
    // Linear search with enhanced for loop
    public static int linearSearchEnhanced(int[] arr, int target) {
        int index = 0;
        for (int value : arr) {
            if (value == target) {
                return index;
            }
            index++;
        }
        return -1;
    }
    
    public static void main(String[] args) {
        int[] arr = {64, 34, 25, 12, 22, 11, 90};
        int target = 22;
        
        int index = linearSearch(arr, target);
        if (index != -1) {
            System.out.println("Found " + target + " at index " + index);
        } else {
            System.out.println(target + " not found");
        }
        
        System.out.println("\nTime Complexity: O(n)");
        System.out.println("Space Complexity: O(1)");
        System.out.println("Works on unsorted arrays");
    }
}

/**
 * KEY POINTS:
 * 
 * 1. Check each element sequentially
 * 2. O(n) time complexity
 * 3. Works on unsorted arrays
 * 4. Simple but slow for large arrays
 */

