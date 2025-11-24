# Factory Pattern - Active Recall Exercises

## 🧠 Active Recall Questions

### Level 1: Basic Understanding

1. **What is the Factory pattern?**
   - [ ] Creates objects without exposing creation logic
   - [ ] Ensures only one instance exists
   - [ ] Creates families of related objects
   - [ ] Clones existing objects

2. **What problem does Factory pattern solve?**
   - [ ] Object creation complexity
   - [ ] Need for single instance
   - [ ] Need for object families
   - [ ] Need for object cloning

3. **What is the key method in Factory pattern?**
   - [ ] getInstance()
   - [ ] create()
   - [ ] build()
   - [ ] clone()

### Level 2: Application

4. **When should you use Factory pattern?**
   - [ ] When object creation is simple
   - [ ] When object creation is complex or you want to decouple
   - [ ] When you need only one instance
   - [ ] When you need to clone objects

5. **What's the difference between Factory and Abstract Factory?**
   - [ ] Factory creates one object, Abstract Factory creates families
   - [ ] No difference
   - [ ] Factory is simpler
   - [ ] Abstract Factory is simpler

## 💻 Coding Exercises

### Exercise 1: Basic Factory
Create a ShapeFactory that creates Circle, Rectangle, and Square objects based on a string parameter.

**Solution:**
```java
interface Shape {
    void draw();
}

class Circle implements Shape {
    public void draw() { System.out.println("Drawing Circle"); }
}

class Rectangle implements Shape {
    public void draw() { System.out.println("Drawing Rectangle"); }
}

class ShapeFactory {
    public static Shape createShape(String type) {
        return switch (type.toLowerCase()) {
            case "circle" -> new Circle();
            case "rectangle" -> new Rectangle();
            default -> throw new IllegalArgumentException("Unknown shape");
        };
    }
}
```

### Exercise 2: Factory with Validation
Add validation to the ShapeFactory to ensure valid shape types.

### Exercise 3: Factory with Configuration
Create a DatabaseConnectionFactory that creates connections based on configuration.

## ✅ Self-Check

- [ ] Can explain Factory pattern
- [ ] Can implement basic Factory
- [ ] Know when to use Factory
- [ ] Understand Factory vs Abstract Factory

