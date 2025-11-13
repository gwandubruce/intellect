# Iterator Pattern - TV Remote Browsing Channels

## 🎯 Mental Model

**Think of Iterator Pattern as a TV Remote**

- TV has many channels (collection)
- Remote lets you browse channels one by one (iterator)
- You don't need to know how channels are stored (encapsulation)
- You can go next, previous, or jump to specific channel
- Same remote works with different TVs (polymorphism)

## 📚 Core Concept

**Iterator = Traverse Collection = Access Elements Sequentially**

Provides a way to access elements of a collection sequentially without exposing its underlying representation.

## 🧠 Memory Aids

- **"Iterator = Sequential access"** - one element at a time
- **"TV remote"** - browse channels sequentially
- **"Encapsulation"** - hides collection structure
- **"Polymorphism"** - same interface for different collections

## 🎨 Visual Representation

```
        Client
          │
          │ iterator()
          ▼
    ┌─────────────┐
    │  Collection │
    └──────┬──────┘
           │
           │ Creates
           ▼
    ┌─────────────┐
    │  Iterator   │  ← Sequential access
    └──────┬──────┘
           │
           │ next(), hasNext()
           ▼
    Elements: [1, 2, 3, 4, 5]
```

## 🔑 When to Use

- ✅ When you want to traverse a collection
- ✅ When you want to hide collection structure
- ✅ When you want to support multiple traversal methods
- ✅ When you want to provide uniform interface for different collections
- ✅ When collection structure may change

## 💡 Real-World Examples

- **Java Collections**: Iterator interface for List, Set, etc.
- **Database Cursors**: Iterate through query results
- **File System**: Iterate through files in directory
- **Tree Traversal**: In-order, pre-order, post-order iterators

## 🆚 Iterator vs for-each Loop

- **Iterator**: More control, can remove elements, custom traversal
- **for-each**: Simpler syntax, less control

