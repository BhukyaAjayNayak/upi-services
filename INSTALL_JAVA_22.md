# Install Java 22 - Required for All Services

## ⚠️ IMPORTANT

All services are now configured for **Java 22**. You currently have Java 21 installed. You need to install Java 22 to run the services.

## Current Status

**Your System:**
- Current Java: OpenJDK 21.0.8 LTS
- Required Java: OpenJDK 22
- Status: ❌ Need to upgrade

**All Services Updated:**
- ✅ transaction-service → Java 22
- ✅ quarkus-user-service → Java 22
- ✅ utility-service → Java 22
- ✅ account-service → Java 22

## How to Install Java 22

### Step 1: Download Java 22

Go to: **https://adoptium.net/temurin/releases/**

Select:
- **Version**: 22
- **Operating System**: Windows
- **Architecture**: x64
- **Package Type**: JDK
- **File Type**: .msi (installer)

Click **Download**

### Step 2: Install Java 22

1. Run the downloaded `.msi` file
2. Follow the installation wizard
3. **Important**: Check these options during installation:
   - ✅ Set JAVA_HOME variable
   - ✅ Add to PATH
   - ✅ Associate .jar files

4. Complete the installation

### Step 3: Verify Installation

Open a **NEW** PowerShell window (important!) and run:

```powershell
java -version
```

You should see:
```
openjdk version "22.x.x"
OpenJDK Runtime Environment Temurin-22.x.x
OpenJDK 64-Bit Server VM Temurin-22.x.x
```

Also check:
```powershell
javac -version
```

Should show: `javac 22.x.x`

### Step 4: Verify JAVA_HOME

```powershell
echo $env:JAVA_HOME
```

Should show something like:
```
C:\Program Files\Eclipse Adoptium\jdk-22.x.x
```

## If You Have Multiple Java Versions

If you want to keep Java 21 and switch between versions:

### Option 1: Use JAVA_HOME (Recommended)

```powershell
# Set Java 22 as default
$env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-22.x.x"
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
```

### Option 2: Uninstall Java 21

1. Go to Windows Settings → Apps
2. Find "Eclipse Temurin JDK with Hotspot 21"
3. Click Uninstall
4. Install Java 22

## After Installing Java 22

### Clean All Services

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

### Test Compilation

```powershell
cd "Full stack upi/transaction-service"
mvn clean compile
```

You should see:
```
[INFO] BUILD SUCCESS
```

### Start Services

```powershell
cd "Full stack upi"
.\start-all-services.ps1
```

## For Your Other Laptop

Your other laptop also needs Java 22 installed. Follow the same steps above.

## Troubleshooting

### "java -version" still shows Java 21

1. Close ALL PowerShell/CMD windows
2. Open a NEW PowerShell window
3. Run `java -version` again

If still showing Java 21:
```powershell
# Manually set JAVA_HOME
$env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-22.0.0.0"
$env:Path = "$env:JAVA_HOME\bin;$env:Path"

# Verify
java -version
```

### Build still fails with "release version 22 not supported"

This means Maven is still using Java 21. Fix:

```powershell
# Check Maven's Java version
mvn -version
```

Look at the "Java version" line. If it shows 21, set JAVA_HOME:

```powershell
$env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-22.0.0.0"
mvn -version
```

Now it should show Java 22.

### Can't find Java 22 download

Direct link: https://github.com/adoptium/temurin22-binaries/releases

Look for: `OpenJDK22U-jdk_x64_windows_hotspot_22.x.x_x.msi`

## Why Java 22?

- ✅ Latest stable Java version
- ✅ Fully supported by Quarkus 3.6.4
- ✅ Latest performance improvements
- ✅ Modern language features
- ✅ Better tooling support

## Configuration Details

All `pom.xml` files now have:

```xml
<properties>
    <compiler-plugin.version>3.13.0</compiler-plugin.version>
    <maven.compiler.release>22</maven.compiler.release>
    <maven.compiler.source>22</maven.compiler.source>
    <maven.compiler.target>22</maven.compiler.target>
    ...
</properties>
```

**Maven Compiler Plugin 3.13.0** is required for Java 22 support.

## Quick Reference

| Item | Value |
|------|-------|
| Required Java Version | 22 |
| Current Java Version | 21 (needs upgrade) |
| Maven Compiler Plugin | 3.13.0 |
| Quarkus Version | 3.6.4 |
| Download Link | https://adoptium.net/temurin/releases/ |

## Next Steps

1. ✅ Install Java 22 (follow steps above)
2. ✅ Verify installation: `java -version`
3. ✅ Clean all services: `mvn clean`
4. ✅ Test compilation: `mvn clean compile`
5. ✅ Start services: `.\start-all-services.ps1`
6. ✅ Install Java 22 on your other laptop
7. ✅ Push changes to GitHub
8. ✅ Pull on other laptop and run

## Summary

All services are configured for Java 22. Install Java 22 on both laptops to run the services successfully.
