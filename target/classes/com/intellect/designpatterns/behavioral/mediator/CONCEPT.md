# Mediator Pattern - Air Traffic Controller

## 🎯 Mental Model

**Think of Mediator Pattern as an Air Traffic Controller**

- Multiple airplanes (colleagues) need to communicate...pilots want to communicate between themselves to avoid accidents, but they do that via a traffic controller
- Instead of talking directly, they talk through controller (mediator)
- Controller coordinates communication and prevents chaos
- Reduces direct dependencies between airplanes

## 📚 Core Concept

**Mediator = Centralized Communication = Reduces Coupling**  Mediator...centralized communication , reduces coupling

Defines an object that encapsulates how a set of objects interact, promoting loose coupling by keeping objects from referring to each other explicitly.

## 🧠 Memory Aids

- **"Mediator = Central coordinator"** - coordinates communication
- **"Air traffic controller"** - coordinates airplanes
- **"Reduces coupling"** - objects don't know each other
- **"Single point of communication"**

## 🎨 Visual Representation

```
    Without Mediator          With Mediator
    ┌─────┐    ┌─────┐      ┌─────┐      ┌─────┐
    │  A  │───▶│  B  │      │  A  │      │  B  │
    └─────┘    └─────┘      └──┬──┘      └──┬──┘
    ┌─────┐    ┌─────┐         │            │
    │  C  │───▶│  D  │         │            │
    └─────┘    └─────┘         └─────┬──────┘
    (Many connections)                │
                                 ┌────▼────┐
                                 │Mediator │
                                 └─────────┘
```

## 🔑 When to Use

- ✅ When objects have complex communication
- ✅ When you want to reduce coupling
- ✅ When you want centralized communication
- ✅ When communication logic is scattered
- ✅ When adding new objects requires many changes

## 💡 Real-World Examples

- **Chat Room**: Users communicate through chat room (mediator)
- **UI Components**: Buttons, text fields communicate through form (mediator)
- **Air Traffic Control**: Airplanes communicate through controller
- **Event Bus**: Components communicate through event bus

## 🆚 Mediator vs Observer

- **Mediator**: Centralized, bidirectional communication
- **Observer**: Decoupled, one-to-many communication

