# Flyweight Pattern - Quick Reference Cheat Sheet

## 🎯 Core Definition

**Flyweight = Share Objects to Reduce Memory**

Uses sharing to support large numbers of fine-grained objects efficiently by sharing intrinsic state.

## 🧠 Memory Aids

- **"Flyweight = Share objects"**
- **"Character pool"** - same 'A' object used everywhere
- **"Intrinsic vs Extrinsic"**

## 📊 Structure

```
FlyweightFactory → Flyweight (intrinsic) → Client (extrinsic)
```

## ✅ When to Use

- ✅ Large number of similar objects
- ✅ Object creation is expensive
- ✅ Memory usage is a concern
- ✅ Objects have shared intrinsic state

## 🚫 When NOT to Use

- ❌ Small number of objects
- ❌ Objects are all unique
- ❌ Over-engineering

## 🔑 Key Points

1. **Intrinsic State**: Shared, immutable
2. **Extrinsic State**: Unique, passed as parameters
3. **Factory**: Manages flyweight pool
4. **Memory Efficient**: Shares objects

## ⚠️ Important

- **Shallow Copy**: References point to same objects
- **Deep Copy**: Complete independent copy (usually needed)

