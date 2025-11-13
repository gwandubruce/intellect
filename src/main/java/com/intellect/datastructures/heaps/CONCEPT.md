# Heaps - The Priority Queue

## 🎯 Mental Model

**Think of Heaps as a Priority Queue**

- Most urgent task at top
- Complete binary tree
- Heap property: Parent ≥ Children (max heap) or Parent ≤ Children (min heap)

## 📚 Core Concept

**Heap = Complete Binary Tree with Heap Property**

A specialized tree-based data structure that satisfies the heap property.

## 🧠 Memory Aids

- **"Priority queue"** - most urgent at top
- **"Complete binary tree"**
- **"Heap property"**

## 📊 Time Complexity

| Operation | Time | Explanation |
|-----------|------|-------------|
| Insert | O(log n) | Bubble up |
| Extract Max/Min | O(log n) | Bubble down |
| Peek | O(1) | Root element |
| Build Heap | O(n) | Bottom-up |

## 🎯 Types

- Min Heap: Parent ≤ Children (smallest at root)
- Max Heap: Parent ≥ Children (largest at root)

