# Single Responsibility Principle - Quick Reference

## 🎯 Core Definition

**SRP = One Class, One Responsibility, One Reason to Change**

A class should have only one reason to change.

## 🧠 Memory Aids

- **"SRP = Single Responsibility = One Job"**
- **"One reason to change"**
- **"Chef cooks, Waiter serves"**
- **"Do one thing, do it well"**

## ✅ Checklist

- [ ] Class has one clear responsibility
- [ ] Class name clearly indicates its purpose
- [ ] Only one reason to change
- [ ] High cohesion (related methods together)
- [ ] Low coupling (independent of other classes)

## 🚫 Red Flags

- ❌ Class name is vague (Manager, Handler, Processor)
- ❌ Class has multiple unrelated methods
- ❌ Class needs to change for multiple reasons
- ❌ Can't describe class purpose in one sentence
- ❌ Methods are unrelated to each other

## 💡 Quick Test

**Ask yourself:**
1. What does this class do? (Should be one clear answer)
2. Why would this class change? (Should be one reason)
3. Can I name this class clearly? (Should be obvious)

## 🔄 Refactoring Pattern

```
Before (Bad):
┌─────────────────┐
│  GodClass       │
│  - method1()    │
│  - method2()    │
│  - method3()    │
│  - method4()    │
└─────────────────┘

After (Good):
┌──────┐  ┌──────┐  ┌──────┐
│Class1│  │Class2│  │Class3│
│-m1() │  │-m2() │  │-m3() │
└──────┘  └──────┘  └──────┘
```

## 📝 Interview Answer Template

**"What is SRP?"**

1. **Definition**: "Single Responsibility Principle states that a class should have only one reason to change."

2. **Analogy**: "Like a restaurant - chef cooks, waiter serves, each has one job."

3. **Benefits**: "Easier to maintain, test, understand, and modify."

4. **Example**: "User class should only hold data, not handle database, email, validation."

## 🎓 Key Points

- One responsibility per class
- One reason to change
- High cohesion
- Low coupling
- Clear naming

