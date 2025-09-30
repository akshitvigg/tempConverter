$ErrorActionPreference = 'Stop'

$jarPath = Join-Path $PSScriptRoot 'temp-converter.jar'
if (-not (Test-Path $jarPath)) {
  Write-Host 'Jar not found. Building first...'
  & (Join-Path $PSScriptRoot 'build.ps1')
}

Write-Host 'Running Temperature Converter...'
& java -jar $jarPath


