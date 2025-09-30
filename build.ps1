$ErrorActionPreference = 'Stop'

$srcDir = Join-Path $PSScriptRoot 'src'
$outDir = Join-Path $PSScriptRoot 'out'
$jarPath = Join-Path $PSScriptRoot 'temp-converter.jar'

# Resolve jar tool
function Resolve-Tool {
  param(
    [Parameter(Mandatory=$true)][string]$Name
  )
  if ($env:JAVA_HOME) {
    $candidate = Join-Path $env:JAVA_HOME "bin/$Name.exe"
    if (Test-Path $candidate) { return $candidate }
  }
  $cmd = Get-Command $Name -ErrorAction SilentlyContinue
  if ($cmd) { return $cmd.Path }
  $cmd = Get-Command "$Name.exe" -ErrorAction SilentlyContinue
  if ($cmd) { return $cmd.Path }
  throw "Required tool '$Name' not found. Ensure JDK is installed and JAVA_HOME or PATH is set."
}

$jarExe = Resolve-Tool -Name 'jar'

if (Test-Path $outDir) { Remove-Item $outDir -Recurse -Force }
New-Item -ItemType Directory -Path $outDir | Out-Null

$sources = Get-ChildItem -Path $srcDir -Recurse -Filter *.java | ForEach-Object { $_.FullName }

if (-not $sources) { throw 'No source files found under src/' }

Write-Host 'Compiling sources...'
& javac --release 17 -d $outDir $sources
if ($LASTEXITCODE -ne 0) { throw 'Compilation failed' }

Write-Host 'Creating manifest and JAR...'
$manifest = @"
Manifest-Version: 1.0
Main-Class: com.akshit.tempconverter.Main

"@
$manifestFile = Join-Path $outDir 'MANIFEST.MF'
Set-Content -Path $manifestFile -Value $manifest

Push-Location $outDir
try {
  if (Test-Path $jarPath) { Remove-Item $jarPath -Force }
  & $jarExe cfm $jarPath MANIFEST.MF .
  if ($LASTEXITCODE -ne 0) { throw 'Jar creation failed' }
} finally {
  Pop-Location
}

Write-Host "Built $jarPath"


