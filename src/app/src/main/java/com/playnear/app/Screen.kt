package com.playnear.app

/**
 * Mirrors the `Screen` union type from the original React/TypeScript prototype
 * (src/App.tsx). Each value is a navigation route in the Compose NavHost.
 */
enum class Screen(val route: String) {
    Splash("splash"),
    Onboarding("onboarding"),
    Login("login"),
    Home("home"),
    Map("map"),
    Place("place"),
    Feed("feed"),
    Profile("profile"),
    Notifications("notifications"),
    Settings("settings"),
    Event("event"),
    Playdate("playdate");

    companion object {
        fun fromRoute(route: String?): Screen = entries.firstOrNull { it.route == route } ?: Home
    }
}
