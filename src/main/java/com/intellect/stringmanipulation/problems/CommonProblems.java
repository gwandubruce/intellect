package com.intellect.stringmanipulation.problems;

import java.util.*;

/**
 * COMMON STRING MANIPULATION PROBLEMS
 * 
 * Pattern recognition guide for interview questions
 */
public class CommonProblems {
    
    /**
     * Problem: Longest Substring Without Repeating Characters
     * Pattern: Sliding Window
     */
    public static int longestUniqueSubstring(String s) {
        Map<Character, Integer> map = new HashMap<>();
        int maxLen = 0;
        int left = 0;
        
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            if (map.containsKey(c)) {
                left = Math.max(left, map.get(c) + 1);
            }
            map.put(c, right);
            maxLen = Math.max(maxLen, right - left + 1);
        }
        
        return maxLen;
    }
    
    /**
     * Problem: Valid Anagram
     * Pattern: Frequency Counting
     */
    public static boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;
        
        int[] freq = new int[26];
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }
        for (char c : t.toCharArray()) {
            freq[c - 'a']--;
            if (freq[c - 'a'] < 0) return false;
        }
        return true;
    }
    
    /**
     * Problem: Reverse Words in String
     * Pattern: String manipulation
     */
    public static String reverseWords(String s) {
        String[] words = s.trim().split("\\s+");
        StringBuilder result = new StringBuilder();
        for (int i = words.length - 1; i >= 0; i--) {
            result.append(words[i]);
            if (i > 0) result.append(" ");
        }
        return result.toString();
    }
    
    public static void main(String[] args) {
        System.out.println("Longest unique substring 'abcabcbb': " + 
            longestUniqueSubstring("abcabcbb"));
        System.out.println("Is anagram 'listen' and 'silent': " + 
            isAnagram("listen", "silent"));
        System.out.println("Reverse words: " + 
            reverseWords("the sky is blue"));
    }
}

