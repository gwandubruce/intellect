# Strategy Pattern - Payment Methods

## 🎯 Mental Model

**Think of Strategy Pattern as Payment Methods**

- Different ways to pay (cash, card, PayPal)
- Same action (pay), different strategies
- Can switch strategies at runtime
- Like choosing payment method at checkout

## 📚 Core Concept

**Strategy = Family of Algorithms, Interchangeable**

Defines a family of algorithms, encapsulates each one, and makes them interchangeable.

## 🧠 Memory Aids

- **"Strategy = Payment methods"** - different ways to do same thing
- **"Algorithm family"** - group of related algorithms
- **"Interchangeable"** - can swap at runtime
- **"Encapsulate algorithms"**

## 🎨 Visual Representation

```
        Context
          │
          │ uses
          ▼
    ┌─────────────┐
    │  Strategy   │  ← Interface
    │  Interface  │
    └──────┬──────┘
           │
    ┌──────┼──────┐
    │      │      │
┌───┴──┐ ┌─┴──┐ ┌┴───┐
│Strat1│ │Strat│ │Strat│  ← Concrete strategies
│egy A │ │egy B│ │egy C│
└──────┘ └────┘ └────┘
```

## 🔑 When to Use

- ✅ When you have multiple ways to do something
- ✅ When you want to switch algorithms at runtime
- ✅ When you want to avoid if/else or switch statements
- ✅ When algorithms should be interchangeable

## 💡 Real-World Examples

- Payment processing (credit card, PayPal, Bitcoin)
- Sorting algorithms (quick sort, merge sort)
- Compression algorithms (zip, rar, 7z)

