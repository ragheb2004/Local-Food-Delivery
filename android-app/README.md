# طلبيتي (Talabaty) — Arabic Food Delivery App

A simple, fully Arabic (RTL), gen-z styled food delivery Android app written in **Java + XML** for **Android Studio**.

## Features

- 🎨 Vibrant gen-z aesthetic — bold purple/pink gradients, lime accents, big rounded shapes, playful emoji food art
- 🌙 Dark mode support
- 🇱🇧 Fully localized in Arabic with native RTL layout
- 🍔 Browse 6 restaurants across categories (برجر، بيتزا، شاورما، سوشي، حلويات، قهوة)
- 🛒 Working cart with quantity controls, subtotal/total
- 🛵 Order confirmation flow
- 📱 Splash → Onboarding (3 steps) → Home → Restaurant → Cart → Order Confirmed

## Tech

- Java 17
- Android SDK 34 (min SDK 24)
- Material 3 components
- ConstraintLayout, RecyclerView, CardView
- Gradle 8.2

## How to run

1. Open the `android-app/` folder in **Android Studio** (Hedgehog or newer).
2. Let Gradle sync (it will download the wrapper, AGP 8.2, and dependencies).
3. Plug in an Android device or start an emulator (API 24+).
4. Click ▶️ Run.

The app forces Arabic locale and RTL layout regardless of device language so the experience is consistent.

## Project structure

```
android-app/
├── build.gradle, settings.gradle, gradle.properties
└── app/
    ├── build.gradle
    └── src/main/
        ├── AndroidManifest.xml
        ├── java/com/talabaty/app/
        │   ├── TalabatyApp.java          # forces Arabic locale
        │   ├── SplashActivity.java
        │   ├── OnboardingActivity.java
        │   ├── HomeActivity.java
        │   ├── RestaurantActivity.java
        │   ├── CartActivity.java
        │   ├── OrderConfirmedActivity.java
        │   ├── adapters/                 # RecyclerView adapters
        │   ├── models/                   # data classes
        │   └── data/                     # CartManager, SampleData
        └── res/
            ├── layout/                   # all XML layouts
            ├── drawable/                 # gradients, shapes, icons
            ├── values/                   # colors, strings, themes
            ├── values-ar/                # Arabic strings
            └── values-night/             # dark mode theme
```

## Notes

- All food imagery uses emoji on colored gradient cards — no image assets needed, ships tiny.
- Sample data lives in `data/SampleData.java`. Swap in a real API later.
- Cart state is in-memory (`CartManager` singleton). Add Room/DataStore for persistence.
