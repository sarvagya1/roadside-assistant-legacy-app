# Dependency Report

## Build System Migration

| Aspect | Legacy | Modernized |
|--------|--------|-----------|
| Build Tool | None (IntelliJ .iml only) | Maven 3.x (multi-module) |
| Java Version | 7 | 21 |
| Framework | None (plain Java) | Spring Boot 3.4.1 |
| DI | Manual instantiation | Spring IoC (annotation-driven) |
| Data Access | In-memory ArrayList | Spring Data JPA + Hibernate 6.6 |

## Dependencies Added

### Parent POM (dependency management)
- `org.springframework.boot:spring-boot-starter-parent:3.4.1`
- `org.springframework.cloud:spring-cloud-dependencies:2024.0.0`
- `io.awspring.cloud:spring-cloud-aws-dependencies:3.2.1`

### Per Microservice
| Dependency | Version | Purpose |
|-----------|---------|---------|
| spring-boot-starter-web | 3.4.1 (managed) | REST API, embedded Tomcat |
| spring-boot-starter-data-jpa | 3.4.1 (managed) | JPA/Hibernate data access |
| spring-boot-starter-validation | 3.4.1 (managed) | Jakarta Bean Validation |
| spring-boot-starter-actuator | 3.4.1 (managed) | Health checks, metrics |
| spring-boot-starter-security | 3.4.1 (managed) | Authentication/authorization |
| spring-cloud-function-web | 4.2.1 | Spring Cloud Function support |
| spring-cloud-function-adapter-aws | 4.2.1 | AWS Lambda adapter |
| spring-cloud-aws-starter-parameter-store | 3.2.1 (managed) | AWS Parameter Store integration |
| springdoc-openapi-starter-webmvc-ui | 2.3.0 | OpenAPI/Swagger documentation |
| resilience4j-spring-boot3 | 2.2.0 | Circuit breaker, retry, timeout |
| micrometer-tracing-bridge-otel | managed | Distributed tracing (OpenTelemetry) |
| h2 | managed (runtime) | In-memory database for dev/test |
| spring-boot-starter-test | 3.4.1 (test) | JUnit 5, Mockito, Spring Test |
| spring-security-test | managed (test) | Security testing utilities |

## Removed Dependencies / Patterns
- No external dependencies existed in the legacy modules
- Manual DAO pattern replaced by Spring Data JPA
- Static ArrayList storage replaced by H2 database (JPA)
- `main()` method entry points replaced by Spring Boot auto-configuration + REST controllers

## Java Language Upgrades Applied

| Java 7 Pattern | Java 21 Replacement |
|---------------|-------------------|
| Verbose POJO classes (model) | JPA Entity (kept as class for JPA compatibility), Records for DTOs |
| Manual null checks | Optional in service layer |
| Enhanced for loops | Stream API with `.map()` and `.toList()` |
| Anonymous inner classes | Lambda expressions |
| Diamond operator with explicit types | `var` type inference |
| No validation | Jakarta Bean Validation annotations |
