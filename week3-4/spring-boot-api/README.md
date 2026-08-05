# Modules 5, 6, 7 - Spring Boot, Spring Data JPA, and Spring REST

This folder contains a unified Spring Boot application that demonstrates core Java FSE backend skills.

## Key Concepts Demonstrated:
- **Module 5 (Spring Core):** Dependency injection using `@Autowired`.
- **Module 6 (Spring Data JPA):** Entity mapping (`@Entity`) and database interaction through `JpaRepository`.
- **Module 7 (Spring REST):** Exposing an API using `@RestController`, `@GetMapping`, and `@PostMapping`.

### How to run the application:
From within the `week3-4/spring-boot-api` directory, assuming you have Maven installed, execute:

```bash
mvn spring-boot:run
```

Once running, you can access the H2 database console at `http://localhost:8080/h2-console` and test the REST endpoints at `http://localhost:8080/api/employees`.
