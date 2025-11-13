# Single Responsibility Principle (SRP) - One Job Per Class

## 🎯 Mental Model

**Think of SRP as a Restaurant Staff**

- **Chef** cooks food (one job)
- **Waiter** serves customers (one job)
- **Cashier** handles payments (one job)
- Each person has ONE clear responsibility

If one person tries to do everything (cook, serve, handle payments), they become overwhelmed and make mistakes!

## 📚 Core Concept

**SRP = One Reason to Change**

A class should have only one reason to change. It should have only one job or responsibility.

## 🧠 Memory Aids

- **"SRP = Single Responsibility = One Job"**
- **"One reason to change"**
- **"Chef cooks, Waiter serves"**
- **"Do one thing, do it well"**

## 🎨 Visual Representation

```
❌ BAD: One class doing everything
┌─────────────────────────────┐
│      Employee Class         │
│  - Calculate salary         │
│  - Save to database         │
│  - Send email               │
│  - Generate report          │
│  - Print paycheck           │
└─────────────────────────────┘
     ↑
     Too many responsibilities!

✅ GOOD: Separated responsibilities
┌──────────────┐  ┌──────────────┐  ┌──────────────┐
│ SalaryCalc   │  │ EmployeeRepo │  │ EmailService │
│ - Calculate  │  │ - Save       │  │ - Send email │
└──────────────┘  └──────────────┘  └──────────────┘
```

## 🔑 Key Points

1. **One Responsibility**: Each class should do one thing
2. **One Reason to Change**: If requirements change, only one class needs modification
3. **High Cohesion**: Related functionality grouped together
4. **Low Coupling**: Classes are independent

## 🎯 When to Apply

- ✅ When a class has multiple reasons to change
- ✅ When a class is doing too many things
- ✅ When you can't name the class clearly (it does too much)
- ✅ When methods in a class are unrelated

## 🚫 Common Violations

- ❌ God Object: Class that does everything
- ❌ Mixed Concerns: Business logic + data access + presentation
- ❌ Utility Classes: Classes with unrelated methods

## 💡 Real-World Example

**Bad**: `User` class that handles:
- User data (name, email)
- Database operations (save, load)
- Email sending (welcome email)
- Validation (check email format)
- Logging (log user actions)

**Good**: Separate classes:
- `User` - just data
- `UserRepository` - database operations
- `EmailService` - email sending
- `UserValidator` - validation
- `UserLogger` - logging

## 🚫 Common Interview Questions

1. **What is SRP?** → "One class, one responsibility, one reason to change"
2. **How do you identify SRP violations?** → "Class has multiple reasons to change, does unrelated things"
3. **What are the benefits?** → "Easier to maintain, test, understand, and modify"

