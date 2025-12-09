# Start All Quarkus Services
# This script starts all 4 Quarkus microservices in separate PowerShell windows

Write-Host "Starting all Quarkus services..." -ForegroundColor Green
Write-Host ""

# Get the base directory
$baseDir = Split-Path -Parent $MyInvocation.MyCommand.Path

# Service configurations
$services = @(
    @{Name="User Service"; Path="quarkus-user-service"; Port=8091},
    @{Name="Account Service"; Path="account-service"; Port=8092},
    @{Name="Transaction Service"; Path="transaction-service"; Port=8093},
    @{Name="Utility Service"; Path="utility-service"; Port=8094}
)

# Start each service in a new PowerShell window
foreach ($service in $services) {
    $servicePath = Join-Path $baseDir $service.Path
    $serviceName = $service.Name
    $port = $service.Port
    
    Write-Host "Starting $serviceName on port $port..." -ForegroundColor Cyan
    
    # Start in new PowerShell window
    Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd '$servicePath'; Write-Host 'Starting $serviceName...' -ForegroundColor Green; mvn quarkus:dev"
    
    # Wait a bit before starting next service
    Start-Sleep -Seconds 2
}

Write-Host ""
Write-Host "All services are starting..." -ForegroundColor Green
Write-Host ""
Write-Host "Service URLs:" -ForegroundColor Yellow
Write-Host "  User Service:        http://localhost:8091/api/users/health" -ForegroundColor White
Write-Host "  Account Service:     http://localhost:8092/api/accounts/health" -ForegroundColor White
Write-Host "  Transaction Service: http://localhost:8093/api/transactions/health" -ForegroundColor White
Write-Host "  Utility Service:     http://localhost:8094/api/utility/health" -ForegroundColor White
Write-Host ""
Write-Host "Wait 30-60 seconds for all services to start, then test the health endpoints." -ForegroundColor Yellow
Write-Host ""
Write-Host "Press any key to exit this window (services will continue running)..." -ForegroundColor Gray
$null = $Host.UI.RawUI.ReadKey("NoEcho,IncludeKeyDown")
