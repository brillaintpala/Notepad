# Build and verification

## Actual results (2026-12-13)

- Archive extracted after checking for absolute and parent-traversal ZIP paths.
- Full file inventory, hashes, manifest and JADX status inventory generated.
- Android Studio forensic staging project generated in `.local/android-project`.
- Decoded resource XML parsing passed (not resource linking).
- Attempted `gradle :app:assembleDebug` in the staged project. Shell failed with
  `gradle: command not found` (exit 127); log: `.local/build-attempt.log`.
- Java, javac, Gradle, Android SDK manager and adb are absent from this sandbox.
- No Java compilation, dependency resolution, APK assembly, signing, installation,
  emulator run, launch or functional UI test has succeeded or been verified.
- Standard Google/Maven/Gradle distribution hosts are outside this sandbox's
  permitted outbound hosts. A normal Android toolchain bootstrap is blocked here.

## Procedure on an authorized development machine

1. Confirm rights first; use test accounts and an isolated device.
2. Install Android Studio, JDK 17, Android SDK platform 33 and suitable build tools.
3. Install trusted Gradle 8.9; open the repository root (public partial app) or
   `.local/android-project` (full private forensic staging copy) in Android Studio.
   AGP 8.7.3 is explicitly a reconstruction choice. A wrapper was not recovered;
   generate a trusted Gradle 8.9 wrapper when dependency/network access is available.
4. Resolve the source, dependency, generated-code and resource-ID blockers described
   in INSPECTION.md. A sync failure is not evidence of successful reconstruction.
5. Configure `sdk.dir` in untracked `local.properties`, or `ANDROID_HOME`.
6. From the staged project run:

   ```sh
   gradle :app:assembleDebug :app:lintDebug
   ```

7. Only after successful assembly, with an ARM-compatible authorized test device:

   ```sh
   adb devices
   adb install app/build/outputs/apk/debug/app-debug.apk
   adb shell monkey -p com.zui.notes -c android.intent.category.LAUNCHER 1
   adb logcat
   ```

The debug signature will differ from the original OEM signature. Do not uninstall
an existing installation with valuable notes. Use a separate test device/profile;
install-over and signature-restricted APIs may fail. No OEM signature is recreated.

## Required acceptance checks

Fresh launch; create/edit/save/reopen/delete notes; handwriting and recognition;
audio record/playback; image import/camera; permission denial; screen rotation and
night/tablet layouts; widgets; process death/database persistence; export/share;
account and sync using authorized test services only. Test offline and unsupported
OEM-service cases. Record device model/API, build logs and crash logs, and capture
screenshots only after confirming no personal data is shown.

## Public subset verification

The public module is a subset of the local evidence project; missing vendor SDKs
and assets are intentional exclusions, not resolved dependencies. A second build
attempt from the repository root also fails before Gradle execution because the
command is unavailable. No successful Android build or run is claimed for either
project. Recovery-tool tests do not test the Android app.
