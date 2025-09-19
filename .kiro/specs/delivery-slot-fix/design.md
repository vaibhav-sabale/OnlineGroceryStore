# Design Document

## Overview

The delivery slot duplication issue is caused by the DataInitializer running multiple times and attempting to create delivery slots that already exist in the database. The unique constraint on (deliveryDate, startTime, endTime) is being violated, causing the application to fail during startup. This design outlines the solution to make the data initialization process idempotent and handle existing data gracefully.

## Architecture

### Root Cause Analysis

1. **DataInitializer runs on every application startup** - The `@Component` annotation with `CommandLineRunner` interface causes the initialization to run every time
2. **No existence check for delivery slots** - The current logic doesn't check if delivery slots already exist before attempting to create them
3. **Database constraint violation** - Multiple identical delivery slots violate the unique constraint
4. **Query method expects unique result** - The `findByDeliveryDateAndStartTimeAndEndTime` method expects a single result but gets multiple due to duplicates

### Solution Architecture

```
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   Application   │    │  DataInitializer │    │    Database     │
│    Startup      │    │                 │    │                 │
│                 │───►│ 1. Check if     │───►│ Query existing  │
│                 │    │    slots exist  │    │ delivery slots  │
│                 │    │                 │    │                 │
│                 │    │ 2. Create only  │───►│ Insert new      │
│                 │    │    missing slots│    │ slots safely    │
│                 │    │                 │    │                 │
│                 │    │ 3. Clean up     │───►│ Remove          │
│                 │    │    duplicates   │    │ duplicates      │
└─────────────────┘    └─────────────────┘    └─────────────────┘
```

## Components and Interfaces

### Enhanced DataInitializer

**Responsibilities:**
- Check for existing delivery slots before creation
- Clean up any existing duplicate data
- Provide idempotent initialization logic
- Log initialization status appropriately

**Key Methods:**
- `createDeliverySlots()` - Enhanced with existence checks
- `cleanupDuplicateSlots()` - Remove duplicate entries
- `slotsExistForDateRange()` - Check if slots already exist

### Enhanced DeliverySlotService

**Responsibilities:**
- Provide safe slot creation methods
- Handle duplicate detection and cleanup
- Maintain data consistency

**Key Methods:**
- `createSlotSafely()` - Create slot only if it doesn't exist
- `cleanupDuplicates()` - Remove duplicate slots
- `existsForDateAndTime()` - Check slot existence

### Database Cleanup Strategy

**Approach:**
1. Identify duplicate delivery slots using GROUP BY and HAVING clauses
2. Keep the first occurrence (lowest ID) of each duplicate group
3. Delete the remaining duplicates
4. Ensure referential integrity with orders table

## Data Models

### DeliverySlot Entity (No changes needed)

The existing entity structure is correct with the unique constraint:
```java
@UniqueConstraint(columnNames = {"deliveryDate", "startTime", "endTime"})
```

### Cleanup Query Strategy

```sql
-- Find duplicates
SELECT deliveryDate, startTime, endTime, COUNT(*) as count
FROM delivery_slots 
GROUP BY deliveryDate, startTime, endTime 
HAVING COUNT(*) > 1;

-- Delete duplicates (keep lowest ID)
DELETE ds1 FROM delivery_slots ds1
INNER JOIN delivery_slots ds2 
WHERE ds1.id > ds2.id 
  AND ds1.deliveryDate = ds2.deliveryDate 
  AND ds1.startTime = ds2.startTime 
  AND ds1.endTime = ds2.endTime;
```

## Error Handling

### Constraint Violation Handling

**Strategy:**
- Catch `DataIntegrityViolationException` during slot creation
- Log the constraint violation and continue with next slot
- Implement retry logic with existence checks

**Exception Handling:**
```java
try {
    deliverySlotService.createSlot(date, startTime, endTime, capacity);
} catch (DataIntegrityViolationException e) {
    log.warn("Delivery slot already exists for {} {} - {}", date, startTime, endTime);
    // Continue with next slot
}
```

### Graceful Degradation

**Approach:**
- If slot creation fails, log warning but don't fail application startup
- Ensure at least some delivery slots are available
- Provide fallback slot creation for critical time periods

## Testing Strategy

### Unit Testing

**DeliverySlotService Tests:**
- Test safe slot creation with existing data
- Test duplicate cleanup functionality
- Test existence checking methods

**DataInitializer Tests:**
- Test idempotent initialization
- Test duplicate handling
- Test error scenarios

### Integration Testing

**Database Integration:**
- Test constraint violation handling
- Test cleanup operations
- Test data consistency after initialization

### End-to-End Testing

**Application Startup:**
- Test multiple application restarts
- Verify no duplicate data creation
- Ensure all functionality works after cleanup

## Performance Considerations

### Initialization Performance

**Optimizations:**
- Batch existence checks instead of individual queries
- Use efficient cleanup queries
- Minimize database round trips

### Query Optimization

**Strategies:**
- Add database indexes on frequently queried columns
- Use batch operations for cleanup
- Implement connection pooling for initialization

## Implementation Phases

### Phase 1: Immediate Fix
- Add existence checks to DataInitializer
- Implement safe slot creation logic
- Add error handling for constraint violations

### Phase 2: Data Cleanup
- Implement duplicate detection and cleanup
- Add database cleanup methods
- Test cleanup operations thoroughly

### Phase 3: Enhanced Robustness
- Add comprehensive logging
- Implement performance optimizations
- Add monitoring for data consistency

## Security Considerations

### Data Integrity

**Measures:**
- Ensure cleanup operations don't affect referenced data
- Validate data consistency after cleanup
- Implement transaction boundaries for cleanup operations

### Error Information Disclosure

**Approach:**
- Log detailed errors for debugging
- Provide generic error messages to users
- Ensure sensitive database information isn't exposed