package com.playnear.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.playnear.app.Screen
import com.playnear.app.ui.components.BottomNav
import com.playnear.app.ui.theme.*

private enum class ProfileTab { BADGES, PLACES, POSTS }

private data class Badge(val icon: String, val label: String, val bg: Color, val border: Color)
private val badges = listOf(
    Badge("🏅", "First Check-in", Amber100, Color(0xFFFDE68A)),
    Badge("🌟", "Super Parent", Blue50, Blue200),
    Badge("🤝", "Connector", Green50, Green200),
    Badge("📍", "50 Visits", Orange100, Orange200),
    Badge("🛡️", "Verified", Blue50, Blue200),
    Badge("💬", "Community Star", Purple50, Purple100),
)

private data class Favorite(val name: String, val image: String, val visits: Int)
private val favorites = listOf(
    Favorite("Riverside Park", "https://images.unsplash.com/photo-1527525443983-6e60c75fff46?w=120&h=80&fit=crop&auto=format", 14),
    Favorite("Oak Meadow", "https://images.unsplash.com/photo-1555041469-a586c61ea9bc?w=120&h=80&fit=crop&auto=format", 8),
    Favorite("Harbour Beach", "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?w=120&h=80&fit=crop&auto=format", 5),
)

private val interests = listOf("Outdoor play", "Art & Craft", "Nature walks", "Playdates", "Music", "Swimming")

private val postPhotos = listOf(
    "https://images.unsplash.com/photo-1527525443983-6e60c75fff46?w=200&h=200&fit=crop&auto=format",
    "https://images.unsplash.com/photo-1596462502278-27bfdc403348?w=200&h=200&fit=crop&auto=format",
    "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?w=200&h=200&fit=crop&auto=format",
    "https://images.unsplash.com/photo-1567965371427-6d12955e4856?w=200&h=200&fit=crop&auto=format",
)

@OptIn(androidx.compose.foundation.layout.ExperimentalLayoutApi::class)
@Composable
fun ProfileScreen(navigate: (Screen) -> Unit) {
    var activeTab by remember { mutableStateOf(ProfileTab.BADGES) }

    Box(Modifier.fillMaxSize().background(Gray50)) {
        Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(bottom = 100.dp)) {
            // Header
            Column(
                Modifier.fillMaxWidth().background(Brush.linearGradient(listOf(Blue900, Blue500))).padding(top = 56.dp, bottom = 80.dp)
            ) {
                Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp).padding(bottom = 16.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.ArrowBack, contentDescription = "Back", tint = Color.White, modifier = Modifier.clickable { navigate(Screen.Home) })
                    Text("My Profile", fontSize = 15.sp, fontWeight = FontWeight.ExtraBold, color = Color.White)
                    Icon(Icons.Filled.Settings, contentDescription = "Settings", tint = Color.White, modifier = Modifier.clickable { navigate(Screen.Settings) })
                }
                Row(Modifier.fillMaxWidth().padding(horizontal = 32.dp), horizontalArrangement = Arrangement.SpaceAround) {
                    listOf("27" to "Check-ins", "156" to "Friends", "14" to "Events").forEach { (value, label) ->
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(value, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = Color.White)
                            Text(label, fontSize = 12.sp, color = Blue200)
                        }
                    }
                }
            }

            // Avatar card
            Row(
                Modifier
                    .padding(horizontal = 20.dp)
                    .offset(y = (-64).dp)
                    .background(Color.White, RoundedCornerShape(24.dp))
                    .padding(16.dp),
                verticalAlignment = Alignment.Bottom,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Box {
                    AsyncImage(
                        model = "https://images.unsplash.com/photo-1508214751196-bcfd4ca60f91?w=160&h=160&fit=crop&auto=format",
                        contentDescription = "Sarah", contentScale = ContentScale.Crop,
                        modifier = Modifier.size(80.dp).clip(RoundedCornerShape(16.dp)).border(3.dp, Color.White, RoundedCornerShape(16.dp))
                    )
                    Box(Modifier.align(Alignment.BottomEnd).size(24.dp).clip(CircleShape).background(Blue500).border(2.dp, Color.White, CircleShape), contentAlignment = Alignment.Center) {
                        Text("✓", fontSize = 10.sp, color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
                Column(Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("Sarah Johnson", fontSize = 15.sp, fontWeight = FontWeight.ExtraBold, color = Gray800)
                        Box(Modifier.background(Blue500, RoundedCornerShape(50)).padding(horizontal = 6.dp, vertical = 1.dp)) {
                            Text("VERIFIED", fontSize = 9.sp, fontWeight = FontWeight.Bold, color = Color.White)
                        }
                    }
                    Text("Copenhagen, Denmark 🇩🇰", fontSize = 13.sp, color = Gray500, fontWeight = FontWeight.Medium)
                    Text("Member since Jan 2024", fontSize = 11.sp, color = Gray400)
                }
                Text(
                    "Edit", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Blue500,
                    modifier = Modifier.background(Blue50, RoundedCornerShape(12.dp)).padding(horizontal = 12.dp, vertical = 8.dp)
                )
            }

            Column(Modifier.padding(horizontal = 20.dp).offset(y = (-48).dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                // Children
                Column(Modifier.background(Color.White, RoundedCornerShape(16.dp)).border(1.dp, Gray100, RoundedCornerShape(16.dp)).padding(16.dp)) {
                    Text("CHILDREN 👶", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Gray500)
                    Spacer(Modifier.height(10.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        listOf(Triple("E", "4 yrs", Blue100 to Blue700), Triple("L", "7 yrs", Green100 to Green700)).forEach { (initial, age, colors) ->
                            Row(
                                verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier.background(colors.first, RoundedCornerShape(12.dp)).padding(horizontal = 10.dp, vertical = 8.dp)
                            ) {
                                Box(Modifier.size(32.dp).clip(RoundedCornerShape(10.dp)).background(Color.White), contentAlignment = Alignment.Center) {
                                    Text(initial, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = colors.second)
                                }
                                Text(age, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = colors.second)
                            }
                        }
                        Text(
                            "+ Add", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Gray500,
                            modifier = Modifier.background(Gray100, RoundedCornerShape(12.dp)).border(2.dp, Gray300, RoundedCornerShape(12.dp)).padding(horizontal = 12.dp, vertical = 8.dp)
                        )
                    }
                }

                // Interests
                Column(Modifier.background(Color.White, RoundedCornerShape(16.dp)).border(1.dp, Gray100, RoundedCornerShape(16.dp)).padding(16.dp)) {
                    Text("INTERESTS", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Gray500)
                    Spacer(Modifier.height(10.dp))
                    androidx.compose.foundation.layout.FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        interests.forEach { i ->
                            Text(i, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Blue700,
                                modifier = Modifier.background(Blue50, RoundedCornerShape(12.dp)).padding(horizontal = 12.dp, vertical = 6.dp).padding(bottom = 0.dp))
                        }
                    }
                }

                // Tab bar
                Row(Modifier.fillMaxWidth().background(Gray100, RoundedCornerShape(16.dp)).padding(4.dp)) {
                    listOf(ProfileTab.BADGES to "🏅 Badges", ProfileTab.PLACES to "📍 Places", ProfileTab.POSTS to "📸 Posts").forEach { (tab, label) ->
                        val active = activeTab == tab
                        Text(
                            label, fontSize = 12.sp, fontWeight = FontWeight.Bold,
                            color = if (active) Blue900 else Gray400,
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                            modifier = Modifier
                                .weight(1f)
                                .background(if (active) Color.White else Color.Transparent, RoundedCornerShape(12.dp))
                                .clickable { activeTab = tab }
                                .padding(vertical = 8.dp)
                        )
                    }
                }

                when (activeTab) {
                    ProfileTab.BADGES -> {
                        androidx.compose.foundation.layout.FlowRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            badges.forEach { b ->
                                Column(
                                    modifier = Modifier
                                        .width(100.dp)
                                        .background(b.bg, RoundedCornerShape(16.dp))
                                        .border(1.5.dp, b.border, RoundedCornerShape(16.dp))
                                        .padding(vertical = 12.dp, horizontal = 6.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Text(b.icon, fontSize = 22.sp)
                                    Text(b.label, fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Gray700, textAlign = androidx.compose.ui.text.style.TextAlign.Center)
                                }
                            }
                        }
                    }
                    ProfileTab.PLACES -> {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            favorites.forEach { f ->
                                Row(
                                    Modifier.fillMaxWidth().background(Color.White, RoundedCornerShape(16.dp)).border(1.dp, Gray100, RoundedCornerShape(16.dp)).padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    AsyncImage(model = f.image, contentDescription = f.name, contentScale = ContentScale.Crop, modifier = Modifier.size(56.dp).clip(RoundedCornerShape(12.dp)))
                                    Column {
                                        Text(f.name, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Gray800)
                                        Text("❤️ Favorite · ${f.visits} visits", fontSize = 11.sp, color = Gray400)
                                    }
                                    Spacer(Modifier.weight(1f))
                                    Text("›", color = Blue500, fontSize = 18.sp)
                                }
                            }
                        }
                    }
                    ProfileTab.POSTS -> {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            postPhotos.take(2).forEach { src ->
                                AsyncImage(model = src, contentDescription = "Post", contentScale = ContentScale.Crop, modifier = Modifier.weight(1f).aspectRatio(1f).clip(RoundedCornerShape(16.dp)))
                            }
                        }
                        Spacer(Modifier.height(8.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            postPhotos.drop(2).forEach { src ->
                                AsyncImage(model = src, contentDescription = "Post", contentScale = ContentScale.Crop, modifier = Modifier.weight(1f).aspectRatio(1f).clip(RoundedCornerShape(16.dp)))
                            }
                        }
                    }
                }

                // Privacy note
                Row(
                    Modifier.fillMaxWidth().background(Green50, RoundedCornerShape(12.dp)).padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text("🔒", fontSize = 13.sp)
                    Text("Children's identities are always private and protected", fontSize = 11.sp, color = Green700, fontWeight = FontWeight.Medium)
                }
            }
        }

        BottomNav(active = Screen.Profile, navigate = navigate, modifier = Modifier.align(Alignment.BottomCenter))
    }
}
