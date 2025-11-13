# String Manipulation Techniques - The Toolbox

## 🎯 Mental Models

### Two Pointers Technique
**Analogy: Two people walking from opposite ends meeting in middle**
- Left and right pointers
- Move towards each other
- Used for: Palindromes, reversing, two-sum

### Sliding Window
**Analogy: Moving window frame over string**
- Fixed or variable size window
- Slide over the string
- Used for: Substring problems, longest/shortest

### Frequency Counting
**Analogy: Counting votes - tally each character's occurrences**
- HashMap or array to count frequencies
- Used for: Anagrams, character frequency

## 📊 Pattern Recognition Guide

| Problem Type | Technique | Example |
|--------------|-----------|---------|
| Palindrome | Two Pointers | "racecar" |
| Longest substring | Sliding Window | "abcabcbb" → "abc" |
| Anagram | Frequency Counting | "listen" vs "silent" |
| Valid parentheses | Stack | "()[]{}" |
| Pattern matching | KMP/Rabin-Karp | Find "abc" in "ababcabc" |

## 🔑 Key Techniques

1. **Two Pointers**: O(n) time, O(1) space
2. **Sliding Window**: O(n) time, O(k) space (window size)
3. **Frequency Counting**: O(n) time, O(k) space (unique chars)
4. **Stack**: O(n) time, O(n) space

## 💡 Memory Aids

- **Two Pointers** = "Converging from ends"
- **Sliding Window** = "Moving frame"
- **Frequency** = "Count occurrences"
- **Stack** = "LIFO for matching"

