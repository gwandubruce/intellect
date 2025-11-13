package com.intellect.stringmanipulation.advanced;

import java.util.*;

/**
 * SUFFIX ARRAY - Advanced String Data Structure
 * 
 * Suffix Array: Array of all suffixes of a string, sorted lexicographically
 * 
 * Applications:
 * - Longest Common Substring
 * - Longest Repeated Substring
 * - Pattern Matching
 * - String Compression
 * 
 * Time Complexity: O(n log n) construction, O(m log n) search
 * Space Complexity: O(n)
 */
public class SuffixArray {
    
    private String text;
    private int[] suffixArray;
    private int[] lcp;  // Longest Common Prefix array
    
    public SuffixArray(String text) {
        this.text = text;
        this.suffixArray = buildSuffixArray(text);
        this.lcp = buildLCP(text, suffixArray);
    }
    
    /**
     * Build suffix array - O(n log n) using sorting
     */
    private int[] buildSuffixArray(String s) {
        int n = s.length();
        Suffix[] suffixes = new Suffix[n];
        
        // Create suffix objects with index and rank
        for (int i = 0; i < n; i++) {
            suffixes[i] = new Suffix(i, s.charAt(i) - 'a', 
                (i + 1 < n) ? s.charAt(i + 1) - 'a' : -1);
        }
        
        // Sort by first two characters
        Arrays.sort(suffixes);
        
        // Build indices for next iteration
        int[] ind = new int[n];
        for (int k = 4; k < 2 * n; k *= 2) {
            int rank = 0;
            int prevRank = suffixes[0].rank[0];
            suffixes[0].rank[0] = rank;
            ind[suffixes[0].index] = 0;
            
            for (int i = 1; i < n; i++) {
                if (suffixes[i].rank[0] == prevRank && 
                    suffixes[i].rank[1] == suffixes[i - 1].rank[1]) {
                    prevRank = suffixes[i].rank[0];
                    suffixes[i].rank[0] = rank;
                } else {
                    prevRank = suffixes[i].rank[0];
                    suffixes[i].rank[0] = ++rank;
                }
                ind[suffixes[i].index] = i;
            }
            
            // Assign next rank
            for (int i = 0; i < n; i++) {
                int nextIndex = suffixes[i].index + k / 2;
                suffixes[i].rank[1] = (nextIndex < n) ? 
                    suffixes[ind[nextIndex]].rank[0] : -1;
            }
            
            Arrays.sort(suffixes);
        }
        
        int[] result = new int[n];
        for (int i = 0; i < n; i++) {
            result[i] = suffixes[i].index;
        }
        
        return result;
    }
    
    /**
     * Build LCP (Longest Common Prefix) array
     */
    private int[] buildLCP(String s, int[] suffixArray) {
        int n = s.length();
        int[] lcp = new int[n];
        int[] invSuffix = new int[n];
        
        // Build inverse suffix array
        for (int i = 0; i < n; i++) {
            invSuffix[suffixArray[i]] = i;
        }
        
        int k = 0;
        for (int i = 0; i < n; i++) {
            if (invSuffix[i] == n - 1) {
                k = 0;
                continue;
            }
            
            int j = suffixArray[invSuffix[i] + 1];
            
            while (i + k < n && j + k < n && s.charAt(i + k) == s.charAt(j + k)) {
                k++;
            }
            
            lcp[invSuffix[i]] = k;
            
            if (k > 0) k--;
        }
        
        return lcp;
    }
    
    /**
     * Find pattern in text using suffix array - O(m log n)
     */
    public List<Integer> search(String pattern) {
        List<Integer> occurrences = new ArrayList<>();
        int n = text.length();
        int m = pattern.length();
        
        // Binary search for pattern
        int left = 0, right = n - 1;
        int start = -1, end = -1;
        
        // Find leftmost occurrence
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int cmp = compare(text, suffixArray[mid], pattern);
            
            if (cmp == 0) {
                start = mid;
                right = mid - 1;
            } else if (cmp < 0) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        
        if (start == -1) return occurrences;
        
        // Find rightmost occurrence
        left = 0;
        right = n - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int cmp = compare(text, suffixArray[mid], pattern);
            
            if (cmp == 0) {
                end = mid;
                left = mid + 1;
            } else if (cmp < 0) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        
        // Collect all occurrences
        for (int i = start; i <= end; i++) {
            occurrences.add(suffixArray[i]);
        }
        
        return occurrences;
    }
    
    private int compare(String text, int suffixIndex, String pattern) {
        int n = text.length();
        int m = pattern.length();
        int i = 0;
        
        while (suffixIndex + i < n && i < m) {
            if (text.charAt(suffixIndex + i) < pattern.charAt(i)) {
                return -1;
            } else if (text.charAt(suffixIndex + i) > pattern.charAt(i)) {
                return 1;
            }
            i++;
        }
        
        if (i == m) return 0;
        if (suffixIndex + i == n) return -1;
        return 1;
    }
    
    /**
     * Find longest repeated substring
     */
    public String longestRepeatedSubstring() {
        int maxLen = 0;
        int maxIndex = -1;
        
        for (int i = 0; i < lcp.length; i++) {
            if (lcp[i] > maxLen) {
                maxLen = lcp[i];
                maxIndex = suffixArray[i];
            }
        }
        
        if (maxLen == 0) return "";
        return text.substring(maxIndex, maxIndex + maxLen);
    }
    
    /**
     * Find longest common substring between two strings
     */
    public static String longestCommonSubstring(String s1, String s2) {
        // Combine strings with special separator
        String combined = s1 + "#" + s2 + "$";
        SuffixArray sa = new SuffixArray(combined);
        
        int maxLen = 0;
        int maxIndex = -1;
        int n1 = s1.length();
        
        // Find maximum LCP where suffixes come from different strings
        for (int i = 0; i < sa.lcp.length; i++) {
            int idx1 = sa.suffixArray[i];
            int idx2 = sa.suffixArray[i + 1];
            
            if ((idx1 < n1 && idx2 > n1) || (idx1 > n1 && idx2 < n1)) {
                if (sa.lcp[i] > maxLen) {
                    maxLen = sa.lcp[i];
                    maxIndex = Math.min(idx1, idx2);
                }
            }
        }
        
        if (maxLen == 0) return "";
        return combined.substring(maxIndex, maxIndex + maxLen);
    }
    
    /**
     * Get all suffixes
     */
    public String[] getAllSuffixes() {
        String[] suffixes = new String[suffixArray.length];
        for (int i = 0; i < suffixArray.length; i++) {
            suffixes[i] = text.substring(suffixArray[i]);
        }
        return suffixes;
    }
    
    /**
     * Helper class for suffix construction
     */
    static class Suffix implements Comparable<Suffix> {
        int index;
        int[] rank = new int[2];
        
        Suffix(int index, int rank0, int rank1) {
            this.index = index;
            this.rank[0] = rank0;
            this.rank[1] = rank1;
        }
        
        @Override
        public int compareTo(Suffix other) {
            if (this.rank[0] != other.rank[0]) {
                return Integer.compare(this.rank[0], other.rank[0]);
            }
            return Integer.compare(this.rank[1], other.rank[1]);
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Suffix Array ===\n");
        
        String text = "banana";
        SuffixArray sa = new SuffixArray(text);
        
        System.out.println("Text: " + text);
        System.out.println("Suffix Array indices: " + Arrays.toString(sa.suffixArray));
        System.out.println("LCP Array: " + Arrays.toString(sa.lcp));
        
        System.out.println("\nAll suffixes (sorted):");
        String[] suffixes = sa.getAllSuffixes();
        for (int i = 0; i < suffixes.length; i++) {
            System.out.println(sa.suffixArray[i] + ": " + suffixes[i]);
        }
        
        System.out.println("\nSearch for 'ana':");
        List<Integer> positions = sa.search("ana");
        System.out.println("Found at positions: " + positions);
        
        System.out.println("\nLongest repeated substring: " + sa.longestRepeatedSubstring());
        
        System.out.println("\n✅ Suffix Array Benefits:");
        System.out.println("1. Efficient pattern matching: O(m log n)");
        System.out.println("2. Find longest repeated substring");
        System.out.println("3. Find longest common substring");
        System.out.println("4. Used in bioinformatics and text compression");
    }
}

