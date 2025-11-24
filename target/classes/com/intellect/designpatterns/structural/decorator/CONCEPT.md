# Decorator Pattern - Adding Toppings to Pizza

## 🎯 Mental Model

**Think of Decorator Pattern as Adding Toppings to Pizza**

- Base pizza (component)
- Add toppings (decorators) one by one
- Each topping adds new behavior/features
- Can combine multiple toppings
- Original pizza remains unchanged

## 📚 Core Concept

**Decorator = Adds Behavior Without Changing Structure**

Allows behavior to be added to individual objects dynamically without affecting other objects of the same class.

## 🧠 Memory Aids

- **"Decorator = Pizza toppings"** - add layers of features
- **"Wrapper pattern"** - wraps and adds functionality
- **"Add features dynamically"**
- **"Composition over inheritance"**

## 🎨 Visual Representation

```
        Component (Pizza)
              │
        ┌─────┴─────┐
        │           │
   Concrete    Decorator (Topping)
   Component   ┌────┴────┐
               │         │
        Concrete    Concrete
        Decorator  Decorator
        (Cheese)   (Pepperoni)
```

## 🔑 When to Use

- ✅ When you need to add features dynamically
- ✅ When you want to avoid subclass explosion
- ✅ When you need to add/remove features at runtime
- ✅ When inheritance is not suitable

## 💡 Real-World Examples

- Java I/O streams (BufferedReader, FileReader)
- GUI components (scrollable, bordered windows)
- Coffee shop (espresso + milk + sugar)

