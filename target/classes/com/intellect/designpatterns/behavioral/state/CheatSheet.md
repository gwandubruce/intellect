# State Pattern - Quick Reference Cheat Sheet

## 🎯 Core Definition

**State = Behavior Changes with State**

Allows an object to alter its behavior when its internal state changes. The object will appear to change its class.

## 🧠 Memory Aids

- **"State = Behavior changes with state"**
- **"Vending machine"** - different states, different behavior
- **"State machine"**

## 📊 Structure

```
Context → State → Concrete States
```

## ✅ When to Use

- ✅ Behavior depends on state
- ✅ Have many conditional statements based on state
- ✅ State transitions are complex
- ✅ Want to avoid if-else chains

## 🚫 When NOT to Use

- ❌ Simple state changes
- ❌ States don't affect behavior
- ❌ Over-engineering

## 🔑 Key Points

1. **State-Specific Behavior**: Each state has different behavior
2. **State Transitions**: States can transition to other states
3. **Encapsulation**: State logic in state classes
4. **No If-Else**: Replaces conditional logic

## 🆚 State vs Strategy

- **State**: Behavior changes with internal state
- **Strategy**: Algorithm selected externally

