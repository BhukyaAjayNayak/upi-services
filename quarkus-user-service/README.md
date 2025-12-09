# Quarkus User Service

This is the Quarkus-based User Service, migrated from Spring Boot. It provides user management functionality for the UPI Payment System.

## Features

- User registration and login
- User profile management
- User validation
- RESTful API endpoints
- H2 in-memory database
- Health check endpoints
- Exception handling with proper HTTP status codes

## Technology Stack

- **Quarkus 3.6.4** - Supersonic Subatomic Java Framework
- **Hibernate ORM with Panache** - Simplified persistence
- **RESTEasy Reactive** - Reactive REST endpoints
- **H2 Database** - In-memory database
- **SmallRye Health** - Health check support
- **Bean Validation** - Request validation

## Port Configuration

- **Service Port**: 8091 (changed from 8081 to avoid conflict with Spring Boot version)

## API Endpoints

### User Registration
```
POST /api/users/register
Content-Type: application/json

{
  "username": "john_doe",
  "email": "john@example.com",
  "phone": "+1234567890",
  "fullName": "John Doe"
}
```

### User Login
```
POST /api/users/login
Content-Type: application/json

{
  "identifier": "john_doe"
}
```

### Get User by ID
```
GET /api/users/{id}
```

### Get User by Username
```
GET /api/users/username/{username}
```

### Update User
```
PUT /api/users/{id}
Content-Type: application/json

{
  "email": "newemail@example.com",
  "phone": "+9876543210",
  "fullName": "John Updated"
}
```

### Validate User Exists
```
GET /api/users/{id}/validate
```

### Get All Users
```
GET /api/users
```

### Delete User
```
DELETE /api/users/{id}
```

### Health Check
```
GET /api/users/health
GET /actuator/health
```

## Running the Application

### Development Mode
```bash
./mvnw quarkus:dev
```

### Package and Run
```bash
./mvnw package
java -jar target/quarkus-app/quarkus-run.jar
```

### Native Build (Optional)
```bash
./mvnw package -Pnative
./target/quarkus-user-service-1.0.0-runner
```

## Key Differences from Spring Boot Version

1. **Port**: Changed from 8081 to 8091
2. **Dependency Injection**: Uses CDI (@Inject) instead of Spring (@Autowired)
3. **Transactions**: Uses Jakarta Transactions (@Transactional)
4. **Logging**: Uses JBoss Logging instead of SLF4J
5. **REST**: Uses JAX-RS (@Path, @GET, @POST) instead of Spring MVC (@RestController, @GetMapping)
6. **Repository**: Uses Panache pattern instead of Spring Data JPA
7. **Entity**: Extends PanacheEntity (provides id field automatically)
8. **Startup Time**: Much faster startup (~1-2 seconds vs 5-10 seconds)
9. **Memory**: Lower memory footprint

## Migration Notes

- All functionality from the Spring Boot version has been preserved
- API endpoints remain the same for compatibility
- Database schema is identical
- Exception handling provides the same HTTP status codes
- CORS is pre-configured for frontend integration

## Testing

Test the service using curl:

```bash
# Register a user
curl -X POST http://localhost:8091/api/users/register \
  -H "Content-Type: application/json" \
  -d '{"username":"testuser","email":"test@example.com","phone":"+1234567890","fullName":"Test User"}'

# Login
curl -X POST http://localhost:8091/api/users/login \
  -H "Content-Type: application/json" \
  -d '{"identifier":"testuser"}'

# Get user by ID
curl http://localhost:8091/api/users/1

# Health check
curl http://localhost:8091/api/users/health
```

## Performance Benefits

- **Startup Time**: ~1-2 seconds (vs 5-10 seconds for Spring Boot)
- **Memory Usage**: ~50-100 MB (vs 200-300 MB for Spring Boot)
- **First Request**: Faster response time due to build-time optimization
- **Native Build**: Can compile to native executable for even better performance
