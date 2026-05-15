# Decomposition Plan: Roadside Assistant Legacy App

## Original Monolith Structure

The original application consisted of three tightly coupled modules sharing no build system:
- `customer-module` - Customer registration and management
- `ticketing-module` - Roadside assistance ticket creation and tracking
- `billing-module` - Bill generation for completed tickets

All modules used in-memory ArrayList storage, manual instantiation (no DI), and Java 7 patterns.

## Target Microservice Architecture

### Identified Bounded Contexts

| Bounded Context | Microservice | Port | Database | API Base Path |
|----------------|-------------|------|----------|---------------|
| Customer Management | `customer-service` | 8081 | H2 (customerdb) | `/api/v1/customers` |
| Ticket Management | `ticketing-service` | 8082 | H2 (ticketdb) | `/api/v1/tickets` |
| Billing | `billing-service` | 8083 | H2 (billingdb) | `/api/v1/bills` |

### Mapping: Monolith to Microservice

| Legacy Component | Target Microservice | Target Layer |
|-----------------|--------------------|--------------| 
| `customer-module/model/Customer.java` | `customer-service` | JPA Entity |
| `customer-module/dao/CustomerDao.java` | `customer-service` | Spring Data JPA Repository |
| `customer-module/dao/impl/CustomerDaoImpl.java` | `customer-service` | Replaced by JPA Repository |
| `customer-module/service/CustomerService.java` | `customer-service` | @Service with DTOs |
| `customer-module/CustomerMain.java` | `customer-service` | REST Controller + SpringBootApplication |
| `ticketing-module/model/Ticket.java` | `ticketing-service` | JPA Entity |
| `ticketing-module/dao/TicketDao.java` | `ticketing-service` | Spring Data JPA Repository |
| `ticketing-module/dao/impl/TicketDaoImpl.java` | `ticketing-service` | Replaced by JPA Repository |
| `ticketing-module/service/TicketService.java` | `ticketing-service` | @Service with DTOs |
| `ticketing-module/TicketingMain.java` | `ticketing-service` | REST Controller + SpringBootApplication |
| `billing-module/model/Bill.java` | `billing-service` | JPA Entity |
| `billing-module/dao/BillDao.java` | `billing-service` | Spring Data JPA Repository |
| `billing-module/dao/impl/BillDaoImpl.java` | `billing-service` | Replaced by JPA Repository |
| `billing-module/service/BillingService.java` | `billing-service` | @Service with DTOs |
| `billing-module/BillingMain.java` | `billing-service` | REST Controller + SpringBootApplication |

### Data Ownership

Each microservice owns its own database schema:
- **customer-service**: `customerdb` - manages Customer entity
- **ticketing-service**: `ticketdb` - manages Ticket entity (references customerId as foreign key by value)
- **billing-service**: `billingdb` - manages Bill entity (references ticketId as foreign key by value)

No shared databases. Cross-service data access is via REST API calls.

### API Boundaries

- Customer Service exposes customer data; Ticketing Service references `customerId` but does not directly access customer DB
- Ticketing Service exposes ticket data; Billing Service references `ticketId` but does not directly access ticket DB
- Each service can be independently deployed, scaled, and updated

## Deployment Model

Each microservice is packaged as:
1. **Spring Boot executable JAR** - for standalone deployment
2. **AWS Lambda function** - via Spring Cloud Function adapter for serverless deployment
3. **API Gateway integration** - HTTP requests routed to Lambda functions

## Technology Stack

| Component | Technology |
|-----------|-----------|
| Language | Java 21 |
| Framework | Spring Boot 3.4.1 |
| Build | Maven (multi-module) |
| Data Access | Spring Data JPA |
| Database | H2 (dev), replaceable with RDS in production |
| Security | Spring Security (stateless) |
| API Docs | OpenAPI 3 / SpringDoc |
| Resilience | Resilience4j (circuit breaker, retry, timeout) |
| Observability | Micrometer + OpenTelemetry, Structured JSON logging |
| Cloud | Spring Cloud Function (AWS Lambda adapter), AWS Parameter Store |
