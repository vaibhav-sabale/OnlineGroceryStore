# Design Document

## Overview

The Online Grocery Store application follows a layered Spring MVC architecture with clear separation of concerns. The existing foundation includes well-defined JPA entities, repository interfaces, service layers, and basic controllers. This design document outlines the completion strategy to transform the current skeleton into a fully functional grocery shopping platform with user authentication, cart management, order processing, and delivery scheduling capabilities.

The application uses Spring Boot with Spring MVC for web layer, Hibernate/JPA for data persistence, JSP for view rendering, and MySQL as the database. The architecture follows standard Spring patterns with dependency injection and transaction management.

## Architecture

### High-Level Architecture

```
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   Presentation  │    │    Business     │    │      Data       │
│     Layer       │    │     Layer       │    │     Layer       │
│                 │    │                 │    │                 │
│ • JSP Views     │◄──►│ • Services      │◄──►│ • JPA Entities  │
│ • Controllers   │    │ • Validation    │    │ • Repositories  │
│ • Session Mgmt  │    │ • Business Logic│    │ • MySQL DB      │
└─────────────────┘    └─────────────────┘    └─────────────────┘
```

### Component Architecture

- **Controllers**: Handle HTTP requests, manage sessions, coordinate between services and views
- **Services**: Implement business logic, transaction management, and coordinate between DAOs
- **DAOs/Repositories**: Data access layer using Spring Data JPA
- **Models/Entities**: JPA entities representing database tables
- **Views**: JSP pages for user interface rendering
- **Configuration**: Spring configuration for security, database, and MVC setup

## Components and Interfaces

### Authentication and Session Management

**AuthController**
- Handles user registration, login, logout operations
- Manages session creation and validation
- Redirects unauthenticated users to login page

**AuthService**
- Implements password hashing using BCrypt
- Validates user credentials
- Manages user registration logic

**SessionInterceptor**
- Intercepts requests to protected resources
- Validates user authentication status
- Enforces role-based access control

### Product and Category Management

**ProductController** (Enhanced)
- Product listing with category filtering
- Product search functionality
- Product detail views
- Admin product management operations

**CategoryController**
- Category listing and management
- Category-based product filtering

**ProductService** (Enhanced)
- Product search and filtering logic
- Stock management operations
- Category association management

### Shopping Cart System

**CartController**
- Add/remove items from cart
- Update item quantities
- Display cart contents and totals
- Cart persistence across sessions

**CartService**
- Cart item management logic
- Price calculation and validation
- Stock availability checking
- Cart-to-order conversion

### Order Processing

**OrderController**
- Order creation from cart
- Order confirmation and display
- Order history viewing
- Order status management

**OrderService**
- Order processing workflow
- Stock deduction logic
- Order validation and creation
- Order status updates

### Delivery Scheduling

**DeliverySlot** (New Entity)
- Represents available delivery time slots
- Tracks slot capacity and bookings
- Date and time range management

**DeliveryController**
- Display available delivery slots
- Handle slot selection and booking
- Manage delivery schedule

**DeliveryService**
- Slot availability calculation
- Booking management logic
- Delivery schedule optimization

### Admin Management

**AdminController**
- Product and category CRUD operations
- Order status management
- User management functions
- Dashboard and reporting

## Data Models

### Enhanced Entity Relationships

```
User (1) ──── (1) Cart
User (1) ──── (0..*) Order
Order (1) ──── (0..*) OrderItem
Product (0..*) ──── (1) Category
Cart (1) ──── (0..*) CartItem
Product (1) ──── (0..*) CartItem
Product (1) ──── (0..*) OrderItem
Order (0..*) ──── (1) DeliverySlot
```

### New Entity: DeliverySlot

```java
@Entity
@Table(name = "delivery_slots")
public class DeliverySlot {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private LocalDate deliveryDate;
    
    @Column(nullable = false)
    private LocalTime startTime;
    
    @Column(nullable = false)
    private LocalTime endTime;
    
    @Column(nullable = false)
    private Integer maxCapacity;
    
    @Column(nullable = false)
    private Integer currentBookings = 0;
    
    // Getters and setters
}
```

### Enhanced Order Entity

Add delivery slot relationship to existing Order entity:

```java
@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "delivery_slot_id")
private DeliverySlot deliverySlot;
```

## Error Handling

### Exception Handling Strategy

**Global Exception Handler**
- Centralized exception handling using @ControllerAdvice
- Custom exception types for business logic errors
- User-friendly error messages and appropriate HTTP status codes

**Custom Exceptions**
- `ProductNotFoundException`: When requested product doesn't exist
- `InsufficientStockException`: When trying to order more than available stock
- `InvalidCartOperationException`: For invalid cart operations
- `DeliverySlotUnavailableException`: When selected delivery slot is full
- `UnauthorizedAccessException`: For authentication/authorization failures

### Validation Strategy

- Bean Validation (JSR-303) annotations on entities
- Custom validators for business rules
- Client-side validation using JavaScript
- Server-side validation in service layer

## Testing Strategy

### Unit Testing

**Service Layer Tests**
- Test business logic in isolation
- Mock repository dependencies
- Validate calculations and business rules
- Test exception scenarios

**Repository Tests**
- Test custom query methods
- Validate data persistence operations
- Test entity relationships and cascading

### Integration Testing

**Controller Tests**
- Test HTTP request/response handling
- Validate view rendering and model attributes
- Test authentication and authorization
- Mock service layer dependencies

**End-to-End Tests**
- Test complete user workflows
- Validate session management
- Test cart and order processing flows
- Verify delivery slot booking process

### Database Testing

- Use H2 in-memory database for tests
- Test data migration and schema updates
- Validate entity relationships and constraints
- Test transaction rollback scenarios

## Security Considerations

### Authentication Security

- Password hashing using BCrypt with appropriate salt rounds
- Session timeout configuration (30 minutes)
- Secure session cookie configuration
- Protection against session fixation attacks

### Authorization

- Role-based access control (USER, ADMIN)
- Method-level security annotations
- URL-based security configuration
- Admin function protection

### Data Protection

- Input validation and sanitization
- SQL injection prevention through JPA
- XSS protection in JSP views
- CSRF protection for state-changing operations

### Session Management

- Secure session configuration
- Session invalidation on logout
- Concurrent session control
- Session timeout handling

## Currency and Localization

### Indian Rupee Support
- All prices stored and displayed in Indian Rupees (INR)
- Currency formatting using Indian locale (₹ symbol)
- Decimal precision handling for rupee amounts
- Price validation for Indian currency standards

## Performance Considerations

### Database Optimization

- Proper indexing on frequently queried columns (email, category_id)
- Lazy loading for entity relationships
- Connection pooling configuration
- Query optimization and monitoring

### Caching Strategy

- Application-level caching for product categories
- Session-based cart caching
- Static resource caching configuration
- Database query result caching

### Scalability

- Stateless service design
- Database connection pooling
- Efficient pagination for product listings
- Optimized cart and order processing

## Implementation Phases

### Phase 1: Authentication and Security
- User registration and login functionality
- Session management and security configuration
- Password hashing and validation
- Basic authorization framework

### Phase 2: Enhanced Product Management
- Category-based product filtering
- Product search functionality
- Admin product management interface
- Stock management integration

### Phase 3: Shopping Cart System
- Cart item management
- Session-based cart persistence
- Price calculation and validation
- Cart-to-order conversion

### Phase 4: Order Processing
- Order creation and confirmation
- Stock deduction logic
- Order history and status tracking
- Order validation and error handling

### Phase 5: Delivery Scheduling
- Delivery slot entity and management
- Slot availability calculation
- Booking system integration
- Delivery schedule optimization

### Phase 6: Admin Features and Polish
- Admin dashboard and management
- Enhanced error handling
- Performance optimization
- Testing and validation