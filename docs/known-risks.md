# Known Migration Risks and Manual Intervention Points

## Risks

### 1. Data Migration (HIGH)
- **Issue**: Legacy modules used in-memory ArrayList storage with no persistence. There is no existing database to migrate from.
- **Impact**: If the original monolith was running in production with any external persistence not visible in the code, data migration scripts would need to be created.
- **Recommendation**: Verify if any external database was used in production. If so, create Flyway/Liquibase migration scripts.

### 2. Cross-Service Data Consistency (MEDIUM)
- **Issue**: Ticketing Service references `customerId` and Billing Service references `ticketId`. In the monolith, these were validated in-memory. In the microservice architecture, referential integrity is not enforced across service boundaries.
- **Impact**: Orphan tickets (referencing non-existent customers) or orphan bills (referencing non-existent tickets) could be created.
- **Recommendation**: Implement synchronous validation via REST calls to verify referenced entities exist, or accept eventual consistency with compensating transactions.

### 3. AWS Lambda Cold Start (MEDIUM)
- **Issue**: Spring Boot applications have significant startup time (~40-50 seconds observed in tests). This is problematic for AWS Lambda cold starts.
- **Impact**: First request latency could be very high.
- **Recommendation**: 
  - Enable AWS Lambda SnapStart for Java
  - Use Spring AOT compilation
  - Consider lazy initialization (`spring.main.lazy-initialization=true`)
  - Provision concurrency for critical paths

### 4. Security Configuration (LOW)
- **Issue**: Current security config permits all `/api/**` requests without authentication. This is suitable for development but not production.
- **Impact**: APIs are unprotected in production.
- **Recommendation**: Integrate with Amazon Cognito or API Gateway authorizers for production. Update SecurityConfig to validate JWT tokens.

### 5. Database Selection (LOW)
- **Issue**: H2 in-memory database is used for development. Production deployment requires a persistent database.
- **Impact**: Data loss on service restart.
- **Recommendation**: Configure Amazon RDS (PostgreSQL/MySQL) for production via Spring profiles and AWS Parameter Store.

### 6. Inter-Service Communication (LOW)
- **Issue**: No inter-service communication is currently implemented. Services are fully independent.
- **Impact**: Business workflows spanning multiple services (e.g., creating a bill requires a valid ticket) have no validation.
- **Recommendation**: Add RestClient/WebClient calls or event-driven communication (Amazon SQS/EventBridge) for cross-service workflows.

## Manual Intervention Points

1. **Production database configuration**: Replace H2 with RDS connection strings via AWS Parameter Store
2. **Authentication setup**: Configure Cognito user pool and API Gateway authorizers
3. **IAM roles**: Create least-privilege IAM roles for each Lambda function
4. **API Gateway configuration**: Set up routes, stages, and throttling
5. **CI/CD pipeline**: Configure AWS CodePipeline/CodeBuild for independent service deployment
6. **Monitoring dashboards**: Set up CloudWatch dashboards and alarms per service
7. **Load testing**: Validate cold start performance and configure provisioned concurrency

## Refactoring Recommendations

1. Consider adding event-driven communication (SQS/EventBridge) between services for loose coupling
2. Add Spring profiles for local/dev/staging/production environments
3. Implement API versioning strategy for future breaking changes
4. Add integration tests with Testcontainers for database-dependent tests
5. Consider GraalVM native image compilation for faster Lambda cold starts
