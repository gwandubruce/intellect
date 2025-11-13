# Encapsulation - Quick Reference Cheat Sheet

## 🎯 Core Definition

**Encapsulation = Data Hiding + Controlled Access**

Bundle data and methods together, hide internal details, control access through public interface.

## 🧠 Memory Aids

- **"Enclose + Capsule"** = Encapsulation
- **"Private = Personal"** = Private members are personal to class
- **"Public = Public"** = Public methods are interface to world
- **"Getter/Setter = Gatekeeper"** = Control access

## 📊 Access Modifiers Quick Reference

| Modifier | Visibility | Memory Aid | When to Use |
|----------|-----------|------------|-------------|
| `private` | Same class only | "Personal diary" | Fields, internal methods |
| `protected` | Same package + subclasses | "Family secret" | Fields for inheritance |
| `package-private` | Same package | "Office secret" | Internal package methods |
| `public` | Everywhere | "Public announcement" | Public API methods |

## ✅ Best Practices Checklist

- [ ] All fields should be `private` (unless there's a good reason)
- [ ] Provide `public` getters for read access
- [ ] Provide `public` setters with validation for write access
- [ ] Make immutable fields `final`
- [ ] Return defensive copies of mutable collections
- [ ] Validate all inputs in constructors and setters
- [ ] Add business logic in methods, not externally
- [ ] Use factory methods for complex construction

## 🔑 Quick Patterns

### Basic Encapsulation Pattern
```java
public class MyClass {
    private Type field;  // Private field
    
    public Type getField() {  // Getter
        return field;
    }
    
    public void setField(Type field) {  // Setter with validation
        validate(field);
        this.field = field;
    }
}
```

### Immutable Field Pattern
```java
private final String id;  // final = cannot change

// Set only in constructor, no setter
public MyClass(String id) {
    this.id = id;
}
```

### Defensive Copy Pattern
```java
// Returning collection
public List<String> getItems() {
    return new ArrayList<>(items);  // Copy, not original
}

// Accepting collection
public void setItems(List<String> items) {
    this.items = new ArrayList<>(items);  // Copy, not reference
}
```

### Thread-Safe Pattern
```java
private final Lock lock = new ReentrantLock();
private double balance;

public void deposit(double amount) {
    lock.lock();
    try {
        balance += amount;
    } finally {
        lock.unlock();
    }
}
```

## 🚫 Common Mistakes to Avoid

| Mistake | Why It's Bad | Fix |
|---------|-------------|-----|
| `public double balance;` | No data hiding | `private double balance;` |
| No validation | Invalid states | Add validation in setters |
| Return mutable collections directly | External modification | Return defensive copy |
| No `final` on critical fields | Can be changed | Make field `final` |
| Public setters without validation | Invalid data | Add validation |

## 🎯 Decision Tree: When to Use What?

```
Need to store data?
├─ Should it be modifiable?
│  ├─ Yes → private field + public setter (with validation)
│  └─ No → private final field (set in constructor only)
│
└─ Need to return collection?
   ├─ Should caller modify it?
   │  ├─ No → Return defensive copy or unmodifiable view
   │  └─ Yes → Return reference (rare!)
```

## 📝 Interview Answer Template

**"What is encapsulation?"**

1. **Definition**: "Encapsulation is bundling data and methods together in a class, and hiding internal implementation details."

2. **How**: "We use private fields to hide data, and public methods to control access."

3. **Why**: "It protects data integrity, allows us to add validation and business logic, and makes code more maintainable."

4. **Example**: "Like a bank account - balance is private, you access it through deposit/withdraw methods that validate transactions."

## 🔍 Quick Identification Guide

**Signs of Good Encapsulation:**
- ✅ All fields are private
- ✅ Public getters/setters for controlled access
- ✅ Validation in setters
- ✅ Final fields for immutable data
- ✅ Defensive copies for collections

**Signs of Bad Encapsulation:**
- ❌ Public fields
- ❌ No validation
- ❌ Direct access to internal state
- ❌ Mutable collections exposed
- ❌ No control over modifications

## 💡 Key Principles

1. **Hide what can change** - Private fields
2. **Expose what's needed** - Public methods
3. **Validate everything** - In constructors and setters
4. **Protect collections** - Defensive copying
5. **Make critical data immutable** - Use `final`
6. **Control access** - Through methods, not direct field access

## 🎓 Memory Palace Technique

**Visualize a Bank:**
- **Private fields** = Vault (hidden, protected)
- **Public methods** = Teller window (controlled access)
- **Getters** = Balance inquiry (read-only)
- **Setters** = Deposit/withdraw (with validation)
- **Final fields** = Account number (never changes)
- **Defensive copies** = Transaction receipts (copies, not originals)

## 📚 Related Concepts

- **Abstraction**: Hiding complexity (related to encapsulation)
- **Information Hiding**: Core principle of encapsulation
- **Data Hiding**: Part of encapsulation
- **Access Control**: Mechanism for encapsulation

## ⚡ Quick Reference Code

```java
// Perfect Encapsulation Example
public class Account {
    private final String id;           // Immutable
    private double balance;            // Mutable, but protected
    private List<Transaction> history; // Mutable collection
    
    public Account(String id, double balance) {
        validateId(id);
        validateBalance(balance);
        this.id = id;
        this.balance = balance;
        this.history = new ArrayList<>();
    }
    
    public String getId() { return id; }  // No setter - immutable
    
    public double getBalance() { return balance; }  // Read-only
    
    public void deposit(double amount) {  // Controlled modification
        validateAmount(amount);
        balance += amount;
        history.add(new Transaction("DEPOSIT", amount));
    }
    
    public List<Transaction> getHistory() {  // Defensive copy
        return new ArrayList<>(history);
    }
}
```

---

**Remember**: Encapsulation is about **control** - you control how data is accessed and modified!

