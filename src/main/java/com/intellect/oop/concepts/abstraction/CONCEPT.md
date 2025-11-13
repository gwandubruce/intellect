# Abstraction - The Car Dashboard Concept

## 🎯 Mental Model

**Think of Abstraction as a Car Dashboard.**

- You use pedals, steering wheel, buttons (interface)
- You don't need to know about engine internals, transmission, etc. (hidden complexity)
- Dashboard shows what you need, hides what you don't (abstraction)

## 📚 Core Concept

**Abstraction = Hiding Complexity + Showing Essentials**

Focus on what an object does, not how it does it. Hide implementation details, expose only necessary interface.

## 🧠 Memory Aids

- **"Abstract = Extract the essential"**
- **"Hide the how, show the what"**
- **"Interface vs Implementation"**
- **"Car dashboard"** = Shows speed, hides engine details

## 🎨 Visual Representation

```
┌─────────────────────────────────────┐
│      USER/CLIENT CODE               │
│                                     │
│  account.deposit(100);  ← Simple!   │
│  account.withdraw(50);              │
└──────────────┬──────────────────────┘
               │
               │ Uses Interface
               ▼
┌─────────────────────────────────────┐
│      ABSTRACTION LAYER              │
│  (What: deposit, withdraw)          │
└──────────────┬──────────────────────┘
               │
               │ Hides Implementation
               ▼
┌─────────────────────────────────────┐
│   IMPLEMENTATION DETAILS            │
│  (How: database, validation,        │
│   logging, transactions, etc.)      │
└─────────────────────────────────────┘
```

## 🔑 Ways to Achieve Abstraction

### 1. **Abstract Classes**
- Cannot be instantiated
- Can have abstract methods (no implementation)
- Can have concrete methods (with implementation)
- Use `abstract` keyword

### 2. **Interfaces**
- Pure contract (all methods abstract by default in Java 7)
- Can have default methods (Java 8+)
- Can have static methods
- Use `interface` keyword

## 🎯 When to Use Abstraction

- ✅ When you want to hide implementation details
- ✅ When multiple classes share common behavior
- ✅ When you want to define a contract
- ✅ When you want flexibility to change implementation

## 💡 Real-World Analogy

**Bank Account:**
- Interface: deposit(), withdraw(), getBalance()
- Implementation: Database operations, validation, logging (hidden)
- User doesn't need to know about SQL, transactions, etc.

## 🚫 Common Interview Questions

1. **What is abstraction?** → "Hiding complexity, showing only essentials"
2. **Difference between abstract class and interface?** → "Abstract class can have implementation, interface is pure contract"
3. **When to use abstract class vs interface?** → "Abstract class for shared code, interface for contract"

