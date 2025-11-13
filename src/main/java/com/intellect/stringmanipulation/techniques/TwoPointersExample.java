package com.intellect.stringmanipulation.techniques;

/**
 * TWO POINTERS TECHNIQUE
 * 
 * Analogy: Two people walking from opposite ends meeting in middle
 * 
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 * 
 * Used for: Palindromes, reversing, two-sum problems
 */
public class TwoPointersExample {
    
    /**
     * Check if string is palindrome
     * Analogy: Two people reading from opposite ends, checking if same
     */
    public static boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;
        
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
    
    /**
     * Reverse string using two pointers
     */
    public static String reverse(String s) {
        char[] chars = s.toCharArray();
        int left = 0;
        int right = chars.length - 1;
        
        while (left < right) {
            // Swap characters
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;
            
            left++;
            right--;
        }
        
        return new String(chars);
    }
    
    /**
     * Remove duplicates from sorted array (in-place)
     */
    public static int removeDuplicates(int[] nums) {
        if (nums.length == 0) return 0;
        
        int slow = 0;  // Slow pointer - position to place next unique element
        int fast = 1;  // Fast pointer - scans through array
        
        while (fast < nums.length) {
            if (nums[fast] != nums[slow]) {
                slow++;
                nums[slow] = nums[fast];
            }
            fast++;
        }
        
        return slow + 1;  // Return new length
    }
    
    public static void main(String[] args) {
        // Palindrome check
        System.out.println("Is 'racecar' palindrome? " + isPalindrome("racecar"));
        System.out.println("Is 'hello' palindrome? " + isPalindrome("hello"));
        
        // Reverse string
        System.out.println("Reverse 'hello': " + reverse("hello"));
        
        // Remove duplicates
        int[] nums = {1, 1, 2, 2, 3, 4, 4, 5};
        int newLength = removeDuplicates(nums);
        System.out.print("After removing duplicates: ");
        for (int i = 0; i < newLength; i++) {
            System.out.print(nums[i] + " ");
        }
        System.out.println();
    }
}

/**
 * KEY POINTS:
 * 
 * 1. Two pointers start at different positions
 * 2. Move towards each other or in same direction
 * 3. O(n) time complexity
 * 4. O(1) space complexity (in-place)
 * 5. Used for: Palindromes, reversing, removing duplicates
 */

