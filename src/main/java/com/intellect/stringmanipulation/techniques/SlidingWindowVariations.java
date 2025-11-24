package com.intellect.stringmanipulation.techniques;

import java.util.*;

/**
 * SLIDING WINDOW VARIATIONS
 * 
 * Comprehensive guide to different sliding window patterns
 * 
 * Types:
 * 1. Fixed Size Window
 * 2. Variable Size Window (Expand/Contract)
 * 3. Two Pointers (Converging)
 * 4. Multiple Windows
 */
public class SlidingWindowVariations {
    
    /**
     * FIXED SIZE WINDOW
     * 
     * Window size is constant - slide it across the string
     */
    
    /**
     * Maximum Sum of Subarray of Size K
     */
    public static int maxSumSubarray(int[] arr, int k) {
        if (arr == null || arr.length < k) return 0;
        
        int windowSum = 0;
        int maxSum = 0;
        
        // Calculate sum of first window
        for (int i = 0; i < k; i++) {
            windowSum += arr[i];
        }
        maxSum = windowSum;
        
        // Slide window
        for (int i = k; i < arr.length; i++) {
            windowSum = windowSum - arr[i - k] + arr[i];
            maxSum = Math.max(maxSum, windowSum);
        }
        
        return maxSum;
    }
    
    /**
     * Count Anagrams of Pattern in String
     */
    public static int countAnagrams(String text, String pattern) {
        if (text == null || pattern == null || text.length() < pattern.length()) {
            return 0;
        }
        
        pattern = pattern.toLowercase();
        text = text.toLowercase();
        
        int[] patternFreq = new int[26];
        int[] windowFreq = new int[26];
        int count = 0;
        
        // Count pattern frequencies
        for (char c : pattern.toCharArray()) {
            patternFreq[c - 'a']++;
        }
        
        // Fixed window of pattern length
        for (int i = 0; i < text.length(); i++) {
            windowFreq[text.charAt(i) - 'a']++;
            
            // Check if window matches pattern
            if (i >= pattern.length() - 1 && Arrays.equals(patternFreq, windowFreq)) {
                count++;
            }
            
            // Remove leftmost character if window exceeds pattern length
            if (i >= pattern.length()) {
                windowFreq[text.charAt(i - pattern.length()) - 'a']--;
            }
        }
        
        return count;
    }
    
    /**
     * VARIABLE SIZE WINDOW (EXPAND/CONTRACT)
     * 
     * Window size changes based on conditions
     */
    
    /**
     * Longest Substring with At Most K Distinct Characters
     */
    public static int longestSubstringKDistinct(String s, int k) {
        if (s == null || s.length() == 0 || k == 0) return 0;
        
        Map<Character, Integer> map = new HashMap<>();
        int left = 0;
        int maxLen = 0;
        
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            map.put(c, map.getOrDefault(c, 0) + 1);
            
            // Contract window if distinct characters exceed k
            while (map.size() > k) {
                char leftChar = s.charAt(left);
                map.put(leftChar, map.get(leftChar) - 1);
                if (map.get(leftChar) == 0) {
                    map.remove(leftChar);
                }
                left++;
            }
            
            maxLen = Math.max(maxLen, right - left + 1);
        }
        
        return maxLen;
    }
    
    /**
     * Longest Substring with At Least K Repeating Characters
     */
    public static int longestSubstringKRepeating(String s, int k) {
        return longestSubstringKRepeatingHelper(s, 0, s.length(), k);
    }
    
    private static int longestSubstringKRepeatingHelper(String s, int start, int end, int k) {
        if (end - start < k) return 0;
        
        int[] freq = new int[26];
        for (int i = start; i < end; i++) {
            freq[s.charAt(i) - 'a']++;
        }
        
        // Find characters that appear less than k times
        for (int i = start; i < end; i++) {
            if (freq[s.charAt(i) - 'a'] < k) {
                // Split at this character
                int left = longestSubstringKRepeatingHelper(s, start, i, k);
                int right = longestSubstringKRepeatingHelper(s, i + 1, end, k);
                return Math.max(left, right);
            }
        }
        
        return end - start;
    }
    
    /**
     * Substring with Concatenation of All Words
     * 
     * Find all starting indices of substring(s) that is a concatenation
     * of each word in words exactly once
     */
    public static List<Integer> findSubstring(String s, String[] words) {
        List<Integer> result = new ArrayList<>();
        if (s == null || words == null || words.length == 0) {
            return result;
        }
        
        int wordLen = words[0].length();
        int totalLen = wordLen * words.length;
        
        if (s.length() < totalLen) {
            return result;
        }
        
        Map<String, Integer> wordCount = new HashMap<>();
        for (String word : words) {
            wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
        }
        
        // Try each starting position
        for (int i = 0; i <= s.length() - totalLen; i++) {
            Map<String, Integer> seen = new HashMap<>();
            int j = 0;
            
            while (j < words.length) {
                int start = i + j * wordLen;
                String word = s.substring(start, start + wordLen);
                
                if (!wordCount.containsKey(word)) {
                    break;
                }
                
                seen.put(word, seen.getOrDefault(word, 0) + 1);
                
                if (seen.get(word) > wordCount.get(word)) {
                    break;
                }
                
                j++;
            }
            
            if (j == words.length) {
                result.add(i);
            }
        }
        
        return result;
    }
    
    /**
     * TWO POINTERS (CONVERGING)
     * 
     * Two pointers moving towards each other
     */
    
    /**
     * Valid Palindrome (with special characters)
     */
    public static boolean isPalindrome(String s) {
        if (s == null || s.length() == 0) return true;
        
        int left = 0;
        int right = s.length() - 1;
        
        while (left < right) {
            // Skip non-alphanumeric characters
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }
            
            if (Character.toLowerCase(s.charAt(left)) != 
                Character.toLowerCase(s.charAt(right))) {
                return false;
            }
            
            left++;
            right--;
        }
        
        return true;
    }
    
    /**
     * Reverse Vowels in String
     */
    public static String reverseVowels(String s) {
        if (s == null || s.length() == 0) return s;
        
        char[] chars = s.toCharArray();
        Set<Character> vowels = Set.of('a', 'e', 'i', 'o', 'u', 'A', 'E', 'I', 'O', 'U');
        
        int left = 0;
        int right = chars.length - 1;
        
        while (left < right) {
            while (left < right && !vowels.contains(chars[left])) {
                left++;
            }
            while (left < right && !vowels.contains(chars[right])) {
                right--;
            }
            
            if (left < right) {
                char temp = chars[left];
                chars[left] = chars[right];
                chars[right] = temp;
                left++;
                right--;
            }
        }
        
        return new String(chars);
    }
    
    /**
     * MULTIPLE WINDOWS
     * 
     * Using multiple sliding windows simultaneously
     */
    
    /**
     * Minimum Window Subsequence
     * 
     * Find minimum window in S that contains all characters of T in order
     */
    public static String minWindowSubsequence(String s, String t) {
        if (s == null || t == null || s.length() < t.length()) {
            return "";
        }
        
        int minLen = Integer.MAX_VALUE;
        String result = "";
        
        int j = 0;  // Pointer for t
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == t.charAt(j)) {
                j++;
                
                // Found all characters of t
                if (j == t.length()) {
                    int end = i + 1;
                    j--;
                    
                    // Backtrack to find start
                    while (j >= 0) {
                        if (s.charAt(i) == t.charAt(j)) {
                            j--;
                        }
                        i--;
                    }
                    i++;
                    j++;
                    
                    // Update result if smaller window found
                    if (end - i < minLen) {
                        minLen = end - i;
                        result = s.substring(i, end);
                    }
                }
            }
        }
        
        return result;
    }
    
    /**
     * ADVANCED: Sliding Window Maximum
     * 
     * Find maximum in each sliding window of size k
     * Uses Deque for O(n) solution
     */
    public static int[] maxSlidingWindow(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k == 0) {
            return new int[0];
        }
        
        int n = nums.length;
        int[] result = new int[n - k + 1];
        Deque<Integer> deque = new ArrayDeque<>();  // Store indices
        
        for (int i = 0; i < n; i++) {
            // Remove indices outside current window
            while (!deque.isEmpty() && deque.peekFirst() < i - k + 1) {
                deque.pollFirst();
            }
            
            // Remove indices whose values are smaller than current
            while (!deque.isEmpty() && nums[deque.peekLast()] < nums[i]) {
                deque.pollLast();
            }
            
            deque.offerLast(i);
            
            // Add to result if window is complete
            if (i >= k - 1) {
                result[i - k + 1] = nums[deque.peekFirst()];
            }
        }
        
        return result;
    }
    
    public static void main(String[] args) {
        System.out.println("=== Sliding Window Variations ===\n");
        
        System.out.println("Max Sum Subarray [1,4,2,10,2,3,1,0,20] k=4: " +
            maxSumSubarray(new int[]{1,4,2,10,2,3,1,0,20}, 4));
        System.out.println("Count Anagrams 'forxxorfxdofr' pattern 'for': " +
            countAnagrams("forxxorfxdofr", "for"));
        System.out.println("Longest Substring K=2 Distinct 'eceba': " +
            longestSubstringKDistinct("eceba", 2));
        System.out.println("Is Palindrome 'A man, a plan, a canal: Panama': " +
            isPalindrome("A man, a plan, a canal: Panama"));
        System.out.println("Reverse Vowels 'leetcode': " +
            reverseVowels("leetcode"));
    }
}

