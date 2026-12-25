# Build Variant App

[![CI](https://github.com/halilozel1903/BuildVariantApp/actions/workflows/ci.yml/badge.svg)](https://github.com/halilozel1903/BuildVariantApp/actions/workflows/ci.yml)

One Android project that builds two apps: one with Google Maps and Firebase Cloud Messaging, and one with Huawei Map Kit and Push Kit for phones without Google services. An example of [build variants](https://developer.android.com/build/build-variants) in Kotlin.

## Screenshots

| | Map | Message |
| --- | :---: | :---: |
| Google | <img src="screenshots/google_map.png" width="220" alt="Google Maps"> | <img src="screenshots/google_message.png" width="220" alt="A message from Firebase"> |
| Huawei | <img src="screenshots/huawei_map_1.png" width="220" alt="Huawei Map Kit"> | <img src="screenshots/huawei_message.png" width="220" alt="A message from Push Kit"> |

These were taken with an earlier version of the app.

## How it works

The file [`app/build.gradle.kts`](app/build.gradle.kts) has two product flavors, `google` and `huawei`. Gradle joins the shared code with the folder of the flavor:

| Folder | What is in it |
| --- | --- |
| `src/main` | The screen, the notifications, and the interface [`MobileServices`](app/src/main/java/com/veripark/buildvariantapp/MobileServices.kt) |
| `src/google` | `Services` and a messaging service with the libraries of Google |
| `src/huawei` | `Services` and a messaging service with the libraries of Huawei |

The shared code only knows the interface. Each flavor has an object with the same name, `Services`, that implements it. The libraries are split too: `googleImplementation` and `huaweiImplementation` add them to one flavor, so neither app carries the code of the other.

Pick the variant in Android Studio under **Build > Select Build Variant**, or by its task: `installGoogleDebug` or `installHuaweiDebug`.

## Set up the keys

The app starts without keys and says which one is missing. Add your own to `local.properties`, which git ignores:

```properties
GOOGLE_MAPS_KEY=...
HUAWEI_API_KEY=...
HUAWEI_APP_ID=...
```

- **Google Maps:** create a key in the [Google Cloud console](https://console.cloud.google.com/google/maps-apis) and limit it to your app.
- **Firebase:** add an Android app in the [Firebase console](https://console.firebase.google.com) and put its `google-services.json` in the `app` folder.
- **Huawei:** create an app in [AppGallery Connect](https://developer.huawei.com/consumer/en/service/josp/agc/index.html), turn on Map Kit and Push Kit, and add the SHA-256 fingerprint of your signing key.

## Related

- [HuaweiMapKitApp](https://github.com/halilozel1903/HuaweiMapKitApp)
- [HuaweiPushKitApp](https://github.com/halilozel1903/HuaweiPushKitApp)
- [Mobile services from different providers in a single codebase](https://medium.com/huawei-developers/guide-to-implement-mobile-services-from-different-providers-in-single-codebase-build-variants-b3610fb77fec)

## Run it

Open the project in a current Android Studio and run the `app` configuration, or build it from the command line with JDK 21:

```bash
git clone https://github.com/halilozel1903/BuildVariantApp.git
cd BuildVariantApp
./gradlew installGoogleDebug
```

## License

MIT, see [LICENSE](LICENSE).
