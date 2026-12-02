# 2K20 Shoe Studio — Android project prototype

This is an Android Studio project scaffold for an Android-first NBA 2K20 Mobile shoe modding workspace.

## Current prototype features
- Android WebView app shell and local IFF file picker
- IFF file size/header inspection
- Save original backup / export unchanged IFF copy
- Shoe design preview with adjustable length, width, height and colors
- Export design settings as JSON preset

## Important limitation
The supplied sample IFF files have a binary header beginning `94 EF 3B FF F0`, but that header does not reveal the internal mesh/texture format. This prototype deliberately does **not** claim to edit the game's 3D mesh, replace textures inside IFF, or safely rewrite IFF files. Those functions require reverse-engineering/format documentation and round-trip validation against the exact NBA 2K20 Mobile build. Keep untouched backups.

## Build an APK
1. Open this folder in Android Studio (recent version).
2. Let Gradle sync and install Android SDK Platform 35 if prompted.
3. Select **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
4. Android Studio will show the generated APK location, normally `app/build/outputs/apk/debug/app-debug.apk`.

This environment did not have Android SDK/Gradle installed, so no compiled APK is included in this package.

## Build an APK from an Android phone using GitHub Actions

This project includes `.github/workflows/build-apk.yml` so GitHub can compile it in the cloud.

1. Create or sign in to a GitHub account and create a new **public or private repository**.
2. Upload the contents of this project folder to the repository (keep the `.github/workflows/build-apk.yml` file and its folders).
3. Open the repository on GitHub, tap **Actions**, and select **Build Android APK**.
4. Tap **Run workflow** (or wait for the automatic build after pushing to `main`).
5. When the run finishes successfully, open that run and download the artifact named **2K20-Shoe-Studio-debug-apk**.
6. Extract the downloaded ZIP on your Android phone and install `app-debug.apk`. If Android asks, allow installation from that source.

This produces a debug APK for testing. It is not a Play Store release. The app currently inspects IFF files and makes backups/unchanged copies; its design sliders and color controls are preview/preset features and do not yet rewrite the NBA 2K20 mesh or texture data.
