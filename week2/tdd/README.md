# Module 4 - Test Driven Development (TDD)

This folder contains a Maven project demonstrating Test Driven Development (TDD) principles using **JUnit 5** and **Mockito**.

## Exercise: Mocking Dependencies
The project tests a `CalculatorService` that depends on a `MathOperation` interface. We use Mockito to mock the dependency and ensure that our unit tests are isolated.

### Key Concepts Demonstrated:
- `@ExtendWith(MockitoExtension.class)` for JUnit 5 Mockito integration.
- `@Mock` to create a mock instance of the interface.
- `@InjectMocks` to inject the mock into the service.
- `when(...).thenReturn(...)` to stub method calls.
- `verify(...)` to ensure the mock was called with the correct arguments.
- `assertThrows(...)` to test exception handling.

### How to run the tests:
From within the `week2/tdd` directory, execute the following command in your terminal:

```bash
mvn test
```
