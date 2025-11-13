# Interface Segregation Principle (ISP) - Small, Focused Interfaces

## 🎯 Mental Model

**Think of ISP as "Don't Force Clients to Depend on Unused Methods"**

- Like a restaurant menu - don't force vegetarian to see meat options
- Clients should only depend on methods they use
- Small, focused interfaces are better than fat interfaces
- create small focused interfaces// do not force clients to depend on unused methods

## 📚 Core Concept

**ISP = Small, Focused Interfaces**

Clients should not be forced to depend on interfaces they don't use. Create small, specific interfaces instead of large, general ones.

## 🧠 Memory Aids

- **"ISP = Interface Segregation = Small Interfaces"**
- **"Don't force clients to depend on unused methods"**
- **"Small, focused interfaces"**
- **"Restaurant menu"** - show only what's needed

## 🎯 Key Points

1. **Small Interfaces**: Each interface should be focused
2. **Client-Specific**: Interfaces tailored to client needs
3. **No Fat Interfaces**: Avoid interfaces with many unrelated methods
4. **Composition**: Classes can implement multiple small interfaces

## 💡 Real-World Example

**Bad**: Worker interface with work(), eat(), sleep() - office worker doesn't need eat()
**Good**: Workable interface with work(), Eatable interface with eat()

