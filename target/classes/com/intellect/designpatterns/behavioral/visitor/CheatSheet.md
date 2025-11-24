# Visitor Pattern - Quick Reference Cheat Sheet

## 🎯 Core Definition

**Visitor = Separates Operations from Structure**

Represents an operation to be performed on elements of an object structure. Lets you define new operations without changing the classes of the elements.

## 🧠 Memory Aids

- **"Visitor = Operations separated from structure"**
- **"Double dispatch"** - visitor + element type
- **"accept() and visit()"**

## 📊 Structure

```
Element → accept(Visitor) → Visitor.visit(Element)
```

## ✅ When to Use

- ✅ Need to add operations without modifying structure
- ✅ Structure is stable, operations vary
- ✅ Need type-safe operations
- ✅ Operations on complex structure

## 🚫 When NOT to Use

- ❌ Structure changes frequently
- ❌ Operations are simple
- ❌ Over-engineering

## 🔑 Key Points

1. **Double Dispatch**: Visitor + element type determine operation
2. **Separation**: Operations separated from structure
3. **Type-Safe**: Visitor methods for each element type
4. **Open/Closed**: Open for extension, closed for modification

## 💡 Common Mistakes

1. **Modifying structure**: Visitor shouldn't modify structure
2. **Breaking encapsulation**: Visitor needs access to element internals
3. **Complex visitor interface**: Too many visit methods

