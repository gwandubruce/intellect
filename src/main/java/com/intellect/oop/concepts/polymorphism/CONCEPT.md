# Polymorphism - One Remote, Many Devices

## 🎯 Mental Model

**Think of Polymorphism as One Universal Remote Control.**

- One remote (interface/reference) can control TV, AC, DVD player (different objects)
- Same button (method call) does different things depending on device (object type)
- You don't need to know which device it is - just press the button!

## 📚 Core Concept

**Polymorphism = Many Forms**

The ability of an object to take many forms. Same interface, different implementations.

## 🧠 Memory Aids

- **"Poly (many) + Morph (form)"** = Many forms
- **"One interface, many implementations"**
- **"Same method call, different behavior"**
- **"Runtime decision"** = Which implementation to use is decided at runtime

## 🎨 Visual Representation

```
        ┌─────────────────┐
        │   Animal ref    │  ← One reference
        └────────┬────────┘
                 │
        ┌────────┼────────┐
        │        │        │
    ┌───┴───┐ ┌─┴──┐ ┌───┴───┐
    │  Dog  │ │Cat │ │  Bird │  ← Different objects
    └───┬───┘ └─┬──┘ └───┬───┘
        │       │        │
        └───┬───┴───┬────┘
            │       │
    animal.makeSound()  ← Same call
            │
    ┌───────┼───────┐
    │       │       │
  "Woof"  "Meow"  "Tweet"  ← Different behaviors!
```

## 🔑 Types of Polymorphism

### 1. **Compile-Time Polymorphism (Method Overloading)**
- Same method name, different parameters
- Resolved at compile time
- Example: `add(int, int)` vs `add(double, double)`

### 2. **Runtime Polymorphism (Method Overriding)**
- Same method signature, different implementations
- Resolved at runtime
- Example: `Animal.makeSound()` - Dog barks, Cat meows

## 🎯 When to Use Polymorphism

- ✅ When you have multiple implementations of same interface
- ✅ When you want flexibility to swap implementations
- ✅ When you want to write code that works with base type
- ✅ When you need runtime behavior selection

## 💡 Real-World Analogy

**Payment Processing:**
- Interface: `PaymentMethod`
- Implementations: `CreditCard`, `PayPal`, `BankTransfer`
- Same method: `processPayment(amount)`
- Different behavior: Each processes payment differently

## 🚫 Common Interview Questions

1. **What is polymorphism?** → "Ability to take many forms, same interface different implementations"
2. **Types of polymorphism?** → "Compile-time (overloading) and Runtime (overriding)"
3. **Difference between overloading and overriding?** → "Overloading = same name different params, Overriding = same signature different implementation"

