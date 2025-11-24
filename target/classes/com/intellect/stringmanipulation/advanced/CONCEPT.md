# Advanced String Algorithms

## 🎯 Algorithms Covered

### KMP (Knuth-Morris-Pratt)
**Analogy: Smart reading - skip characters we know don't match**
- Builds LPS (Longest Proper Prefix which is also Suffix) array
- Skips unnecessary character comparisons
- Time: O(n + m) where n = text, m = pattern

### Rabin-Karp
**Analogy: Rolling hash - compute hash as window slides**
- Uses rolling hash function
- Quick hash check, verify if match
- Time: O(n + m) average, O(nm) worst case

### Trie (Prefix Tree)
**Analogy: Dictionary tree - words share common prefixes**
- Tree structure for strings
- Efficient prefix search
- Time: O(m) for search/insert where m = string length

## 🔑 When to Use

- **KMP**: Pattern matching in text, repeated patterns
- **Rabin-Karp**: Multiple pattern search, plagiarism detection
- **Trie**: Autocomplete, spell checker, IP routing

