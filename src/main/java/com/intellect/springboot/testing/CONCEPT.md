# Spring Boot Testing

## 🎯 Mental Model

**Think of Testing as Test Driving a Car**

- Unit test = Test individual parts
- Integration test = Test with Spring context
- Test before deploying

## 📚 Test Types

### Unit Tests
- Test individual components
- Mock dependencies
- Fast execution

### Integration Tests
- Test with Spring context
- Use @SpringBootTest
- Test component interactions

### Web Layer Tests
- Test controllers
- Use @WebMvcTest
- Mock service layer

## 🧠 Memory Aids

- **"Unit = One component"**
- **"Integration = Multiple components"**
- **"Mock = Fake dependency"**

## 🔑 Key Annotations

- @SpringBootTest: Full context
- @MockBean: Mock Spring bean
- @WebMvcTest: Web layer only
- @DataJpaTest: Data layer only

