# Factory Pattern - The Restaurant Kitchen

## 🎯 Mental Model

**Think of Factory Pattern as a Restaurant Kitchen**

- You order "pizza" (request an object)
- Kitchen (factory) decides which type of pizza to make (creates appropriate object)
- You don't need to know how to make pizza (object creation logic hidden)
- Kitchen handles all the complexity (object creation details)

## 📚 Core Concept

**Factory = Object Creation Without Exposing Creation Logic**

Creates objects without specifying the exact class of object that will be created.

## 🧠 Memory Aids

- **"Factory = Creates objects"**
- **"You order, factory creates"**
- **"Hide creation logic"**
- **"Restaurant kitchen"** - you order, they create

## 🎨 Visual Representation

```
        Client
          │
          │ order("pizza")
          ▼
    ┌─────────────┐
    │   Factory   │  ← Kitchen
    └──────┬──────┘
           │
           │ Creates appropriate object
           ▼
    ┌──────┼──────┐
    │      │      │
  Pizza  Burger  Pasta  ← Different products
```

## 🔑 When to Use

- ✅ When you don't know exact type at compile time
- ✅ When object creation is complex
- ✅ When you want to decouple object creation from usage
- ✅ When you need to support multiple product types

## 💡 Real-World Examples

- UI component creation (Button, TextField based on OS)
- Database driver creation (MySQL, PostgreSQL)
- Payment processor creation (CreditCard, PayPal)

