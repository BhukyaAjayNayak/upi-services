# Troubleshooting Build Issues

## Common Build Errors and Solutions

### 1. BUILD FAILURE - Maven Plugin Error

**Error Message:**
```
[ERROR] Failed to execute goal io.quarkus.platform:quarkus-maven-plugin:3.6.4:dev (default-cli) on project quarkus-xxx-service
```

**Solution:**
This was fixed by adding the surefire and failsafe plugins to all pom.xml files. The fix has been applied to all services.

**What was done:**
- Added `maven-surefire-plugin` version 3.0.0
- Added `maven-failsafe-plugin` version 3.0.0
- Configured proper system properties for JBoss LogManager

### 2. Debug Port Conflict Warning

**Warning Message:**
```
Changed debug port to 64651 because of a port conflict
```

**This is NOT an error!** This is a normal warning when running multiple Quarkus services simultaneously.

**Explanation:**
- Quarkus uses port 5005 for debugging by default
- When you run multiple services, only the first one gets port 5005
- Other services automatically pick different debug ports
- Your service will still start successfully

**How to verify service started:**
Look for this message in the console:
```
Quarkus X.X.X started in X.XXXs. Listening on: http://localhost:XXXX
```

### 3. Port Already in Use

**Error Message:**
```
Port 8091 is already in use
```

**Solution:**
1. Check if the service is already running:
   ```powershell
   netstat -ano | findstr :8091
   ```

2. Kill the process using the port:
   ```powershell
   taskkill /PID <process_id> /F
   ```

3. Or change the port in `application.properties`:
   ```properties
   quarkus.http.port=8095
   ```

### 4. Maven Not Found

**Error Message:**
```
mvn : The term 'mvn' is not recognized
```

**Solution:**
1. Install Maven from https://maven.apache.org/download.cgi
2. Add Maven to your PATH environment variable
3. Restart your terminal/PowerShell

### 5. Java Version Mismatch

**Error Message:**
```
Invalid target release: 17
```

**Solution:**
1. Install Java 17 or higher
2. Set JAVA_HOME environment variable:
   ```powershell
   $env:JAVA_HOME = "C:\Program Files\Java\jdk-17"
   ```

3. Verify Java version:
   ```powershell
   java -version
   ```

### 6. Compilation Errors

**Error Message:**
```
[ERROR] COMPILATION ERROR
```

**Solution:**
1. Clean the project:
   ```powershell
   mvn clean
   ```

2. Recompile:
   ```powershell
   mvn compile
   ```

3. If still failing, check for:
   - Missing imports
   - Syntax errors
   - Incorrect package names

### 7. Database Connection Issues

**Error Message:**
```
Unable to create requested service [org.hibernate.engine.jdbc.env.spi.JdbcEnvironment]
```

**Solution:**
This shouldn't happen with H2 in-memory database, but if it does:

1. Check `application.properties` has correct H2 configuration:
   ```properties
   quarkus.datasource.db-kind=h2
   quarkus.datasource.jdbc.url=jdbc:h2:mem:testdb
   ```

2. Ensure H2 dependency is in pom.xml:
   ```xml
   <dependency>
       <groupId>io.quarkus</groupId>
       <artifactId>quarkus-jdbc-h2</artifactId>
   </dependency>
   ```

## How to Start Services Correctly

### Option 1: Start All Services at Once
```powershell
cd "Full stack upi"
.\start-all-services.ps1
```

This will open 4 separate PowerShell windows, one for each service.

### Option 2: Start Services Individually

**Terminal 1 - User Service:**
```powershell
cd "Full stack upi/quarkus-user-service"
mvn quarkus:dev
```

**Terminal 2 - Account Service:**
```powershell
cd "Full stack upi/account-service"
mvn quarkus:dev
```

**Terminal 3 - Transaction Service:**
```powershell
cd "Full stack upi/transaction-service"
mvn quarkus:dev
```

**Terminal 4 - Utility Service:**
```powershell
cd "Full stack upi/utility-service"
mvn quarkus:dev
```

## Verification Steps

After starting services, verify they're running:

### 1. Check Console Output
Look for:
```
Quarkus X.X.X started in X.XXXs. Listening on: http://localhost:XXXX
```

### 2. Test Health Endpoints

```powershell
# User Service
curl http://localhost:8091/api/users/health

# Account Service
curl http://localhost:8092/api/accounts/health

# Transaction Service
curl http://localhost:8093/api/transactions/health

# Utility Service
curl http://localhost:8094/api/utility/health
```

All should return: `"Service is running"` or similar message.

### 3. Check Ports

```powershell
netstat -ano | findstr "8091 8092 8093 8094"
```

You should see all 4 ports in LISTENING state.

## Performance Tips

### 1. First Startup is Slower
- First time: 30-60 seconds (Maven downloads dependencies)
- Subsequent starts: 5-10 seconds

### 2. Hot Reload
Quarkus supports hot reload in dev mode:
- Make code changes
- Save the file
- Changes apply automatically (no restart needed)

### 3. Memory Usage
Each service uses ~50-100 MB RAM. Total for all 4 services: ~200-400 MB.

## Getting Help

If you encounter issues not covered here:

1. Check the full error message in the console
2. Look for stack traces
3. Check if Maven dependencies are downloaded
4. Verify Java and Maven versions
5. Try `mvn clean compile` first

## Service Ports Reference

| Service | Port | Health Endpoint |
|---------|------|----------------|
| User Service | 8091 | http://localhost:8091/api/users/health |
| Account Service | 8092 | http://localhost:8092/api/accounts/health |
| Transaction Service | 8093 | http://localhost:8093/api/transactions/health |
| Utility Service | 8094 | http://localhost:8094/api/utility/health |

## Debug Ports (Auto-assigned)

When running multiple services, debug ports are automatically assigned:
- First service: 5005 (default)
- Second service: Random port (e.g., 64651)
- Third service: Random port
- Fourth service: Random port

**This is normal and expected behavior!**
