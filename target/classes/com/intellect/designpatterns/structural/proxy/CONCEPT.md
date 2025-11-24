# Proxy Pattern - Bank Teller as Proxy for Vault

## 🎯 Mental Model

**Think of Proxy Pattern as a Bank Teller**

- You want to access the vault (expensive/restricted resource)
- Bank teller (proxy) controls access to vault
- Teller checks permissions, logs access, handles requests
- You interact with teller, not vault directly
- Teller provides additional functionality (access control, logging, lazy loading)

## 📚 Core Concept

**Proxy = Control Access to Object = Surrogate or Placeholder**

Provides a surrogate or placeholder for another object to control access to it.

## 🧠 Memory Aids

- **"Proxy = Surrogate"** - stands in for real object
- **"Bank teller"** - controls access to vault
- **"Lazy loading"** - loads object only when needed
- **"Access control"** - checks permissions before access

## 🎨 Visual Representation

```
        Client
          │
          │ request()
          ▼
    ┌─────────────┐
    │    Proxy    │  ← Controls access
    │  (Teller)   │
    └──────┬──────┘
           │
           │ (if allowed)
           ▼
    ┌─────────────┐
    │ Real Object │  ← Actual resource
    │   (Vault)   │
    └─────────────┘
```

## 🔑 When to Use

- ✅ When you need lazy loading (load object only when needed)
- ✅ When you need access control (check permissions)
- ✅ When you need logging or monitoring
- ✅ When you need caching (cache expensive operations)
- ✅ When you need remote access (remote proxy)

## 💡 Real-World Examples

- **Lazy Loading**: Load image only when displayed
- **Access Control**: Check permissions before database access
- **Caching**: Cache expensive database queries
- **Remote Proxy**: Access remote objects (RMI, web services)
- **Virtual Proxy**: Create expensive objects on demand

## 🆚 Proxy vs Decorator

- **Proxy**: Controls access, same interface, manages lifecycle
- **Decorator**: Adds behavior, same interface, doesn't control access

## 🆚 Proxy vs Adapter

- **Proxy**: Same interface, controls access
- **Adapter**: Different interface, makes incompatible work together

