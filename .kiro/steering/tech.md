# Technology Stack

## Core Framework
- **Spring Boot 3.4.9** - Main application framework
- **Java 17** - Programming language
- **Maven** - Build and dependency management
- **WAR packaging** - Deployable web archive

## Backend Technologies
- **Spring MVC** - Web framework with JSP views
- **Spring Data JPA** - Data persistence layer
- **Hibernate** - ORM implementation
- **Spring Security Crypto** - Password hashing (BCrypt)
- **Jakarta Validation** - Bean validation

## Database
- **MySQL 8.0** - Primary database
- **HikariCP** - Connection pooling
- **JPA/Hibernate** - ORM with auto DDL updates

## Frontend
- **JSP** - Server-side templating
- **JSTL** - JSP Standard Tag Library
- **Premium CSS** - Custom styling framework
- **JavaScript** - Client-side functionality

## Testing
- **Spring Boot Test** - Testing framework
- **Mockito Inline** - Mocking framework
- **JUnit** - Unit testing

## Common Commands

### Build & Run
```bash
# Clean and compile
./mvnw clean compile

# Run tests
./mvnw test

# Package application
./mvnw clean package

# Run application
./mvnw spring-boot:run

# Run with specific profile
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

### Database Setup
- Ensure MySQL is running on localhost:3306
- Create database: `online_grocery_store`
- Default credentials: root/Sql@6461 (configurable via environment variables)

### Environment Variables
- `DB_URL` - Database connection URL
- `DB_USERNAME` - Database username  
- `DB_PASSWORD` - Database password