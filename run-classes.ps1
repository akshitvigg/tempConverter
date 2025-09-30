$ErrorActionPreference = 'Stop'

$srcDir = Join-Path $PSScriptRoot 'src'
$outDir = Join-Path $PSScriptRoot 'out'

if (Test-Path $outDir) { Remove-Item $outDir -Recurse -Force }
New-Item -ItemType Directory -Path $outDir | Out-Null

$sources = Get-ChildItem -Path $srcDir -Recurse -Filter *.java | ForEach-Object { $_.FullName }
if (-not $sources) { throw 'No source files found under src/' }

if (-not (Get-Command javac -ErrorAction SilentlyContinue)) {
  throw 'javac not found. Install a JDK and ensure javac is on PATH.'
}

Write-Host 'Compiling...'
& javac --release 17 -d $outDir $sources
if ($LASTEXITCODE -ne 0) { throw 'Compilation failed' }

Write-Host 'Running application...'
& java -cp $outDir com.akshit.tempconverter.Main


