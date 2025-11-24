# Linked Lists - The Treasure Hunt

## 🎯 Mental Model

**Think of Linked Lists as a Treasure Hunt**

- Each clue points to the next location
- Follow the chain to find all items
- Like following a trail of breadcrumbs

## 📚 Core Concept

**Linked List = Chain of Nodes**

A collection of nodes where each node contains data and a reference to the next node.

## 🧠 Memory Aids

- **"Treasure hunt"** - each clue points to next
- **"Chain of nodes"**
- **"Follow the links"**

## 📊 Time Complexity

| Operation | Time | Explanation |
|-----------|------|-------------|
| Access by index | O(n) | Must traverse from head |
| Search | O(n) | Must check each node |
| Insert at head | O(1) | Just update head |
| Insert at end | O(n) | Must traverse to end |
| Delete | O(n) | Must find node first |

## 🎨 Visual Representation

```
Singly Linked List:
[data|→] → [data|→] → [data|→] → [data|null]
  head                              tail

Doubly Linked List:
[←|data|→] ↔ [←|data|→] ↔ [←|data|→]
```

