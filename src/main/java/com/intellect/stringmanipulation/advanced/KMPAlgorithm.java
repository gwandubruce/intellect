package com.intellect.stringmanipulation.advanced;

/**
 * KMP (Knuth-Morris-Pratt) Algorithm - Efficient Pattern Matching
 * 
 * Analogy: Smart reading - skip characters we know don't match
 * 
 * Problem: Find pattern in text efficiently
 * 
 * Time Complexity: O(n + m) where n = text length, m = pattern length
 * Space Complexity: O(m) for LPS array
 * 
 * Key Insight: Don't re-check characters we've already matched
 */
public class KMPAlgorithm {
    
    // Build Longest Proper Prefix which is also Suffix (LPS) array
    private static int[] buildLPS(String pattern) {
        int m = pattern.length();
        int[] lps = new int[m];
        int len = 0;  // Length of previous longest prefix suffix
        int i = 1;
        
        lps[0] = 0;  // LPS[0] is always 0
        
        while (i < m) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = lps[len - 1];  // Don't increment i
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }
        
        return lps;
    }
    
    // KMP search algorithm
    public static int kmpSearch(String text, String pattern) {
        int n = text.length();
        int m = pattern.length();
        
        if (m == 0) return 0;
        if (n < m) return -1;
        
        int[] lps = buildLPS(pattern);
        
        int i = 0;  // Index for text
        int j = 0;  // Index for pattern
        
        while (i < n) {
            if (text.charAt(i) == pattern.charAt(j)) {
                i++;
                j++;
            }
            
            if (j == m) {
                // Pattern found at index (i - j)
                return i - j;
            } else if (i < n && text.charAt(i) != pattern.charAt(j)) {
                // Mismatch after j matches
                if (j != 0) {
                    j = lps[j - 1];  // Don't match lps[0..lps[j-1]] characters
                } else {
                    i++;
                }
            }
        }
        
        return -1;  // Pattern not found
    }
    
    // Find all occurrences
    public static void findAllOccurrences(String text, String pattern) {
        int n = text.length();
        int m = pattern.length();
        
        if (m == 0 || n < m) {
            System.out.println("Pattern not found");
            return;
        }
        
        int[] lps = buildLPS(pattern);
        int i = 0, j = 0;
        
        System.out.println("Pattern found at indices:");
        while (i < n) {
            if (text.charAt(i) == pattern.charAt(j)) {
                i++;
                j++;
            }
            
            if (j == m) {
                System.out.print((i - j) + " ");
                j = lps[j - 1];  // Continue searching
            } else if (i < n && text.charAt(i) != pattern.charAt(j)) {
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i++;
                }
            }
        }
        System.out.println();
    }
    
    public static void main(String[] args) {
        String text = "ABABDABACDABABCABCABAB";
        String pattern = "ABABCABAB";
        
        int index = kmpSearch(text, pattern);
        if (index != -1) {
            System.out.println("Pattern found at index: " + index);
        } else {
            System.out.println("Pattern not found");
        }
        
        System.out.println("\nAll occurrences:");
        findAllOccurrences(text, "ABAB");
        
        System.out.println("\n✅ KMP Benefits:");
        System.out.println("1. O(n + m) time complexity");
        System.out.println("2. Doesn't re-check characters");
        System.out.println("3. Efficient for repeated patterns");
    }
}

/**
 * KEY POINTS:
 * 
 * 1. Builds LPS array to skip unnecessary comparisons
 * 2. When mismatch occurs, uses LPS to skip ahead
 * 3. Much faster than naive O(n*m) approach
 * 4. Used in text editors, search engines
 */

