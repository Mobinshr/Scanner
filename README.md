# Scanner

**Current release:** 1.0.8 (versionCode 9).  
**Release tag:** `v1.0.8`  
**Release APK:** `scanner-v1.0.8.apk`

A native Android QR code scanner built with Kotlin, Jetpack Compose, Material 3, CameraX and Google ML Kit.

## App details

- **Application ID:** `com.mobin.scanner`
- **Minimum Android:** Android 10 (API 29)
- **Target SDK:** 35
- **UI:** Jetpack Compose + Material 3
- **Camera:** CameraX
- **QR recognition:** Google ML Kit Barcode Scanning

## Features

- Live scanning of QR codes and common 1D/2D barcode formats using the rear camera
- Scan QR codes and supported barcodes from images selected through the system photo picker
- Flashlight toggle
- Result preview with copy and share actions
- Open detected web links
- Local scan history (up to 100 recent results)
- System light and dark theme support
- Persian right-to-left interface

## Automated quality checks

GitHub Actions runs JVM unit tests and a release Kotlin compilation before signing and publishing. Unit tests cover supported barcode labels and the scan-history policy: newest-first ordering, duplicate-value replacement, and the 100-item limit.

Camera focus, lighting, permission recovery, gallery decoding, and device-specific CameraX behavior still require physical-device testing.

## Build

The project uses Android Gradle Plugin 8.7.3, Kotlin 2.0.21 and Gradle 8.9.

Run:

```bash
gradle :app:assembleDebug
```

## GitHub Actions signing

The workflow reads the shared `MOBIN_APPS_SIGNING_BUNDLE` repository secret and restores the permanent release keystore in the runner. Because the minimum supported Android version is Android 10 (API 29), the published APK is signed and verified with APK Signature Scheme V3. The certificate is checked against the permanent Mobin Apps signing key.

The signed APK is published under a versioned release tag (`vX.Y.Z`). The newest stable release is marked as the GitHub latest release. Download the versioned APK listed above; `app-release.apk` remains as a compatibility asset for older in-app updater clients.


## Release 1.0.1

- The published APK is now built from the optimized release variant, with R8 code shrinking and Android resource shrinking enabled.
- The release workflow verifies package identity, Android 10 minimum support, and the stable signing certificate before publishing.
- ML Kit's bundled on-device barcode model is retained so scanning does not depend on Google Play Services; APK size may therefore remain materially larger than a basic utility app.
