# Erzeugt aus den Original-Logos (branding/source) alle Größen für Launcher, Mod und GitHub.
# Aufruf:  powershell -ExecutionPolicy Bypass -File branding\resize.ps1
Add-Type -AssemblyName System.Drawing
$root = Split-Path -Parent $PSScriptRoot
$src = Join-Path $PSScriptRoot 'source'

function Resize([string]$from, [string]$to, [int]$width) {
    $img = [System.Drawing.Image]::FromFile((Join-Path $src $from))
    $height = [int][Math]::Round($img.Height * $width / $img.Width)
    $bmp = New-Object System.Drawing.Bitmap $width, $height, ([System.Drawing.Imaging.PixelFormat]::Format32bppArgb)
    $g = [System.Drawing.Graphics]::FromImage($bmp)
    $g.InterpolationMode = [System.Drawing.Drawing2D.InterpolationMode]::HighQualityBicubic
    $g.SmoothingMode = [System.Drawing.Drawing2D.SmoothingMode]::HighQuality
    $g.PixelOffsetMode = [System.Drawing.Drawing2D.PixelOffsetMode]::HighQuality
    $g.CompositingQuality = [System.Drawing.Drawing2D.CompositingQuality]::HighQuality
    $attr = New-Object System.Drawing.Imaging.ImageAttributes
    $attr.SetWrapMode([System.Drawing.Drawing2D.WrapMode]::TileFlipXY)
    $g.DrawImage($img, (New-Object System.Drawing.Rectangle 0, 0, $width, $height), 0, 0, $img.Width, $img.Height, [System.Drawing.GraphicsUnit]::Pixel, $attr)
    $target = Join-Path $root $to
    New-Item -ItemType Directory -Force -Path (Split-Path -Parent $target) | Out-Null
    $bmp.Save($target, [System.Drawing.Imaging.ImageFormat]::Png)
    $g.Dispose(); $bmp.Dispose(); $img.Dispose()
    Write-Output ("{0,-60} {1}x{2}" -f $to, $width, $height)
}

# Launcher
Resize '04_ezclient_launcher_icon.png' 'launcher\assets\icon.png' 512
Resize '04_ezclient_launcher_icon.png' 'launcher\assets\icon-64.png' 64
Resize '01_ezclient_main_logo.png'     'launcher\assets\logo-main.png' 720
Resize '03_ezclient_startup_splash.png' 'launcher\assets\wordmark.png' 1200
Resize '02_ezclient_ingame_menu_title.png' 'launcher\assets\wordmark-alt.png' 1200
Copy-Item (Join-Path $src '04_ezclient_launcher_icon.ico') (Join-Path $root 'launcher\assets\icon.ico') -Force

# Mod (im Spiel)
Resize '04_ezclient_launcher_icon.png' 'mod\src\main\resources\assets\ezclient\icon.png' 256
Resize '04_ezclient_launcher_icon.png' 'mod\src\main\resources\assets\ezclient\textures\gui\mark.png' 128
Resize '02_ezclient_ingame_menu_title.png' 'mod\src\main\resources\assets\ezclient\textures\gui\title.png' 1024
Resize '03_ezclient_startup_splash.png' 'mod\src\main\resources\assets\ezclient\textures\gui\splash.png' 1024

# GitHub / README
Resize '03_ezclient_startup_splash.png' 'docs\banner.png' 1000
Resize '04_ezclient_launcher_icon.png' 'docs\icon.png' 256
Resize '04_ezclient_launcher_icon.png' 'docs\github-avatar.png' 500
