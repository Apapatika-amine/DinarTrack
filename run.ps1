# Builds the debug APK, installs it on the running emulator/device and launches it.
$ErrorActionPreference = 'Stop'

$env:JAVA_HOME = 'C:\Users\AMINE\Android\jdk-17'
$env:ANDROID_HOME = "$env:LOCALAPPDATA\Android\Sdk"
$env:ANDROID_SDK_ROOT = $env:ANDROID_HOME
$adb = Join-Path $env:ANDROID_HOME 'platform-tools\adb.exe'
$apk = Join-Path $PSScriptRoot 'app\build\outputs\apk\debug\app-debug.apk'

Write-Host 'Building debug APK...' -ForegroundColor Cyan
& (Join-Path $PSScriptRoot 'gradlew.bat') assembleDebug
if ($LASTEXITCODE -ne 0) { throw "Gradle build failed ($LASTEXITCODE)." }

Write-Host 'Checking for a connected device...' -ForegroundColor Cyan
$devices = & $adb devices | Select-String 'device$'
if (-not $devices) {
    throw 'No emulator/device connected. Start one in Android Studio Device Manager or run the emulator command from README.md.'
}

Write-Host 'Installing...' -ForegroundColor Cyan
& $adb install -r $apk

Write-Host 'Launching DinarTrack...' -ForegroundColor Cyan
& $adb shell am start -n 'com.dinartapp/.navigation.MainActivity'
