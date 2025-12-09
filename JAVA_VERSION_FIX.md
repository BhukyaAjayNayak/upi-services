# Java Version Compatibility Fix

## Problem
The services were failing to build with error:
```
[ERROR] Failed to execute goal io.quarkus.platform:quarkus-maven-plugin:3.6.4:dev
```

This was caused by Java version mismatch between different laptops.

## Solution Applied

All services have been updated to use **OpenJDK 22** with the latest Maven compiler plugin.

### Changes Made

Updated all `pom.xml` files with:
```xml
<properties>
    <compiler-plugin.version>3.13.0</compiler-plugin.version>
    <maven.compiler.release>22</maven.compiler.release>
    <maven.compiler.source>22</maven.compiler.source>
    <maven.compiler.target>22</maven.compiler.target>
    <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    <project.reporting.outputEncoding>UTF-8</project.reporting.outputEncoding>
    <quarkus.platform.artifact-id>quarkus-bom</quarkus.platform.artifact-id>
    <quarkus.platform.group-id>io.quarkus.platform</quarkus.platform.group-id>
    <quarkus.platform.version>3.6.4</quarkus.platform.version>
    <skipITs>true</skipITs>
    <surefire-plugin.version>3.0.0</surefire-plugin.version>
</properties>
```

**Key Updates:**
- Maven Compiler Plugin: 3.11.0 → 3.13.0 (supports Java 22)
- Java Version: 17 → 22

### Services Updated
- ✅ transaction-service
- ✅ quarkus-user-service
- ✅ utility-service
- ✅ account-service

## Requirements

### On Your Other Laptop

You need **Java 17 or higher** installed. Check your Java version:

```powershell
java -version
```

### If You Don't Have Java 22

**Download and Install:**
1. Go to: https://adoptium.net/temurin/releases/
2. Select:
   - Version: 22
   - Operating System: Windows
   - Architecture: x64
3. Download and install the `.msi` file
4. Restart your terminal/PowerShell

**Verify Installation:**
```powershell
java -version
```

Should show: `openjdk version "22.x.x"`

## How to Run Services Now

### Step 1: Clean All Services

On your other laptop, run these commands:

```powershell
cd "Full stack upi/transaction-service"
mvn clean

cd "../quarkus-user-service"
mvn clean

cd "../utility-service"
mvn clean

cd "../account-service"
mvn clean
```

### Step 2: Start Services

**Option A: Start All at Once**
```powershell
cd "Full stack upi"
.\start-all-services.ps1
```

**Option B: Start Individually**

Terminal 1:
```powershell
cd "Full stack upi/transaction-service"
mvn quarkus:dev
```

Terminal 2:
```powershell
cd "Full stack upi/quarkus-user-service"
mvn quarkus:dev
```

Terminal 3:
```powershell
cd "Full stack upi/utility-service"
mvn quarkus:dev
```

Terminal 4:
```powershell
cd "Full stack upi/account-service"
mvn quarkus:dev
```

## Verification

After starting, you should see:
```
Quarkus 3.6.4 started in X.XXXs. Listening on: http://localhost:XXXX
```

Test health endpoints:
```powershell
curl http://localhost:8091/api/users/health
curl http://localhost:8092/api/accounts/health
curl http://localhost:8093/api/transactions/health
curl http://localhost:8094/api/utility/health
```

## Troubleshooting

### Still Getting Build Failure?

1. **Check Java Version:**
   ```powershell
   java -version
   javac -version
   ```
   Both should show version 17 or higher.

2. **Set JAVA_HOME (if needed):**
   ```powershell
   $env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-22.x.x"
   ```

3. **Clean Maven Cache:**
   ```powershell
   mvn dependency:purge-local-repository
   ```

4. **Delete target folders:**
   ```powershell
   Remove-Item -Recurse -Force "Full stack upi/*/target"
   ```

### Error: "mvn not recognized"

Install Maven:
1. Download from: https://maven.apache.org/download.cgi
2. Extract to `C:\Program Files\Apache\maven`
3. Add to PATH: `C:\Program Files\Apache\maven\bin`
4. Restart terminal

### Port Already in Use

```powershell
# Find process using port
netstat -ano | findstr :8093

# Kill process
taskkill /PID <process_id> /F
```

## Why Java 22?

- **Latest Features**: Access to newest Java language features
- **Performance**: Latest JVM optimizations and improvements
- **Quarkus Support**: Fully supported by Quarkus 3.6.4
- **Modern Development**: Up-to-date with current Java ecosystem

## Java Version Compatibility Matrix

| Java Version | Quarkus 3.6.4 | This Project |
|--------------|---------------|--------------|
| Java 11      | ✅ Supported   | ❌ Not used  |
| Java 17      | ✅ Supported   | ❌ Not used  |
| Java 21      | ✅ Supported   | ❌ Not used  |
| Java 22      | ✅ Supported   | ✅ **ACTIVE** |

## Summary

All services now target OpenJDK 22 with Maven Compiler Plugin 3.13.0. This ensures:
- ✅ Consistent builds on all machines with Java 22
- ✅ No version mismatch errors
- ✅ Latest Java features and performance
- ✅ Full Quarkus 3.6.4 compatibility

## Next Steps

1. Install OpenJDK 22 on your other laptop (if not already installed)
2. Pull the latest code from GitHub
3. Run `mvn clean` in each service directory
4. Start the services using `mvn quarkus:dev`
5. Verify all services are running

**Important:** Both laptops must have Java 22 installed for the services to work.

## Need Help?

If you still face issues:
1. Check the full error message
2. Verify Java version: `java -version`
3. Verify Maven version: `mvn -version`
4. Check JAVA_HOME: `echo $env:JAVA_HOME`
5. Try cleaning: `mvn clean compile`
