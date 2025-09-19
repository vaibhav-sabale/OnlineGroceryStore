# Project Structure & Architecture

## Package Organization
All Java code follows the `com.grocerystore` base package structure:

```
src/main/java/com/grocerystore/
├── OnlineGroceryStoreApplication.java    # Main Spring Boot application
├── ServletInitializer.java              # WAR deployment configuration
├── config/                              # Configuration classes
├── controller/                          # MVC controllers
├── dao/                                # Data Access Objects (repositories)
├── dto/                                # Data Transfer Objects
├── exception/                          # Custom exceptions and handlers
├── interceptor/                        # Request interceptors
├── model/                              # JPA entities
├── service/                            # Business logic interfaces
│   └── impl/                           # Service implementations
├── util/                               # Utility classes
└── validation/                         # Custom validators
```

## Architecture Patterns

### Layered Architecture
- **Controller Layer**: Handle HTTP requests, delegate to services
- **Service Layer**: Business logic, transaction management
- **DAO Layer**: Data access using Spring Data JPA repositories
- **Model Layer**: JPA entities with validation annotations

### Naming Conventions
- **Controllers**: `*Controller.java` (e.g., `ProductController`)
- **Services**: `*Service.java` interface + `*ServiceImpl.java` implementation
- **DAOs**: `*DAO.java` extending Spring Data repositories
- **Models**: Entity names (e.g., `Product`, `Order`, `User`)
- **DTOs**: `*Dto.java` (e.g., `UserRegistrationDto`)

### Key Patterns
- **Dependency Injection**: Constructor-based injection preferred
- **Transaction Management**: `@Transactional` on service methods
- **Validation**: Jakarta Bean Validation on entities and DTOs
- **Exception Handling**: Global exception handler with custom exceptions

## View Structure
```
src/main/webapp/WEB-INF/views/
├── admin/                              # Admin panel pages
├── auth/                               # Login/registration pages
├── error/                              # Error pages (404, 500)
└── *.jsp                               # Main application pages
```

## Static Resources
```
src/main/webapp/static/
└── css/
    └── premium-style.css               # Main stylesheet
```

## Configuration Files
- `application.properties` - Main configuration
- `pom.xml` - Maven dependencies and build configuration
- Database auto-configuration via JPA DDL updates