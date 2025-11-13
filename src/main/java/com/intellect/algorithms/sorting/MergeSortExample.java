package com.intellect.algorithms.sorting;

/**
 * MERGE SORT - Divide and Conquer
 * 
 * Analogy: Merging two sorted decks of cards
 * 
 * Time Complexity: O(n log n) - always
 * Space Complexity: O(n) - extra array needed
 * 
 * Stable: Yes (maintains relative order)
 */
public class MergeSortExample {
    
    public static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            
            // Divide: Sort left and right halves
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            
            // Conquer: Merge sorted halves
            merge(arr, left, mid, right);
        }
    }
    
    // Merge two sorted subarrays
    private static void merge(int[] arr, int left, int mid, int right) {
        // Sizes of two subarrays
        int n1 = mid - left + 1;
        int n2 = right - mid;
        
        // Temporary arrays
        int[] leftArr = new int[n1];
        int[] rightArr = new int[n2];
        
        // Copy data to temp arrays
        System.arraycopy(arr, left, leftArr, 0, n1);
        System.arraycopy(arr, mid + 1, rightArr, 0, n2);
        
        // Merge temp arrays back into arr[left..right]
        int i = 0, j = 0, k = left;
        
        while (i < n1 && j < n2) {
            if (leftArr[i] <= rightArr[j]) {
                arr[k++] = leftArr[i++];
            } else {
                arr[k++] = rightArr[j++];
            }
        }
        
        // Copy remaining elements
        while (i < n1) {
            arr[k++] = leftArr[i++];
        }
        while (j < n2) {
            arr[k++] = rightArr[j++];
        }
    }
    
    public static void main(String[] args) {
        int[] arr = {64, 34, 25, 12, 22, 11, 90};
        
        System.out.println("Original array:");
        printArray(arr);
        
        mergeSort(arr, 0, arr.length - 1);
        
        System.out.println("\nSorted array:");
        printArray(arr);
    }
    
    private static void printArray(int[] arr) {
        for (int value : arr) {
            System.out.print(value + " ");
        }
        System.out.println();
    }
}

/**
 * KEY POINTS:
 * 
 * 1. Divide: Split array in half
 * 2. Conquer: Recursively sort halves
 * 3. Combine: Merge sorted halves
 * 4. Always O(n log n) - consistent performance
 * 5. Stable sort
 * 6. Requires O(n) extra space
 */

