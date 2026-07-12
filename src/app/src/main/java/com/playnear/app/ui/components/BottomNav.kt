package com.playnear.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.outlined.Forum
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.playnear.app.Screen
import com.playnear.app.ui.theme.Blue50
import com.playnear.app.ui.theme.Blue500
import com.playnear.app.ui.theme.Gray400
import com.playnear.app.ui.theme.White

private data class BottomTab(val screen: Screen, val label: String)

private val tabs = listOf(
    BottomTab(Screen.Home, "Home"),
    BottomTab(Screen.Map, "Map"),
    BottomTab(Screen.Feed, "Community"),
    BottomTab(Screen.Profile, "Profile"),
)

@Composable
fun BottomNav(active: Screen, navigate: (Screen) -> Unit, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(White.copy(alpha = 0.97f))
            .padding(horizontal = 16.dp)
            .padding(top = 10.dp, bottom = 24.dp),
        horizontalArrangement = Arrangement.SpaceAround
    ) {
        tabs.forEach { tab ->
            val isActive = tab.screen == active
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(4.dp),
                modifier = Modifier.clickable { navigate(tab.screen) }
            ) {
                Box(
                    modifier = Modifier
                        .size(width = 40.dp, height = 32.dp)
                        .background(if (isActive) Blue50 else Color.Transparent, shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    val icon = when (tab.screen) {
                        Screen.Home -> Icons.Filled.Home
                        Screen.Map -> Icons.Filled.Place
                        Screen.Feed -> Icons.Outlined.Forum
                        else -> Icons.Filled.Person
                    }
                    Icon(icon, contentDescription = tab.label, tint = if (isActive) Blue500 else Gray400)
                }
                Text(
                    tab.label,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (isActive) Blue500 else Gray400
                )
            }
        }
    }
}
