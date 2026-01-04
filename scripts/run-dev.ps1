<#
PowerShell helper to run the application for development.
Usage:
  ./scripts/run-dev.ps1            # run using H2 dev profile
  ./scripts/run-dev.ps1 -UseDocker  # start MySQL via docker compose then run
#>
param(
    [switch]$UseDocker
)

if ($UseDocker) {
    Write-Host "Starting MySQL with Docker Compose..."
    docker compose up -d
}

if (-not $Env:JAVA_HOME) {
    Write-Host "WARNING: JAVA_HOME is not set. You can set it like:`$Env:JAVA_HOME='C:\\Users\\admin\\.jdk\\jdk-21.0.8'`"
} else {
    Write-Host "Using JAVA_HOME=$Env:JAVA_HOME"
}

Write-Host "Starting Spring Boot (dev profile -> H2)..."
& .\mvnw -Dspring-boot.run.profiles=dev spring-boot:run
