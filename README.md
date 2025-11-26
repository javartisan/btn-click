# Auto Clicker (Android)

This project provides a simple AccessibilityService-based auto clicker. After enabling the accessibility service, the app repeatedly taps a specified screen coordinate at a chosen interval.

## Build requirements
- Android Studio Giraffe/Koala with Android Gradle Plugin 8.2+
- Android SDK Platform 34 (compileSdk 34) and minSdk 24+
- Kotlin 1.9+

## How to build the APK
1. Open the project folder in Android Studio.
2. Let Android Studio download the Gradle wrapper and required SDK components if prompted.
3. Use **Build > Make Project** to ensure the code compiles.
4. Select **Build > Build Bundle(s) / APK(s) > Build APK(s)**. The signed/unsigned APK will be generated under `app/build/outputs/apk/`.
5. For release signing, create or import a keystore and configure signing configs before building a release variant.

## Usage
1. Install the generated APK on your device.
2. Enable the app's accessibility service in **Settings > Accessibility**.
3. Open the app, enter X/Y coordinates and interval (ms), then tap **Start** to begin auto-clicking. Use **Stop** to end.

Use responsibly and only in lawful scenarios.

## Download via GitHub Actions
If you want an automatically generated APK download link:
1. Push this repository to GitHub.
2. Run the **Build APK** workflow (manually via **Actions > Build APK > Run workflow** or by pushing to the `work` branch).
3. After the workflow completes, open the run page and download the **auto-clicker-apk** artifact; it contains the built debug APK.
