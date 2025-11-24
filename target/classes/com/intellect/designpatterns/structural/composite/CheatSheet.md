# Composite Pattern - Quick Reference Cheat Sheet

## 🎯 Core Definition

**Composite = Treat Individual and Group Uniformly**

Composes objects into tree structures to represent part-whole hierarchies. Lets clients treat individual objects and compositions uniformly.

## 🧠 Memory Aids

- **"Composite = Tree structure"**
- **"File system"** - files and folders treated the same
- **"Uniform interface"**

## 📊 Structure

```
Component → Leaf, Composite
```

## ✅ When to Use

- ✅ Part-whole hierarchies
- ✅ Want uniform treatment
- ✅ Tree structure
- ✅ Recursive composition

## 🚫 When NOT to Use

- ❌ No tree structure
- ❌ Leaf and composite are very different
- ❌ Over-engineering

## 🔑 Key Points

1. **Uniform Interface**: Same operations on leaf and composite
2. **Recursive Composition**: Composite can contain composites
3. **Tree Structure**: Natural tree representation
4. **Client Simplicity**: Client doesn't know type

## 💡 Common Mistakes

1. **Different interfaces**: Leaf and composite should have same interface
2. **No recursive operations**: Should support recursive operations
3. **Type checking**: Client shouldn't need to check type

