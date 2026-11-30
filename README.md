# Java & Spring Boot Learning Journey 🚀

Welcome to my Java & Spring Boot learning repository! This repository documents my step-by-step progress and projects while mastering Spring Boot, REST APIs, Microservices, and Cloud Native development.

---

## 📚 Roadmap & Progress

| # | Topic | Folder | Status |
|---|---|---|---|
| **01** | **REST API Basics & Annotations** | [`01-springbootweb`](./01-springbootweb) | ✅ Completed |
| **02** | **Production-Ready Features** | [`02-prod-ready-features`](./02-prod-ready-features) | ✅ Completed |
| **03** | **Spring Data JPA & Hibernate** | `03-spring-data-jpa-hibernate` | ⏳ Upcoming |
| **04** | **Spring Security** | `04-spring-security` | ⏳ Upcoming |
| **05** | **Spring Boot Testing** | `05-spring-boot-testing` | ⏳ Upcoming |
| **06** | **Advanced Spring Boot** | `06-advanced-spring-boot` | ⏳ Upcoming |
| **07** | **Microservices Architecture** | `07-microservices` | ⏳ Upcoming |
| **08** | **Docker & Kubernetes** | `08-docker-kubernetes` | ⏳ Upcoming |
| **09** | **Spring AI** | `09-spring-ai` | ⏳ Upcoming |

---

## 🛠️ Projects Overview

### 01. Spring Boot Web (`01-springbootweb`)
- **Description**: Foundation of Spring Boot RESTful web services.
- **Key Concepts Covered**:
  - REST Controllers (`@RestController`, `@RequestMapping`, `@GetMapping`, `@PostMapping`, `@PutMapping`, `@DeleteMapping`, `@PatchMapping`)
  - Request & Response Handling (`@RequestBody`, `@PathVariable`, `@RequestParam`, `ResponseEntity`)
  - DTO Pattern & ModelMapper integration
  - Input Validation with Jakarta Validation (`@Valid`, custom validation annotations)
  - Global Exception Handling (`@RestControllerAdvice`, `@ExceptionHandler`)
  - Unified API Response Wrapper (`ApiResponse<T>`, `ResponseBodyAdvice`)
  - H2 Database integration with Spring Data JPA

### 02. Production-Ready Features (`02-prod-ready-features`)
- **Description**: Production-grade Spring Boot features focusing on data auditing, custom exception handling, external service communication, and RESTful entity management.
- **Key Concepts Covered**:
  - Spring Data JPA Auditing (`@EnableJpaAuditing`, `AuditorAware`, `@CreatedDate`, `@CreatedBy`, `@LastModifiedDate`, `@LastModifiedBy`)
  - Auditable Mapped Superclass (`AuditableEntity`) & Entity Lifecycle Callbacks
  - Hibernate Envers Historical Auditing & Revisions (`AuditReader`, `@Audited`, `AuditController`)
  - External Service Communication with Spring Boot 3 `RestClient` (`RestClientConfig`, `EmployeeClient`, parameterized response handling)
  - Global Exception Handling & Uniform Response Architecture (`ApiResponse<T>`, `ApiError`, `GlobalExceptionHandler`)
  - RESTful CRUD Service Layer with DTO mapping (`ModelMapper`)
  - Custom Logback Logging Configuration (`logback-spring.xml` with rolling file policy)
  - Actuator & OpenAPI/Swagger documentation setup
  - Spring Boot Integration Testing (`@SpringBootTest`, `@TestMethodOrder`, Order annotations)
