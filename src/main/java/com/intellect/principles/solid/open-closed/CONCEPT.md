# Open/Closed Principle (OCP) - Open for Extension, Closed for Modification

## 🎯 Mental Model

**Think of OCP as a LEGO Set**

- Base blocks are **closed for modification** (you don't change the blocks)
- But you can **extend** by adding new blocks (new features)
- You build new things without breaking existing structures

## 📚 Core Concept

**OCP = Open for Extension, Closed for Modification**

Software entities should be open for extension but closed for modification. Add new functionality without changing existing code.

## 🧠 Memory Aids

- **"OCP = Open for Extension, Closed for Modification"**
- **"Add features without breaking existing code"**
- **"LEGO blocks"** - extend without modifying base blocks
- **"Plugin architecture"** - add plugins without changing core

## 🎨 Visual Representation

```
❌ BAD: Modify existing code
┌──────────────┐
│  Calculator  │  ← Must modify this to add new operation
│  + add()     │
│  + subtract()│
└──────────────┘

✅ GOOD: Extend without modifying
┌──────────────┐
│  Calculator  │  ← Closed for modification
│  + calculate()│
└──────┬───────┘
       │
   ┌───┴────┬────────┬────────┐
   │        │        │        │
┌──┴──┐ ┌──┴──┐ ┌──┴──┐ ┌──┴──┐
│ Add │ │Sub  │ │Mult │ │Div  │  ← Open for extension
└─────┘ └─────┘ └─────┘ └─────┘
```

## 🔑 Key Points

1. **Closed for Modification**: Don't change existing, working code
2. **Open for Extension**: Add new features through inheritance/interfaces
3. **Use Abstractions**: Interfaces and abstract classes enable extension
4. **Strategy Pattern**: Common way to implement OCP

## 🎯 When to Apply

- ✅ When you need to add new features frequently
- ✅ When modifying existing code is risky
- ✅ When you want to avoid breaking existing functionality
- ✅ When you need plugin-like architecture

## 💡 Real-World Example

**Bad**: Add new payment method requires modifying existing code
**Good**: Add new payment method by implementing interface, no existing code changes

