# Builder Pattern - Building a House Step by Step

## 🎯 Mental Model

**Think of Builder Pattern as Building a House**

- You want a house with specific features (bedrooms, bathrooms, garage, pool)
- Builder constructs it step by step (foundation → walls → roof → interior)
- You can customize each step (3 bedrooms? 2 bathrooms? Pool? Garage?)
- Final result is a complete, valid house (all required parts included)

## 📚 Core Concept

**Builder = Step-by-Step Object Construction = Flexible Object Creation**

Separates the construction of a complex object from its representation, allowing the same construction process to create different representations.

## 🧠 Memory Aids

- **"Builder = Step by step construction"**
- **"Like building a house"** - foundation, walls, roof, interior
- **"Fluent interface"** - chain method calls (builder.setX().setY().build())
- **"Avoids telescoping constructors"** - no need for 10+ parameter constructors

## 🎨 Visual Representation

```
        Client
          │
          │ builder.setBedrooms(3)
          │        .setBathrooms(2)
          │        .setGarage(true)
          │        .build()
          ▼
    ┌─────────────┐
    │   Builder   │  ← Construction Manager
    └──────┬──────┘
           │
           │ Step by step:
           │ 1. Foundation
           │ 2. Walls
           │ 3. Roof
           │ 4. Interior
           ▼
    ┌─────────────┐
    │    House    │  ← Complete, valid object
    └─────────────┘
```

## 🔑 When to Use

- ✅ When object has many optional parameters
- ✅ When you want to avoid telescoping constructors
- ✅ When construction process is complex
- ✅ When you want immutable objects
- ✅ When you need different representations of same object

## 💡 Real-World Examples

- **Pizza Builder**: Size, crust, toppings, cheese, sauce
- **HTTP Request Builder**: URL, method, headers, body, timeout
- **SQL Query Builder**: SELECT, FROM, WHERE, ORDER BY, LIMIT
- **Email Builder**: To, CC, Subject, Body, Attachments

## 🆚 Builder vs Constructor

- **Constructor**: All parameters at once, hard to read with many params
- **Builder**: Step by step, self-documenting, flexible

## 📊 Example: Without Builder (Bad)

```java
// ❌ Telescoping constructors - confusing!
House house1 = new House(3, 2, true, false, "Modern");
House house2 = new House(3, 2, true, false, "Modern", 2000);
// What do these numbers mean? Hard to remember order!
```

## 📊 Example: With Builder (Good)

```java
// ✅ Clear and self-documenting
House house = new House.Builder()
    .bedrooms(3)
    .bathrooms(2)
    .garage(true)
    .pool(false)
    .style("Modern")
    .build();
```

