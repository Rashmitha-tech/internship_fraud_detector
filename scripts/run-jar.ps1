<#
Run the packaged jar with an explicit JAVA_HOME.
Usage:
  ./scripts/run-jar.ps1            # run jar with existing JAVA_HOME
  ./scripts/run-jar.ps1 -JavaHome 'C:\\Users\\admin\\.jdk\\jdk-21.0.8' -Profile dev
#>
param(
    [string]$JavaHome,
    [string]$Profile = 'dev'
)
if ($JavaHome) { $Env:JAVA_HOME = $JavaHome }
if (-not $Env:JAVA_HOME) { Write-Host "ERROR: JAVA_HOME not set"; exit 1 }
$jar = Get-ChildItem -Path .\target -Filter "*.jar" | Select-Object -Last 1
if (-not $jar) { Write-Host "ERROR: No jar found in target/ — run 'mvn -DskipTests package' first"; exit 1 }
Write-Host "Running $($jar.Name) with JAVA_HOME=$Env:JAVA_HOME (profile=$Profile)"
& "$Env:JAVA_HOME\\bin\\java.exe" -jar "${jar.FullName}" --spring.profiles.active=$Profile
