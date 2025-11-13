# Encapsulation - The Safe Deposit Box Concept

## 🎯 Mental Model

**Think of Encapsulation as a Safe Deposit Box at a bank.**

- You have valuable items (data) inside
- The bank controls access (access modifiers)
- You can't just walk in and grab items - you need proper procedures (getters/setters)
- The bank decides what's visible and what's hidden (data hiding)

## 📚 Core Concept

**Encapsulation = Data Hiding + Controlled Access**

Encapsulation bundles data (variables) and methods (functions) that operate on that data into a single unit (class), and restricts direct access to some of the object's components.

## 🧠 Memory Aids

- **"Enclose + Capsule"** = Encapsulation = Wrapping data in a protective capsule
- **"Private = Personal"** = Private members are personal to the class
- **"Public = Public"** = Public methods are the interface to the world
- **"Getter/Setter = Gatekeeper"** = They control who gets in and out

## 🎨 Visual Representation

```
┌─────────────────────────────────────┐
│         Class: BankAccount          │
│                                     │
│  ┌───────────────────────────────┐ │
│  │  Private: balance = 1000      │ │  ← Hidden data (safe deposit box)
│  └───────────────────────────────┘ │
│                                     │
│  ┌───────────────────────────────┐ │
│  │  Public: getBalance()         │ │  ← Controlled access (bank teller)
│  │  Public: deposit(amount)      │ │
│  │  Public: withdraw(amount)     │ │
│  └───────────────────────────────┘ │
│                                     │
│  Access from outside:               │
│  account.getBalance() ✅            │
│  account.balance ❌                 │  ← Direct access denied!
└─────────────────────────────────────┘
```

## 🔑 Key Principles

1. **Data Hiding**: Make fields private to prevent direct access
2. **Controlled Access**: Provide public methods (getters/setters) to access data
3. **Validation**: Add business logic in setters to ensure data integrity
4. **Abstraction**: Hide implementation details from users

## 📊 Access Modifiers (From Most Restrictive to Least)

| Modifier | Visibility | Memory Aid |
|----------|-----------|------------|
| `private` | Same class only | "Personal diary" |
| `protected` | Same package + subclasses | "Family secret" |
| `package-private` (default) | Same package | "Office secret" |
| `public` | Everywhere | "Public announcement" |

## 🎯 When to Use Encapsulation

- ✅ **Always!** It's a fundamental OOP principle
- ✅ When you need to protect data integrity
- ✅ When you want to add validation logic
- ✅ When you need to change implementation without affecting users
- ✅ When you want to control how data is accessed/modified

## 🚫 Common Interview Questions

1. **What is encapsulation?** → "Bundling data and methods, hiding internal details"
2. **Why use private fields?** → "To protect data integrity and control access"
3. **What's the difference between private and public?** → "Private = hidden, Public = accessible"
4. **Why use getters/setters instead of public fields?** → "To add validation, logging, or change implementation later"

## 💡 Real-World Analogy

**Bank Account Example:**
- You can't directly change your bank balance (private field)
- You must use deposit/withdraw methods (public methods)
- The bank validates transactions (business logic in methods)
- You see your balance through a statement (getter method)

