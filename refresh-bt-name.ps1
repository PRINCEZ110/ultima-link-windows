$ErrorActionPreference = 'Stop'
$temp = 'C:\Users\lenovo\AppData\Local\Temp\opencode'
$backup = Join-Path $temp 'bt-cache-refresh-backup'
New-Item -ItemType Directory -Force -Path $backup | Out-Null
$keys = 'c6fb4ef4f3b1','c6fb4eb04a29','8a05bf69c436'
$base = 'HKLM:\SYSTEM\CurrentControlSet\Services\BTHPORT\Parameters\Devices'
foreach ($k in $keys) {
    $p = "$base\$k"
    if (Test-Path $p) {
        & reg.exe export "HKLM\SYSTEM\CurrentControlSet\Services\BTHPORT\Parameters\Devices\$k" "$backup\$k.reg" /y | Out-Null
        Write-Output "BACKUP $k exit=$LASTEXITCODE"
        $nameProp = Get-ItemProperty -Path $p -Name Name -ErrorAction SilentlyContinue
        if ($nameProp) {
            Remove-ItemProperty -Path $p -Name Name -ErrorAction SilentlyContinue
            Write-Output "REMOVED Name from $k"
        } else {
            Write-Output "NO Name in $k"
        }
    }
}
Restart-Service -Name bthserv -Force
Start-Sleep -Seconds 10
foreach ($k in $keys) {
    $p = "$base\$k"
    if (Test-Path $p) {
        $np = Get-ItemProperty -Path $p -Name Name -ErrorAction SilentlyContinue
        $fp = Get-ItemProperty -Path $p -Name FriendlyName -ErrorAction SilentlyContinue
        $ns = if ($np.Name -is [byte[]]) { [Text.Encoding]::UTF8.GetString($np.Name).TrimEnd([char]0) } elseif ($np.Name) { $np.Name } else { '<none>' }
        $fs = if ($fp.FriendlyName -is [byte[]]) { [Text.Encoding]::UTF8.GetString($fp.FriendlyName).TrimEnd([char]0) } elseif ($fp.FriendlyName) { $fp.FriendlyName } else { '<none>' }
        Write-Output "$k Name='$ns' FriendlyName='$fs'"
    }
}
Write-Output '--- PnP names ---'
Get-PnpDevice -ErrorAction SilentlyContinue | Where-Object { $_.InstanceId -match 'C6FB4E' } | Select-Object Status, FriendlyName, InstanceId | Format-Table -AutoSize
