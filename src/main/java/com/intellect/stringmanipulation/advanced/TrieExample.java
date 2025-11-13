package com.intellect.stringmanipulation.advanced;

import java.util.HashMap;
import java.util.Map;

/**
 * TRIE (Prefix Tree) EXAMPLE
 * 
 * Analogy: Dictionary tree - words share common prefixes
 * 
 * Time Complexity:
 * - Insert: O(m) where m = word length
 * - Search: O(m) where m = word length
 * - Prefix search: O(m) where m = prefix length
 * 
 * Space Complexity: O(ALPHABET_SIZE * N * M) where N = number of words, M = average length
 */
public class TrieExample {
    
    static class TrieNode {
        Map<Character, TrieNode> children;
        boolean isEndOfWord;
        
        TrieNode() {
            this.children = new HashMap<>();
            this.isEndOfWord = false;
        }
    }
    
    static class Trie {
        private TrieNode root;
        
        public Trie() {
            this.root = new TrieNode();
        }
        
        // Insert word into trie
        public void insert(String word) {
            TrieNode current = root;
            
            for (char c : word.toCharArray()) {
                current.children.putIfAbsent(c, new TrieNode());
                current = current.children.get(c);
            }
            
            current.isEndOfWord = true;
        }
        
        // Search for complete word
        public boolean search(String word) {
            TrieNode current = root;
            
            for (char c : word.toCharArray()) {
                if (!current.children.containsKey(c)) {
                    return false;
                }
                current = current.children.get(c);
            }
            
            return current.isEndOfWord;
        }
        
        // Check if prefix exists
        public boolean startsWith(String prefix) {
            TrieNode current = root;
            
            for (char c : prefix.toCharArray()) {
                if (!current.children.containsKey(c)) {
                    return false;
                }
                current = current.children.get(c);
            }
            
            return true;
        }
    }
    
    public static void main(String[] args) {
        Trie trie = new Trie();
        
        trie.insert("apple");
        trie.insert("app");
        trie.insert("application");
        trie.insert("apply");
        
        System.out.println("Search 'app': " + trie.search("app"));  // true
        System.out.println("Search 'apple': " + trie.search("apple"));  // true
        System.out.println("Search 'appl': " + trie.search("appl"));  // false (not complete word)
        System.out.println("Starts with 'app': " + trie.startsWith("app"));  // true
        System.out.println("Starts with 'ban': " + trie.startsWith("ban"));  // false
        
        System.out.println("\n✅ Trie Benefits:");
        System.out.println("1. Fast prefix search");
        System.out.println("2. Efficient for autocomplete");
        System.out.println("3. Space efficient for common prefixes");
    }
}

/**
 * KEY POINTS:
 * 
 * 1. Tree structure for strings
 * 2. Common prefixes share nodes
 * 3. Fast prefix search
 * 4. Used in autocomplete, spell checkers
 */

