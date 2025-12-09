# Compare Spring Boot vs Quarkus User Services
Write-Host "=== UPI User Service Comparison ===" -ForegroundColor Cyan
Write-Host ""

Write-Host "Spring Boot User Service:" -ForegroundColor Green
Write-Host "  Port: 8081"
Write-Host "  Location: user-service/"
Write-Host "  Start: mvn spring-boot:run"
Write-Host "  Startup Time: ~5-10 seconds"
Write-Host "  Memory: ~200-300 MB"
Write-Host ""

Write-Host "Quarkus User Service:" -ForegroundColor Magenta
Write-Host "  Port: 8091"
Write-Host "  Location: quarkus-user-service/"
Write-Host "  Start: mvn quarkus:dev"
Write-Host "  Startup Time: ~1-2 seconds"
Write-Host "  Memory: ~50-100 MB"
Write-Host ""

Write-Host "Test Endpoints:" -ForegroundColor Yellow
Write-Host "  Spring Boot: http://localhost:8081/api/users/health"
Write-Host "  Quarkus:     http://localhost:8091/api/users/health"
Write-Host ""

Write-Host "Both services have identical APIs and can run simultaneously!" -ForegroundColor Green
