# Strategy Pattern - Quick Reference Cheat Sheet

## 🎯 Core Definition

**Strategy = Family of Algorithms = Interchangeable Behaviors**

Defines a family of algorithms, encapsulates each one, and makes them interchangeable. Strategy lets the algorithm vary independently from clients that use it.

## 🧠 Memory Aids

- **"Strategy = Different ways to do same thing"**
- **"Payment methods"** - credit card, PayPal, cash
- **"Algorithm selection"**

## 📊 Structure

```
Context → Strategy Interface → Concrete Strategies
```

## ✅ When to Use

- ✅ Multiple ways to perform a task
- ✅ Want to switch algorithms at runtime
- ✅ Want to avoid if-else chains
- ✅ Algorithms should be interchangeable

## 🚫 When NOT to Use

- ❌ Only one algorithm
- ❌ Algorithms are simple
- ❌ Over-engineering

## 🔑 Key Points

1. **Algorithm Encapsulation**: Each strategy encapsulates an algorithm
2. **Interchangeable**: Strategies can be swapped
3. **Runtime Selection**: Choose strategy at runtime
4. **No If-Else**: Replaces conditional logic

## 🆚 Strategy vs State

- **Strategy**: Algorithm selected externally
- **State**: Behavior changes with internal state

