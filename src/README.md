# PlayNear — Kotlin / Jetpack Compose port

This is a Kotlin conversion of the original React + TypeScript UI prototype
(`Premium_Social_Network_App.zip`, a Vite app named "PlayNear"). It's rebuilt
as a native Android app using **Kotlin** and **Jetpack Compose**, which is the
idiomatic Kotlin equivalent of a React mobile-UI prototype.

## What changed vs. the original

- **Language/framework**: TypeScript + React + Tailwind → Kotlin + Jetpack Compose + Material 3.
- **Navigation**: The React app's `useState<Screen>` + manual `switch` is now
  `androidx.navigation.compose.NavHost`, with the same 12 routes
  (`splash, onboarding, login, home, map, place, feed, profile, notifications,
  settings, event, playdate`) defined in `Screen.kt`.
- **The on-screen "phone frame" and top screen-picker menu** from `App.tsx` /
  `PhoneShell.tsx` were dropped — those existed only to preview a mobile layout
  inside a desktop browser. A real Android app already runs full-screen on a
  device, so `MainActivity` launches straight into the Splash screen and lets
  users navigate normally.
- **Images**: the same Unsplash photo URLs are kept, loaded with Coil
  (`io.coil-kt:coil-compose`) instead of `<img>` tags.
- **Styling**: gradients, colors, spacing, and copy are carried over 1:1 from
  the original CSS/Tailwind values (see `ui/theme/Color.kt`).
- **State**: local component state (`useState`) maps directly to Compose
  `remember { mutableStateOf(...) }`.

## Project structure

```
app/src/main/java/com/playnear/app/
├── MainActivity.kt          # NavHost wiring all 12 screens
├── Screen.kt                 # Route enum (mirrors App.tsx's `Screen` type)
├── ui/theme/                 # Color.kt, Theme.kt (Material3 theme + palette)
├── ui/components/
│   └── BottomNav.kt           # Shared bottom tab bar (mirrors BottomNav.tsx)
└── ui/screens/
    ├── SplashScreen.kt
    ├── OnboardingScreen.kt
    ├── LoginScreen.kt
    ├── HomeScreen.kt
    ├── MapScreen.kt
    ├── PlaceDetailsScreen.kt
    ├── FeedScreen.kt
    ├── ProfileScreen.kt
    ├── NotificationsScreen.kt
    ├── SettingsScreen.kt
    ├── EventCreationScreen.kt
    └── PlaydateScreen.kt
```

## Building it

This is a standard Gradle Android project:

1. Open the `PlayNear/` folder in Android Studio (Koala or newer recommended).
2. Let Gradle sync — it will pull Kotlin 1.9.24, AGP 8.5.2, Compose BOM
   2024.06.00, Navigation-Compose, and Coil.
3. Run on an emulator or device (`minSdk 26`, `targetSdk 34`).

There was no Android SDK/Gradle available in the sandbox this was built in,
so the code was checked by hand (imports, brace/paren balance, color
references) rather than compiled — do a Gradle sync in Android Studio first
to catch anything that needs a small tweak.
