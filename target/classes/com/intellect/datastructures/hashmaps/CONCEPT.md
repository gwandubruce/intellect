# HashMap - The Library Catalog

## 🎯 Mental Model

**Think of HashMap as a Library Catalog System**

- Book title (key) → Shelf location (value)
- Hash function = Catalog system that finds shelf quickly
- Buckets = Different shelves in library
- Collision = Two books map to same shelf (handled by chaining)

## 📚 Core Concept

**HashMap = Key-Value Pairs with Fast Lookup**

Stores key-value pairs, provides O(1) average time for get/put operations.

## 🧠 Memory Aids

- **"Library catalog"** - key (title) → value (location)
- **"Hash function"** - finds the right shelf quickly
- **"Buckets"** - different shelves
- **"Collision"** - two books on same shelf (chaining)

## 🎨 Visual Representation

```
HashMap Structure:

Key → Hash Function → Bucket Index → Bucket
"John" → hash("John") → 3 → [Node("John", 25) → Node("Jane", 30)]

Collision Handling (Chaining):
Bucket 3: [Node("John", 25) → Node("Jane", 30)]
          (Two keys hash to same bucket, stored as linked list)
```

## 📊 Time Complexity

| Operation | Average | Worst Case | Explanation |
|-----------|---------|------------|-------------|
| get(key) | O(1) | O(n) | Hash to bucket, traverse chain if collision |
| put(key, value) | O(1) | O(n) | Hash to bucket, add to chain |
| remove(key) | O(1) | O(n) | Hash to bucket, remove from chain |
| containsKey(key) | O(1) | O(n) | Same as get |

## 🔑 Internal Working

1. **Hash Function**: Converts key to integer (hash code)
2. **Bucket Index**: hash % bucket_count
3. **Collision Resolution**: Chaining (linked list in each bucket)
4. **Load Factor**: When to resize (default 0.75)
5. **Resizing**: Doubles buckets when load factor exceeded

## 💡 When to Use

- ✅ Key-value lookups
- ✅ Fast access by key
- ✅ When order doesn't matter
- ✅ Unique keys

