# 🎮 Quarkus Migration - Commands Reference

Quick reference for all commands needed during the Quarkus migration.

## Starting Services

### Quarkus User Service
```powershell
# Option 1: Using script
cd "Full stack upi"
.\start-quarkus-user-service.ps1

# Option 2: Direct command
cd "Full stack upi/quarkus-user-service"
mvn quarkus:dev

# Option 3: With specific port
cd "Full stack upi/quarkus-user-service"
mvn quarkus:dev -Dquarkus.http.port=8095
```

### Spring Boot User Service (for comparison)
```powershell
cd "Full stack upi/user-service"
mvn spring-boot:run
```

### Run Both Simultaneously
```powershell
# Terminal 1: Spring Boot (8081)
cd "Full stack upi/user-service"
mvn spring-boot:run

# Terminal 2: Quarkus (8091)
cd "Full stack upi/quarkus-user-service"
mvn quarkus:dev
```

## Testing Commands

### Health Checks
```powershell
# Quarkus User Service
curl http://localhost:8091/api/users/health
curl http://localhost:8091/q/health

# Spring Boot User Service
curl http://localhost:8081/api/users/health
curl http://localhost:8081/actuator/health
```

### Register User
```powershell
# Quarkus (8091)
curl -X POST http://localhost:8091/api/users/register `
  -H "Content-Type: application/json" `
  -d '{\"username\":\"testuser\",\"email\":\"test@example.com\",\"phone\":\"+1234567890\",\"fullName\":\"Test User\"}'

# Spring Boot (8081)
curl -X POST http://localhost:8081/api/users/register `
  -H "Content-Type: application/json" `
  -d '{\"username\":\"testuser\",\"email\":\"test@example.com\",\"phone\":\"+1234567890\",\"fullName\":\"Test User\"}'
```

### Login User
```powershell
# Quarkus
curl -X POST http://localhost:8091/api/users/login `
  -H "Content-Type: application/json" `
  -d '{\"identifier\":\"testuser\"}'

# Spring Boot
curl -X POST http://localhost:8081/api/users/login `
  -H "Content-Type: application/json" `
  -d '{\"identifier\":\"testuser\"}'
```

### Get User by ID
```powershell
# Quarkus
curl http://localhost:8091/api/users/1

# Spring Boot
curl http://localhost:8081/api/users/1
```

### Get All Users
```powershell
# Quarkus
curl http://localhost:8091/api/users

# Spring Boot
curl http://localhost:8081/api/users
```

### Update User
```powershell
# Quarkus
curl -X PUT http://localhost:8091/api/users/1 `
  -H "Content-Type: application/json" `
  -d '{\"email\":\"newemail@example.com\",\"fullName\":\"Updated Name\"}'

# Spring Boot
curl -X PUT http://localhost:8081/api/users/1 `
  -H "Content-Type: application/json" `
  -d '{\"email\":\"newemail@example.com\",\"fullName\":\"Updated Name\"}'
```

### Delete User
```powershell
# Quarkus
curl -X DELETE http://localhost:8091/api/users/1

# Spring Boot
curl -X DELETE http://localhost:8081/api/users/1
```

## Build Commands

### Compile
```powershell
cd "Full stack upi/quarkus-user-service"
mvn clean compile
```

### Package
```powershell
cd "Full stack upi/quarkus-user-service"
mvn clean package
```

### Run Packaged Application
```powershell
cd "Full stack upi/quarkus-user-service"
mvn package
java -jar target/quarkus-app/quarkus-run.jar
```

### Native Build (Optional - requires GraalVM)
```powershell
cd "Full stack upi/quarkus-user-service"
mvn package -Pnative
./target/quarkus-user-service-1.0.0-runner
```

## Validation Commands

### Validate POM
```powershell
cd "Full stack upi/quarkus-user-service"
mvn validate
```

### Check Dependencies
```powershell
cd "Full stack upi/quarkus-user-service"
mvn dependency:tree
```

### Verify Build
```powershell
cd "Full stack upi/quarkus-user-service"
mvn verify
```

## Development Commands

### Clean Build
```powershell
cd "Full stack upi/quarkus-user-service"
mvn clean
```

### Format Code (if formatter configured)
```powershell
cd "Full stack upi/quarkus-user-service"
mvn formatter:format
```

### Run Tests
```powershell
cd "Full stack upi/quarkus-user-service"
mvn test
```

## Quarkus Dev Mode Features

### Access Dev UI
```
http://localhost:8091/q/dev
```

### Access Health Endpoint
```
http://localhost:8091/q/health
```

### Access Metrics
```
http://localhost:8091/q/metrics
```

### Access OpenAPI/Swagger
```
http://localhost:8091/q/swagger-ui
```

## Comparison Commands

### Compare Startup Times
```powershell
# Spring Boot
Measure-Command { 
    cd "Full stack upi/user-service"
    mvn spring-boot:run 
}

# Quarkus
Measure-Command { 
    cd "Full stack upi/quarkus-user-service"
    mvn quarkus:dev 
}
```

### Check Memory Usage
```powershell
# While services are running, check Task Manager
# Or use PowerShell:
Get-Process java | Select-Object ProcessName, @{Name="Memory(MB)";Expression={[math]::Round($_.WS / 1MB, 2)}}
```

### Run Comparison Script
```powershell
cd "Full stack upi"
.\compare-services.ps1
```

## Troubleshooting Commands

### Kill Process on Port
```powershell
# Find process on port 8091
netstat -ano | findstr :8091

# Kill process (replace PID with actual process ID)
taskkill /PID <PID> /F
```

### Clear Maven Cache
```powershell
cd "Full stack upi/quarkus-user-service"
mvn dependency:purge-local-repository
```

### Reset H2 Database
```powershell
# Database is in-memory, just restart the service
# Or delete file if using file-based H2
Remove-Item "Full stack upi/quarkus-user-service/data" -Recurse -Force
```

## Docker Commands (Future)

### Build Docker Image
```powershell
cd "Full stack upi/quarkus-user-service"
docker build -f src/main/docker/Dockerfile.jvm -t quarkus-user-service:latest .
```

### Run Docker Container
```powershell
docker run -p 8091:8091 quarkus-user-service:latest
```

### Build Native Docker Image
```powershell
cd "Full stack upi/quarkus-user-service"
docker build -f src/main/docker/Dockerfile.native -t quarkus-user-service:native .
```

## Performance Testing

### Simple Load Test (using curl in loop)
```powershell
# Test Quarkus
for ($i=1; $i -le 100; $i++) {
    Measure-Command { curl http://localhost:8091/api/users/health } | 
    Select-Object TotalMilliseconds
}

# Test Spring Boot
for ($i=1; $i -le 100; $i++) {
    Measure-Command { curl http://localhost:8081/api/users/health } | 
    Select-Object TotalMilliseconds
}
```

### Using Apache Bench (if installed)
```powershell
# Quarkus
ab -n 1000 -c 10 http://localhost:8091/api/users/health

# Spring Boot
ab -n 1000 -c 10 http://localhost:8081/api/users/health
```

## Git Commands

### Commit Migration
```powershell
cd "Full stack upi"
git add quarkus-user-service/
git add *.md
git add *.ps1
git commit -m "feat: migrate User Service to Quarkus"
```

### Create Branch for Migration
```powershell
cd "Full stack upi"
git checkout -b feature/quarkus-migration
git add .
git commit -m "feat: complete Quarkus User Service migration"
git push origin feature/quarkus-migration
```

## Quick Test Sequence

### Full Test Flow
```powershell
# 1. Start service
cd "Full stack upi/quarkus-user-service"
mvn quarkus:dev

# 2. Wait for startup, then in another terminal:

# 3. Health check
curl http://localhost:8091/api/users/health

# 4. Register user
curl -X POST http://localhost:8091/api/users/register -H "Content-Type: application/json" -d '{\"username\":\"john\",\"email\":\"john@test.com\",\"phone\":\"+1234567890\",\"fullName\":\"John Doe\"}'

# 5. Login
curl -X POST http://localhost:8091/api/users/login -H "Content-Type: application/json" -d '{\"identifier\":\"john\"}'

# 6. Get user
curl http://localhost:8091/api/users/1

# 7. Update user
curl -X PUT http://localhost:8091/api/users/1 -H "Content-Type: application/json" -d '{\"email\":\"john.updated@test.com\"}'

# 8. Get all users
curl http://localhost:8091/api/users

# 9. Validate user
curl http://localhost:8091/api/users/1/validate

# 10. Delete user
curl -X DELETE http://localhost:8091/api/users/1
```

## Environment Variables

### Set Custom Port
```powershell
$env:QUARKUS_HTTP_PORT=8095
mvn quarkus:dev
```

### Set Log Level
```powershell
$env:QUARKUS_LOG_LEVEL="DEBUG"
mvn quarkus:dev
```

### Set Database URL
```powershell
$env:QUARKUS_DATASOURCE_JDBC_URL="jdbc:h2:file:./data/userdb"
mvn quarkus:dev
```

## Useful Aliases (Optional)

Add to PowerShell profile:
```powershell
# Edit profile
notepad $PROFILE

# Add these aliases:
function Start-QuarkusUser { cd "Full stack upi/quarkus-user-service"; mvn quarkus:dev }
function Start-SpringUser { cd "Full stack upi/user-service"; mvn spring-boot:run }
function Test-QuarkusHealth { curl http://localhost:8091/api/users/health }
function Test-SpringHealth { curl http://localhost:8081/api/users/health }

# Usage:
Start-QuarkusUser
Test-QuarkusHealth
```

---

**Tip:** Keep this file open in a separate window for quick reference during testing!
