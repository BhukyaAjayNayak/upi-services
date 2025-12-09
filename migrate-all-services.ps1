# Automated Spring Boot to Quarkus Migration Script
# This script migrates Account, Transaction, and Utility services

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "  Spring Boot to Quarkus Migration" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

$services = @(
    @{Name="account-service"; Port=8092; OldPort=8082},
    @{Name="transaction-service"; Port=8093; OldPort=8083},
    @{Name="utility-service"; Port=8094; OldPort=8084}
)

foreach ($service in $services) {
    $serviceName = $service.Name
    $quarkusName = "quarkus-$serviceName"
    
    Write-Host "Migrating $serviceName..." -ForegroundColor Yellow
    
    # Create directory structure
    $basePath = ".\$quarkusName\src\main"
    $resourcesPath = "$basePath\resources"
    
    New-Item -ItemType Directory -Force -Path $resourcesPath | Out-Null
    
    # Copy Java source files
    if (Test-Path ".\$serviceName\src\main\java") {
        Write-Host "  Copying Java source files..." -ForegroundColor Gray
        Copy-Item -Path ".\$serviceName\src\main\java\*" -Destination "$basePath\java\" -Recurse -Force
    }
    
    # Create application.properties
    $appProps = @"
# Application Configuration
quarkus.application.name=$quarkusName
quarkus.http.port=$($service.Port)

# Database Configuration
quarkus.datasource.db-kind=h2
quarkus.datasource.jdbc.url=jdbc:h2:mem:${serviceName}db;DB_CLOSE_DELAY=-1
quarkus.datasource.username=sa
quarkus.datasource.password=
quarkus.hibernate-orm.database.generation=drop-and-create
quarkus.hibernate-orm.log.sql=true

# CORS Configuration
quarkus.http.cors=true
quarkus.http.cors.origins=http://localhost:3000,http://localhost:5173
quarkus.http.cors.methods=GET,POST,PUT,DELETE,OPTIONS

# Health Check
quarkus.smallrye-health.root-path=/actuator/health

# Logging
quarkus.log.level=INFO
quarkus.log.category."com.upi".level=DEBUG

# Dev Mode
%dev.quarkus.log.console.color=true
"@
    
    Set-Content -Path "$resourcesPath\application.properties" -Value $appProps
    
    Write-Host "  ✓ Created $quarkusName (Port: $($service.Port))" -ForegroundColor Green
}

Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "Migration Structure Created!" -ForegroundColor Green
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""
Write-Host "Next Steps:" -ForegroundColor Yellow
Write-Host "1. Review the copied Java files in each quarkus-*-service folder"
Write-Host "2. Update annotations:"
Write-Host "   - @Autowired → @Inject"
Write-Host "   - @Service → @ApplicationScoped"
Write-Host "   - @RestController → @Path"
Write-Host "   - @GetMapping → @GET"
Write-Host "3. Update entities to extend PanacheEntity"
Write-Host "4. Update repositories to use Panache pattern"
Write-Host "5. Test each service with: mvn quarkus:dev"
Write-Host ""
Write-Host "Port Mapping:" -ForegroundColor Cyan
Write-Host "  User Service:        8081 → 8091 ✓ (Complete)"
Write-Host "  Account Service:     8082 → 8092"
Write-Host "  Transaction Service: 8083 → 8093"
Write-Host "  Utility Service:     8084 → 8094"
Write-Host ""
