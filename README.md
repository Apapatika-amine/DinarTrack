# DinarTrack

A small offline personal-finance app for tracking income, expenses and monthly
budgets in Algerian Dinars (DZD). Built with Kotlin, Jetpack Compose, Room and
DataStore.

## Screens

- **Home** – total balance, income/expenses, this month's summary, recent
  transactions and budgets.
- **Transactions** – full list with All / Income / Expenses filters, add and
  delete transactions.
- **Statistics** – this month's income, expenses and balance plus per-category
  breakdowns.
- **Budgets** – monthly budgets per category with spent/remaining progress.
- **Settings** – theme (system/light/dark), language preference and app info.

All data is stored locally in a Room database; the app never uses the network.

## Project fixes applied

The original project did not compile. The following was repaired:

- Reworked the Gradle build (broken Compose BOM usage, invalid Compose/Kotlin
  version pairing, unused Hilt dependency removed).
- Added the missing Gradle wrapper (`gradlew`, `gradlew.bat`, `gradle/wrapper`).
- Fixed the manifest (wrong `MainActivity` package, missing app class, missing
  theme/icon resources, missing backup XML references).
- Added missing resources: `themes.xml`, launcher icon.
- Made all ViewModels consistent (`AndroidViewModel` + Room/DataStore) instead of
  referencing non-existent APIs (`applicationContext`, `executeAsFlow`, Hilt).
- Fixed the domain/use-case layer (broken `Calendar` usage, wrong return types,
  undefined methods) and the `DataStoreManager` delegate/keys.
- Rewrote all five screens so they compile and bind to real UI state, with a
  shared bottom navigation and an add-transaction dialog.

## Requirements

- Android Studio (installed on this machine) or the command line.
- **JDK 17** — required by Android Gradle Plugin 8.2.2. The Android Studio
  bundled runtime on this machine is Java 25, which is too new for AGP 8.2.2.
  A JDK 17 is installed at:

  ```
  C:\Users\AMINE\Android\jdk-17
  ```

- Android SDK with **platform API 34** (`compileSdk = 34`, matching
  `targetSdk = 34`) and build-tools 36.0.0, at
  `C:\Users\AMINE\AppData\Local\Android\Sdk` (already set in
  `local.properties`).

## Continuous integration & releases

Every push and pull request builds the debug APK on GitHub Actions
(`.github/workflows/android.yml`). The APK is available as a workflow artifact.

Pushing a version tag (for example `v1.0.0`) additionally publishes a GitHub
Release with the APK attached:

```powershell
git tag -a v1.0.1 -m "DinarTrack 1.0.1"
git push origin v1.0.1
```

Download the latest APK from the
[Releases page](https://github.com/Apapatika-amine/DinarTrack/releases).

## Run with Android Studio (recommended)

1. Open the `DinarTrack` folder in Android Studio.
2. Set the Gradle JDK to JDK 17:
   **Settings → Build, Execution, Deployment → Build Tools → Gradle →
   Gradle JDK → Add JDK…** and choose `C:\Users\AMINE\Android\jdk-17`.
3. Let Gradle sync.
4. Start an emulator (Device Manager → `Medium_Phone_API_37.0`) or connect a
   phone with USB debugging.
5. Click **Run ▶** (`Shift+F10`). The app installs and opens.

## Run from the command line

A helper script is provided:

```powershell
.\run.ps1
```

It sets `JAVA_HOME` to the JDK 17, builds the debug APK, installs it on the
running emulator/device and launches the app.

Manual equivalent:

```powershell
$env:JAVA_HOME = 'C:\Users\AMINE\Android\jdk-17'
$env:ANDROID_HOME = "$env:LOCALAPPDATA\Android\Sdk"
.\gradlew.bat assembleDebug
& "$env:ANDROID_HOME\platform-tools\adb.exe" install -r .\app\build\outputs\apk\debug\app-debug.apk
& "$env:ANDROID_HOME\platform-tools\adb.exe" shell am start -n com.dinartapp/.navigation.MainActivity
```

If the emulator crashes on this host (the Intel GPU/Vulkan driver can be
unstable), start it with software rendering:

```powershell
& "$env:LOCALAPPDATA\Android\Sdk\emulator\emulator.exe" -avd "Medium_Phone_API_37.0" -gpu swiftshader_indirect
```

The debug APK is produced at:

```
app\build\outputs\apk\debug\app-debug.apk
```
