# Iterator Pattern - Quick Reference Cheat Sheet

## 🎯 Core Definition

**Iterator = Sequential Access to Elements**

Provides a way to access elements of an aggregate object sequentially without exposing its underlying representation.

## 🧠 Memory Aids

- **"Iterator = Sequential access"**
- **"Remote control"** - navigate through collection
- **"hasNext(), next()"**

## 📊 Structure

```
Collection → Iterator → Elements
```

## ✅ When to Use

- ✅ Need to traverse collection
- ✅ Want to hide collection structure
- ✅ Need multiple traversal strategies
- ✅ Want uniform traversal interface

## 🚫 When NOT to Use

- ❌ Simple array/list access
- ❌ Don't need traversal abstraction
- ❌ Over-engineering

## 🔑 Key Points

1. **Sequential Access**: Access elements one by one
2. **Encapsulation**: Hides collection structure
3. **Multiple Iterators**: Can have multiple iterators
4. **Uniform Interface**: Same interface for all collections

## 💡 Common Mistakes

1. **Modifying collection during iteration**: Can cause issues
2. **No hasNext() check**: Should check before next()
3. **State management**: Iterator maintains state

