$ErrorActionPreference = 'Stop'
$projectRoot = $PSScriptRoot
$envFile = Join-Path $projectRoot '.env.local'
if (-not (Test-Path -LiteralPath $envFile)) {
    throw "Copy .env.example to .env.local and set DB_PASSWORD and JWT_SIGNER_KEY first."
}
foreach ($line in Get-Content -LiteralPath $envFile) {
    if ($line -match '^\s*(?:#|$)') { continue }
    $parts = $line.Split('=', 2)
    if ($parts.Count -ne 2) { throw "Invalid .env.local line: $line" }
    [Environment]::SetEnvironmentVariable($parts[0].Trim(), $parts[1].Trim(), 'Process')
}
if ([string]::IsNullOrWhiteSpace($env:JWT_SIGNER_KEY) -or [Text.Encoding]::UTF8.GetByteCount($env:JWT_SIGNER_KEY) -lt 64) {
    throw 'JWT_SIGNER_KEY must contain at least 64 bytes.'
}
if ([string]::IsNullOrWhiteSpace($env:DB_PASSWORD)) {
    throw 'DB_PASSWORD is empty in .env.local. Enter the password for your MySQL root user and save the file.'
}
Push-Location (Join-Path $projectRoot 'BE')
try { mvn spring-boot:run } finally { Pop-Location }
