# Design Pattern Anti-Patterns

Common mistakes when using design patterns.

## Anti-Patterns

### 1. Singleton Abuse
- **Problem**: Using Singleton pattern when it's not needed or appropriate
- **Examples**: 
  - Using singleton for utility classes (should be static methods)
  - Using singleton to avoid passing parameters (use dependency injection)
  - Using singleton for everything (creates global state)
- **See**: `SingletonAbuse.java` for code examples

### 2. Pattern Overuse
- **Problem**: Using design patterns when simple code would work
- **Examples**:
  - Using Factory pattern for simple object creation
  - Using Strategy pattern for simple if-else
  - Using Observer pattern for simple callback
- **See**: `PatternOveruse.java` for code examples

### 3. God Object Disguised as Pattern
- **Problem**: Creating a "God Object" that does everything, disguised as a pattern
- **Examples**:
  - Mediator doing too much (managing everything)
  - Factory creating everything (god factory)
  - Facade becoming a god object
- **See**: `GodObjectPattern.java` for code examples

### 4. Pattern Misapplication
- **Problem**: Using the wrong pattern for the problem
- **Examples**:
  - Using Singleton when you need Factory
  - Using Strategy when you need State
  - Using Observer when you need Mediator
  - Using Adapter when you need Decorator
- **See**: `PatternMisapplication.java` for code examples

### 5. Other Common Anti-Patterns
- **Anemic Domain Model**: Classes with no behavior (just data)
- **Spaghetti Code**: Unstructured, hard to follow code
- **Golden Hammer**: Using same pattern for everything
- **Cargo Cult Programming**: Using patterns without understanding

## Key Principles
- Use patterns when they solve a real problem
- Don't force patterns into code
- Simple code is better than complex patterns
- Patterns should improve code, not complicate it
- Understand the problem before choosing a pattern
- Start simple, add patterns when complexity grows

## Code Examples
This directory contains concrete code examples of each anti-pattern:
- `SingletonAbuse.java` - Examples of singleton misuse
- `PatternOveruse.java` - Examples of over-engineering with patterns
- `GodObjectPattern.java` - Examples of god objects disguised as patterns
- `PatternMisapplication.java` - Examples of using wrong patterns

