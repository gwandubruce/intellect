# Liskov Substitution Principle (LSP) - Substitutability

## 🎯 Mental Model

**Think of LSP as "Substitutability"**

- If you have a parent class reference, you should be able to substitute any child class
- Child must work anywhere parent is used
- Like a remote control - if it works with TV, it should work with any TV brand

## 📚 Core Concept

**LSP = Substitutability**

Objects of a superclass should be replaceable with objects of its subclasses without breaking the application.

## 🧠 Memory Aids

- **"LSP = Liskov Substitution = Substitutability"**
- **"Child must work anywhere parent is used"**
- **"Substitutability"** - can swap parent with child
- **"Contract compliance"** - child must honor parent's contract

## 🎯 Key Points

1. **Substitutability**: Child can replace parent
2. **Contract**: Child must honor parent's contract
3. **Preconditions**: Child can't strengthen preconditions
4. **Postconditions**: Child can't weaken postconditions
5. **Invariants**: Child must preserve parent's invariants

## 💡 Real-World Example

**Bad**: Square extends Rectangle but violates contract (width/height must be equal)
**Good**: Both implement Shape interface, maintain their own contracts

