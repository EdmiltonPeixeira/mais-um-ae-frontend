package com.playnear.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.playnear.app.ui.screens.*
import com.playnear.app.ui.theme.PlayNearTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PlayNearTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    PlayNearApp()
                }
            }
        }
    }
}

@Composable
fun PlayNearApp() {
    val navController = rememberNavController()
    // Single navigate(Screen) callback, matching the `navigate` prop threaded
    // through every screen in the original React prototype.
    val navigate: (Screen) -> Unit = { screen ->
        navController.navigate(screen.route) {
            launchSingleTop = true
        }
    }

    NavHost(navController = navController, startDestination = Screen.Splash.route) {
        composable(Screen.Splash.route) { SplashScreen(navigate) }
        composable(Screen.Onboarding.route) { OnboardingScreen(navigate) }
        composable(Screen.Login.route) { LoginScreen(navigate) }
        composable(Screen.Home.route) { HomeScreen(navigate) }
        composable(Screen.Map.route) { MapScreen(navigate) }
        composable(Screen.Place.route) { PlaceDetailsScreen(navigate) }
        composable(Screen.Feed.route) { FeedScreen(navigate) }
        composable(Screen.Profile.route) { ProfileScreen(navigate) }
        composable(Screen.Notifications.route) { NotificationsScreen(navigate) }
        composable(Screen.Settings.route) { SettingsScreen(navigate) }
        composable(Screen.Event.route) { EventCreationScreen(navigate) }
        composable(Screen.Playdate.route) { PlaydateScreen(navigate) }
    }
}
