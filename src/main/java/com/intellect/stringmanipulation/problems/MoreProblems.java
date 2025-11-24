package com.intellect.stringmanipulation.problems;

import java.util.*;

/**
 * MORE COMMON STRING MANIPULATION PROBLEMS
 * 
 * Additional interview problems with solutions
 */
public class MoreProblems {
    
    /**
     * Problem: Longest Palindromic Substring
     * Pattern: Expand around centers (two pointers)
     */
    public static String longestPalindrome(String s) {
        if (s == null || s.length() < 1) return "";
        
        int start = 0, end = 0;
        
        for (int i = 0; i < s.length(); i++) {
            // Odd length palindrome (center at i)
            int len1 = expandAroundCenter(s, i, i);
            // Even length palindrome (center between i and i+1)
            int len2 = expandAroundCenter(s, i, i + 1);
            
            int len = Math.max(len1, len2);
            if (len > end - start) {
                start = i - (len - 1) / 2;
                end = i + len / 2;
            }
        }
        
        return s.substring(start, end + 1);
    }
    
    private static int expandAroundCenter(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        return right - left - 1;
    }
    
    /**
     * Problem: Group Anagrams
     * Pattern: Frequency counting + HashMap
     */
    public static List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        
        for (String str : strs) {
            char[] chars = str.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);
            
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(str);
        }
        count
        return new ArrayList<>(map.values());
    }
    
    /**
     * Problem: Valid Parentheses
     * Pattern: Stack
     */
    public static boolean isValidParentheses(String s) {
        Stack<Character> stack = new Stack<>();
        
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } else {
                if (stack.isEmpty()) return false;
                char top = stack.pop();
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
        System.out.println("Longest palindrome in 'babad': " + longestPalindrome("babad"));
        System.out.println("Group anagrams: " + groupAnagrams(new String[]{"eat","tea","tan","ate","nat","bat"}));
        System.out.println("Valid parentheses '()[]{}': " + isValidParentheses("()[]{}"));
    }
}

