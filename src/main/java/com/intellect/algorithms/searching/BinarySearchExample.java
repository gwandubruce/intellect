package com.intellect.algorithms.searching;

/**
 * BINARY SEARCH - The Dictionary Lookup
 * 
 * Analogy: Dictionary lookup - open middle, decide left or right half
 * 
 * Time Complexity: O(log n)
 * Space Complexity: O(1)
 * 
 * Requirement: Array must be sorted
 */
public class BinarySearchExample {
    
    // Iterative binary search
    public static int binarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;
        
        while (left <= right) {
            int mid = left + (right - left) / 2;  // Avoid overflow
            
            if (arr[mid] == target) {
                return mid;  // Found!
            } else if (arr[mid] < target) {
                left = mid + 1;  // Search right half
            } else {
                right = mid - 1;  // Search left half
            }
        }
        
        return -1;  // Not found
    }
    
    // Recursive binary search
    public static int binarySearchRecursive(int[] arr, int target, int left, int right) {
        if (left > right) {
            return -1;  // Not found
        }
        
        int mid = left + (right - left) / 2;
        
        if (arr[mid] == target) {
            return mid;
        } else if (arr[mid] < target) {
            return binarySearchRecursive(arr, target, mid + 1, right);
        } else {
            return binarySearchRecursive(arr, target, left, mid - 1);
        }
    }
    
    public static void main(String[] args) {
        int[] sortedArray = {1, 3, 5, 7, 9, 11, 13, 15};
        int target = 7;
        
        int index = binarySearch(sortedArray, target);
        if (index != -1) {
            System.out.println("Found " + target + " at index " + index);
        } else {
            System.out.println(target + " not found");
        }
        
        // Recursive version
        int index2 = binarySearchRecursive(sortedArray, target, 0, sortedArray.length - 1);
        System.out.println("Recursive: Found at index " + index2);
    }
}

/**
 * KEY POINTS:
 * 
 * 1. Array must be sorted
 * 2. O(log n) time complexity
 * 3. Divide and conquer approach
 * 4. Much faster than linear search O(n)
 */

