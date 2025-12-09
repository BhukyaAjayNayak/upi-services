# Start Quarkus User Service
Write-Host "Starting Quarkus User Service on port 8091..." -ForegroundColor Green
Write-Host ""

Set-Location "quarkus-user-service"

Write-Host "Running in development mode with live reload..." -ForegroundColor Cyan
Write-Host "Press Ctrl+C to stop" -ForegroundColor Yellow
Write-Host ""

# Run Quarkus in dev mode
mvn quarkus:dev
