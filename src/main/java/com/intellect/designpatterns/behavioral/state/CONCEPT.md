# State Pattern - Traffic Light States

## 🎯 Mental Model

**Think of State Pattern as a Traffic Light**

- Traffic light has states: Red, Yellow, Green
- Each state has different behavior (what happens when you press button)
- Light transitions between states (Red → Green → Yellow → Red)
- Behavior changes based on current state // Object behaviour changes with state, state specific behaviour // object alters it's behaviour when state changes, appearing as if the object changed its class
different behaviour per state

## 📚 Core Concept

**State = Object Behavior Changes with State = State-Specific Behavior**

Allows an object to alter its behavior when its internal state changes, appearing as if the object changed its class. Key is to replace if - else withn polymorphism

## 🧠 Memory Aids

- **"State = Behavior changes with state"** - different behavior per state
- **"Traffic light"** - Red, Yellow, Green states
- **"State machine"** - transitions between states
- **"Replace if-else with polymorphism"**

## 🎨 Visual Representation

```
        Context
          │
          │ state.handle()
          ▼
    ┌─────────────┐
    │   State     │
    └──────┬──────┘
           │
      ┌────┴────┐
      │         │
   State A   State B
   (Red)     (Green)
      │         │
      └────┬────┘
           │
      Transition
```

## 🔑 When to Use

- ✅ When object behavior depends on state
- ✅ When you have many state-dependent conditionals
- ✅ When state transitions are well-defined
- ✅ When you want to avoid large if-else chains
- ✅ When state-specific behavior is complex

## 💡 Real-World Examples

- **Vending Machine**: Idle, HasMoney, Dispensing states
- **Document States**: Draft, Review, Published
- **Game Character**: Idle, Walking, Running, Jumping
- **Order Processing**: Pending, Processing, Shipped, Delivered

## 🆚 State vs Strategy

- **State**: Behavior changes with internal state
- **Strategy**: Behavior selected externally

