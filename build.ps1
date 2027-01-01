param(
    [string]$Python = "",
    [switch]$NoClean
)

$ErrorActionPreference = "Stop"
Set-Location -LiteralPath $PSScriptRoot

if (-not $Python) {
    $venvPython = Join-Path $PSScriptRoot ".venv\Scripts\python.exe"
    if (Test-Path -LiteralPath $venvPython) {
        $Python = $venvPython
    } else {
        $Python = "python"
    }
}

$required = @(
    "main.py",
    "jieli_ble.py",
    "auth_kat.py",
    "assets\icon.ico",
    "assets\chevron_down.png",
    "assets\devices\ultima_boom_141.png"
)
foreach ($item in $required) {
    if (-not (Test-Path -LiteralPath (Join-Path $PSScriptRoot $item))) {
        throw "Missing required file: $item"
    }
}

$pyInstallerArgs = @(
    "--noconfirm",
    "--windowed",
    "--onefile",
    "--name", "UltimaLink",
    "--icon", "assets\icon.ico",
    "--add-data", "assets;assets",
    "--collect-all", "winrt",
    "--collect-all", "bleak",
    "--collect-all", "pystray",
    "main.py"
)
if (-not $NoClean) {
    $pyInstallerArgs = @("--clean") + $pyInstallerArgs
}

Write-Host "Using Python: $Python"
& $Python -m PyInstaller @pyInstallerArgs
if ($LASTEXITCODE -ne 0) {
    throw "PyInstaller build failed with exit code $LASTEXITCODE"
}

$exe = Join-Path $PSScriptRoot "dist\UltimaLink.exe"
if (-not (Test-Path -LiteralPath $exe)) {
    throw "Build finished but $exe was not created"
}
$sizeMb = [math]::Round((Get-Item -LiteralPath $exe).Length / 1MB, 1)
Write-Host "Built $exe ($sizeMb MB)"
