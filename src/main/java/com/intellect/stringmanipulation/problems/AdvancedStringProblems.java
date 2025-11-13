package com.intellect.stringmanipulation.problems;

import java.util.*;

/**
 * ADVANCED STRING MANIPULATION PROBLEMS
 * 
 * Senior/Expert level problems with multiple approaches and optimizations
 */
public class AdvancedStringProblems {
    
    /**
     * Problem: Edit Distance (Levenshtein Distance)
     * Pattern: Dynamic Programming
     * 
     * Find minimum operations (insert, delete, replace) to convert s1 to s2
     * 
     * Time: O(m*n), Space: O(m*n) or O(min(m,n)) optimized
     */
    public static int editDistance(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();
        
        // dp[i][j] = edit distance between s1[0..i-1] and s2[0..j-1]
        int[][] dp = new int[m + 1][n + 1];
        
        // Base cases
        for (int i = 0; i <= m; i++) dp[i][0] = i;  // Delete all from s1
        for (int j = 0; j <= n; j++) dp[0][j] = j;  // Insert all into s1
        
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];  // No operation needed
                } else {
                    dp[i][j] = 1 + Math.min(
                        dp[i - 1][j],      // Delete from s1
                        Math.min(
                            dp[i][j - 1],  // Insert into s1
                            dp[i - 1][j - 1]  // Replace
                        )
                    );
                }
            }
        }
        
        return dp[m][n];
    }
    
    /**
     * Space-optimized version: O(min(m,n)) space
     */
    public static int editDistanceOptimized(String s1, String s2) {
        if (s1.length() < s2.length()) {
            return editDistanceOptimized(s2, s1);  // Ensure s1 is longer
        }
        
        int m = s1.length();
        int n = s2.length();
        int[] prev = new int[n + 1];
        int[] curr = new int[n + 1];
        
        for (int j = 0; j <= n; j++) prev[j] = j;
        
        for (int i = 1; i <= m; i++) {
            curr[0] = i;
            for (int j = 1; j <= n; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    curr[j] = prev[j - 1];
                } else {
                    curr[j] = 1 + Math.min(prev[j], Math.min(curr[j - 1], prev[j - 1]));
                }
            }
            int[] temp = prev;
            prev = curr;
            curr = temp;
        }
        
        return prev[n];
    }
    
    /**
     * Problem: Longest Common Subsequence (LCS)
     * Pattern: Dynamic Programming
     * 
     * Time: O(m*n), Space: O(m*n)
     */
    public static int longestCommonSubsequence(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();
        int[][] dp = new int[m + 1][n + 1];
        
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }
        
        return dp[m][n];
    }
    
    /**
     * Reconstruct the actual LCS string
     */
    public static String longestCommonSubsequenceString(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();
        int[][] dp = new int[m + 1][n + 1];
        
        // Build DP table
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }
        
        // Reconstruct LCS
        StringBuilder lcs = new StringBuilder();
        int i = m, j = n;
        while (i > 0 && j > 0) {
            if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                lcs.append(s1.charAt(i - 1));
                i--;
                j--;
            } else if (dp[i - 1][j] > dp[i][j - 1]) {
                i--;
            } else {
                j--;
            }
        }
        
        return lcs.reverse().toString();
    }
    
    /**
     * Problem: Longest Common Substring
     * Pattern: Dynamic Programming
     * 
     * Different from LCS - must be contiguous
     */
    public static int longestCommonSubstring(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();
        int[][] dp = new int[m + 1][n + 1];
        int maxLen = 0;
        
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                    maxLen = Math.max(maxLen, dp[i][j]);
                } else {
                    dp[i][j] = 0;  // Reset if not matching
                }
            }
        }
        
        return maxLen;
    }
    
    /**
     * Problem: Minimum Window Substring
     * Pattern: Sliding Window (Variable Size)
     * 
     * Find minimum window in s that contains all characters of t
     * 
     * Time: O(|s| + |t|), Space: O(|s| + |t|)
     */
    public static String minWindow(String s, String t) {
        if (s == null || t == null || s.length() < t.length()) {
            return "";
        }
        
        // Frequency map for characters in t
        Map<Character, Integer> need = new HashMap<>();
        for (char c : t.toCharArray()) {
            need.put(c, need.getOrDefault(c, 0) + 1);
        }
        
        int required = need.size();  // Number of unique characters needed
        int left = 0, right = 0;
        int formed = 0;  // Number of unique characters formed
        
        Map<Character, Integer> window = new HashMap<>();
        int[] result = {-1, 0, 0};  // {length, left, right}
        
        while (right < s.length()) {
            char c = s.charAt(right);
            window.put(c, window.getOrDefault(c, 0) + 1);
            
            // Check if current character satisfies requirement
            if (need.containsKey(c) && window.get(c).intValue() == need.get(c).intValue()) {
                formed++;
            }
            
            // Try to contract window
            while (left <= right && formed == required) {
                c = s.charAt(left);
                
                // Save smallest window
                if (result[0] == -1 || right - left + 1 < result[0]) {
                    result[0] = right - left + 1;
                    result[1] = left;
                    result[2] = right;
                }
                
                // Remove leftmost character
                window.put(c, window.get(c) - 1);
                if (need.containsKey(c) && window.get(c) < need.get(c)) {
                    formed--;
                }
                
                left++;
            }
            
            right++;
        }
        
        return result[0] == -1 ? "" : s.substring(result[1], result[2] + 1);
    }
    
    /**
     * Problem: Word Break
     * Pattern: Dynamic Programming
     * 
     * Determine if s can be segmented into words from dictionary
     */
    public static boolean wordBreak(String s, List<String> wordDict) {
        Set<String> wordSet = new HashSet<>(wordDict);
        boolean[] dp = new boolean[s.length() + 1];
        dp[0] = true;  // Empty string is valid
        
        for (int i = 1; i <= s.length(); i++) {
            for (int j = 0; j < i; j++) {
                if (dp[j] && wordSet.contains(s.substring(j, i))) {
                    dp[i] = true;
                    break;
                }
            }
        }
        
        return dp[s.length()];
    }
    
    /**
     * Problem: Decode Ways
     * Pattern: Dynamic Programming
     * 
     * A message containing letters A-Z can be encoded as:
     * 'A' -> "1", 'B' -> "2", ..., 'Z' -> "26"
     * 
     * Count number of ways to decode a string
     */
    public static int numDecodings(String s) {
        if (s == null || s.length() == 0 || s.charAt(0) == '0') {
            return 0;
        }
        
        int n = s.length();
        int[] dp = new int[n + 1];
        dp[0] = 1;  // Empty string has 1 way
        dp[1] = 1;  // Single digit has 1 way (if not '0')
        
        for (int i = 2; i <= n; i++) {
            int oneDigit = Integer.parseInt(s.substring(i - 1, i));
            int twoDigits = Integer.parseInt(s.substring(i - 2, i));
            
            if (oneDigit >= 1 && oneDigit <= 9) {
                dp[i] += dp[i - 1];
            }
            
            if (twoDigits >= 10 && twoDigits <= 26) {
                dp[i] += dp[i - 2];
            }
        }
        
        return dp[n];
    }
    
    /**
     * Problem: String to Integer (atoi)
     * Pattern: String parsing with edge cases
     */
    public static int myAtoi(String s) {
        if (s == null || s.length() == 0) return 0;
        
        int i = 0;
        int n = s.length();
        
        // Skip whitespace
        while (i < n && s.charAt(i) == ' ') i++;
        
        if (i == n) return 0;
        
        // Check sign
        int sign = 1;
        if (s.charAt(i) == '+' || s.charAt(i) == '-') {
            sign = (s.charAt(i) == '-') ? -1 : 1;
            i++;
        }
        
        // Parse digits
        long result = 0;
        while (i < n && Character.isDigit(s.charAt(i))) {
            result = result * 10 + (s.charAt(i) - '0');
            
            // Check overflow
            if (sign * result > Integer.MAX_VALUE) {
                return Integer.MAX_VALUE;
            }
            if (sign * result < Integer.MIN_VALUE) {
                return Integer.MIN_VALUE;
            }
            
            i++;
        }
        
        return (int) (sign * result);
    }
    
    /**
     * Problem: Regular Expression Matching
     * Pattern: Dynamic Programming
     * 
     * '.' matches any single character
     * '*' matches zero or more of the preceding element
     */
    public static boolean isMatch(String s, String p) {
        int m = s.length();
        int n = p.length();
        boolean[][] dp = new boolean[m + 1][n + 1];
        
        dp[0][0] = true;  // Empty string matches empty pattern
        
        // Handle patterns like a*, a*b*, a*b*c*
        for (int j = 2; j <= n; j++) {
            if (p.charAt(j - 1) == '*') {
                dp[0][j] = dp[0][j - 2];
            }
        }
        
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (p.charAt(j - 1) == s.charAt(i - 1) || p.charAt(j - 1) == '.') {
                    dp[i][j] = dp[i - 1][j - 1];
                } else if (p.charAt(j - 1) == '*') {
                    dp[i][j] = dp[i][j - 2];  // Zero occurrences
                    if (p.charAt(j - 2) == s.charAt(i - 1) || p.charAt(j - 2) == '.') {
                        dp[i][j] = dp[i][j] || dp[i - 1][j];  // One or more occurrences
                    }
                }
            }
        }
        
        return dp[m][n];
    }
    
    /**
     * Problem: Find All Anagrams in a String
     * Pattern: Sliding Window + Frequency Counting
     */
    public static List<Integer> findAnagrams(String s, String p) {
        List<Integer> result = new ArrayList<>();
        if (s == null || p == null || s.length() < p.length()) {
            return result;
        }
        
        int[] pFreq = new int[26];
        int[] sFreq = new int[26];
        
        // Count frequencies in pattern
        for (char c : p.toCharArray()) {
            pFreq[c - 'a']++;
        }
        
        // Sliding window
        for (int i = 0; i < s.length(); i++) {
            sFreq[s.charAt(i) - 'a']++;
            
            // Remove leftmost character if window size exceeds pattern length
            if (i >= p.length()) {
                sFreq[s.charAt(i - p.length()) - 'a']--;
            }
            
            // Check if frequencies match
            if (i >= p.length() - 1 && Arrays.equals(pFreq, sFreq)) {
                result.add(i - p.length() + 1);
            }
        }
        
        return result;
    }
    
    /**
     * Problem: String Compression
     * Pattern: Two Pointers
     * 
     * Compress string: "aabcccccaaa" -> "a2b1c5a3"
     */
    public static String compress(String s) {
        if (s == null || s.length() == 0) return s;
        
        StringBuilder compressed = new StringBuilder();
        int count = 1;
        
        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) == s.charAt(i - 1)) {
                count++;
            } else {
                compressed.append(s.charAt(i - 1)).append(count);
                count = 1;
            }
        }
        
        // Append last character
        compressed.append(s.charAt(s.length() - 1)).append(count);
        
        return compressed.length() < s.length() ? compressed.toString() : s;
    }
    
    public static void main(String[] args) {
        System.out.println("=== Advanced String Problems ===\n");
        
        System.out.println("Edit Distance 'horse' -> 'ros': " + 
            editDistance("horse", "ros"));
        System.out.println("LCS of 'ABCDGH' and 'AEDFHR': " + 
            longestCommonSubsequenceString("ABCDGH", "AEDFHR"));
        System.out.println("Min Window 'ADOBECODEBANC' with 'ABC': " + 
            minWindow("ADOBECODEBANC", "ABC"));
        System.out.println("Word Break 'leetcode' with ['leet','code']: " + 
            wordBreak("leetcode", Arrays.asList("leet", "code")));
        System.out.println("Decode Ways '226': " + numDecodings("226"));
        System.out.println("Find Anagrams 'cbaebabacd' with 'abc': " + 
            findAnagrams("cbaebabacd", "abc"));
        System.out.println("String Compression 'aabcccccaaa': " + 
            compress("aabcccccaaa"));
    }
}

