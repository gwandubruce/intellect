package com.intellect.stringmanipulation.advanced;

import java.util.ArrayList;
import java.util.List;

/**
 * RABIN-KARP ALGORITHM - Rolling Hash Pattern Matching
 * 
 * Uses rolling hash to efficiently find pattern in text
 * 
 * Analogy: Rolling hash = sliding checksum - update hash in O(1) time
 * 
 * Time Complexity: Average O(n+m), Worst O(n*m) (rare with good hash)
 * Space Complexity: O(1)
 * 
 * Advantages:
 * - Good average case performance
 * - Can find multiple patterns simultaneously
 * - Works well for plagiarism detection
 * 
 * Disadvantages:
 * - Hash collisions can cause false positives (need verification)
 * - Worst case is O(n*m) if many collisions
 */
public class RabinKarpAlgorithm {
    
    private static final int BASE = 256;  // Base for hash (ASCII characters)
    private static final int MOD = 101;   // Prime modulus to avoid overflow
    
    /**
     * Find all occurrences of pattern in text using Rabin-Karp
     */
    public static List<Integer> rabinKarpSearch(String text, String pattern) {
        List<Integer> occurrences = new ArrayList<>();
        
        if (text == null || pattern == null || 
            text.length() < pattern.length() || pattern.length() == 0) {
            return occurrences;
        }
        
        int n = text.length();
        int m = pattern.length();
        
        // Calculate hash of pattern and first window of text
        int patternHash = calculateHash(pattern, m);
        int textHash = calculateHash(text.substring(0, m), m);
        
        // Calculate h = BASE^(m-1) % MOD (used for rolling hash)
        int h = 1;
        for (int i = 0; i < m - 1; i++) {
            h = (h * BASE) % MOD;
        }
        
        // Slide pattern over text one by one
        for (int i = 0; i <= n - m; i++) {
            // Check hash values first
            if (patternHash == textHash) {
                // Hash match - verify by comparing characters
                boolean match = true;
                for (int j = 0; j < m; j++) {
                    if (text.charAt(i + j) != pattern.charAt(j)) {
                        match = false;
                        break;
                    }
                }
                if (match) {
                    occurrences.add(i);
                }
            }
            
            // Calculate hash for next window
            if (i < n - m) {
                // Remove leftmost character, add rightmost character
                textHash = (BASE * (textHash - text.charAt(i) * h) + text.charAt(i + m)) % MOD;
                
                // Handle negative hash
                if (textHash < 0) {
                    textHash = (textHash + MOD);
                }
            }
        }
        
        return occurrences;
    }
    
    /**
     * Calculate hash value for a string
     */
    private static int calculateHash(String str, int length) {
        int hash = 0;
        for (int i = 0; i < length; i++) {
            hash = (BASE * hash + str.charAt(i)) % MOD;
        }
        return hash;
    }
    
    /**
     * Multiple Pattern Search using Rabin-Karp
     * 
     * Find all occurrences of multiple patterns in text
     */
    public static List<PatternMatch> rabinKarpMultiplePatterns(String text, String[] patterns) {
        List<PatternMatch> results = new ArrayList<>();
        
        for (String pattern : patterns) {
            List<Integer> positions = rabinKarpSearch(text, pattern);
            for (int pos : positions) {
                results.add(new PatternMatch(pattern, pos));
            }
        }
        
        return results;
    }
    
    /**
     * Improved version with better hash function (double hashing)
     * Reduces probability of collisions
     */
    public static List<Integer> rabinKarpDoubleHash(String text, String pattern) {
        List<Integer> occurrences = new ArrayList<>();
        
        if (text == null || pattern == null || 
            text.length() < pattern.length() || pattern.length() == 0) {
            return occurrences;
        }
        
        int n = text.length();
        int m = pattern.length();
        int MOD1 = 101;
        int MOD2 = 103;
        
        // Calculate two hash values for pattern
        long patternHash1 = 0, patternHash2 = 0;
        long textHash1 = 0, textHash2 = 0;
        long h1 = 1, h2 = 1;
        
        for (int i = 0; i < m; i++) {
            patternHash1 = (BASE * patternHash1 + pattern.charAt(i)) % MOD1;
            patternHash2 = (BASE * patternHash2 + pattern.charAt(i)) % MOD2;
            
            if (i < m - 1) {
                textHash1 = (BASE * textHash1 + text.charAt(i)) % MOD1;
                textHash2 = (BASE * textHash2 + text.charAt(i)) % MOD2;
            }
            
            if (i < m - 1) {
                h1 = (h1 * BASE) % MOD1;
                h2 = (h2 * BASE) % MOD2;
            }
        }
        
        textHash1 = (BASE * textHash1 + text.charAt(m - 1)) % MOD1;
        textHash2 = (BASE * textHash2 + text.charAt(m - 1)) % MOD2;
        
        // Check first window
        if (patternHash1 == textHash1 && patternHash2 == textHash2) {
            if (verifyMatch(text, pattern, 0)) {
                occurrences.add(0);
            }
        }
        
        // Slide window
        for (int i = 1; i <= n - m; i++) {
            // Update hash values
            textHash1 = (BASE * (textHash1 - text.charAt(i - 1) * h1) + text.charAt(i + m - 1)) % MOD1;
            textHash2 = (BASE * (textHash2 - text.charAt(i - 1) * h2) + text.charAt(i + m - 1)) % MOD2;
            
            if (textHash1 < 0) textHash1 += MOD1;
            if (textHash2 < 0) textHash2 += MOD2;
            
            // Check if both hashes match
            if (patternHash1 == textHash1 && patternHash2 == textHash2) {
                if (verifyMatch(text, pattern, i)) {
                    occurrences.add(i);
                }
            }
        }
        
        return occurrences;
    }
    
    private static boolean verifyMatch(String text, String pattern, int start) {
        for (int i = 0; i < pattern.length(); i++) {
            if (text.charAt(start + i) != pattern.charAt(i)) {
                return false;
            }
        }
        return true;
    }
    
    /**
     * Helper class for multiple pattern search results
     */
    static class PatternMatch {
        String pattern;
        int position;
        
        PatternMatch(String pattern, int position) {
            this.pattern = pattern;
            this.position = position;
        }
        
        @Override
        public String toString() {
            return "Pattern '" + pattern + "' found at position " + position;
        }
    }
    
    /**
     * Find longest common substring using Rabin-Karp
     * 
     * Uses binary search on length + Rabin-Karp for checking
     */
    public static String longestCommonSubstringRabinKarp(String s1, String s2) {
        if (s1 == null || s2 == null || s1.length() == 0 || s2.length() == 0) {
            return "";
        }
        
        int minLen = Math.min(s1.length(), s2.length());
        int left = 1, right = minLen;
        String result = "";
        
        while (left <= right) {
            int mid = left + (right - left) / 2;
            String common = findCommonSubstringOfLength(s1, s2, mid);
            
            if (common != null) {
                result = common;
                left = mid + 1;  // Try longer substring
            } else {
                right = mid - 1;  // Try shorter substring
            }
        }
        
        return result;
    }
    
    private static String findCommonSubstringOfLength(String s1, String s2, int len) {
        // Generate all substrings of s1 with length 'len' and their hashes
        for (int i = 0; i <= s1.length() - len; i++) {
            String substr = s1.substring(i, i + len);
            int hash = calculateHash(substr, len);
            
            // Check if this substring exists in s2
            for (int j = 0; j <= s2.length() - len; j++) {
                String s2Substr = s2.substring(j, j + len);
                if (calculateHash(s2Substr, len) == hash && substr.equals(s2Substr)) {
                    return substr;
                }
            }
        }
        return null;
    }
    
    public static void main(String[] args) {
        System.out.println("=== Rabin-Karp Algorithm ===\n");
        
        String text = "GEEKS FOR GEEKS";
        String pattern = "GEEK";
        
        List<Integer> positions = rabinKarpSearch(text, pattern);
        System.out.println("Text: " + text);
        System.out.println("Pattern: " + pattern);
        System.out.println("Found at positions: " + positions);
        
        System.out.println("\n=== Multiple Pattern Search ===");
        String[] patterns = {"GEEK", "FOR", "KS"};
        List<PatternMatch> results = rabinKarpMultiplePatterns(text, patterns);
        for (PatternMatch match : results) {
            System.out.println(match);
        }
        
        System.out.println("\n=== Double Hash (Reduced Collisions) ===");
        List<Integer> doubleHashResults = rabinKarpDoubleHash(text, pattern);
        System.out.println("Found at positions: " + doubleHashResults);
        
        System.out.println("\n✅ Rabin-Karp Benefits:");
        System.out.println("1. Average O(n+m) time complexity");
        System.out.println("2. Can find multiple patterns efficiently");
        System.out.println("3. Rolling hash allows O(1) hash updates");
        System.out.println("4. Good for plagiarism detection");
    }
}

/**
 * KEY POINTS:
 * 
 * 1. Rolling Hash: Update hash in O(1) by removing leftmost, adding rightmost
 * 2. Hash Collisions: Always verify matches character-by-character
 * 3. Prime Modulus: Use prime number to reduce collisions
 * 4. Double Hashing: Use two hash functions to reduce false positives
 * 5. Applications: Text search, plagiarism detection, DNA sequence matching
 */

