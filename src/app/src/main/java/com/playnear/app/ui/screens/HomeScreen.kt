package com.playnear.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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

private data class Park(
    val name: String,
    val families: Int,
    val children: Int,
    val ageGroup: String,
    val distance: String,
    val level: String,
    val levelColor: Color,
    val levelBg: Color,
    val image: String,
    val tags: List<String>,
)

private val parks = listOf(
    Park("Riverside Park", 12, 18, "3–8 yrs", "0.4 km", "High", Green600, Green100,
        "https://images.unsplash.com/photo-1527525443983-6e60c75fff46?w=280&h=160&fit=crop&auto=format",
        listOf("Sandbox", "Swings", "Café nearby")),
    Park("Oak Meadow Playground", 7, 9, "0–5 yrs", "1.1 km", "Medium", Color(0xFFF59E0B), Amber100,
        "https://images.unsplash.com/photo-1555041469-a586c61ea9bc?w=280&h=160&fit=crop&auto=format",
        listOf("Toddler area", "Shaded", "Restrooms")),
    Park("Harbour Beach", 3, 5, "6–12 yrs", "2.3 km", "Low", Gray500, Gray100,
        "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?w=280&h=160&fit=crop&auto=format",
        listOf("Beach", "Parking", "Ice cream")),
)

private data class NearbyFamily(val name: String, val ages: String, val avatar: String, val badge: Boolean)

private val nearbyFamilies = listOf(
    NearbyFamily("Emma & Oliver", "2, 5", "https://images.unsplash.com/photo-1508214751196-bcfd4ca60f91?w=60&h=60&fit=crop&auto=format", true),
    NearbyFamily("The Andersons", "4, 7", "https://images.unsplash.com/photo-1544005313-94ddf0286df2?w=60&h=60&fit=crop&auto=format", true),
    NearbyFamily("Lisa & Tom", "3", "https://images.unsplash.com/photo-1531427186611-ecfd6d936c79?w=60&h=60&fit=crop&auto=format", false),
    NearbyFamily("Mia Chen", "6, 8", "https://images.unsplash.com/photo-1517841905240-472988babdf9?w=60&h=60&fit=crop&auto=format", true),
)

@Composable
fun HomeScreen(navigate: (Screen) -> Unit) {
    Box(Modifier.fillMaxSize().background(Gray50)) {
        Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(bottom = 90.dp)) {
            // Header
            Column(
                Modifier
                    .fillMaxWidth()
                    .background(Brush.linearGradient(listOf(Blue900, Blue500, Blue400)))
                    .padding(horizontal = 20.dp)
                    .padding(top = 56.dp, bottom = 16.dp)
            ) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Column {
                        Text("GOOD AFTERNOON 👋", fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = Blue200)
                        Text("Sarah Johnson", fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = Color.White)
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            Modifier
                                .size(40.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(Color.White.copy(alpha = 0.15f))
                                .clickable { navigate(Screen.Notifications) },
                            contentAlignment = Alignment.Center
                        ) { Text("🔔", fontSize = 18.sp) }
                        AsyncImage(
                            model = "https://images.unsplash.com/photo-1508214751196-bcfd4ca60f91?w=80&h=80&fit=crop&auto=format",
                            contentDescription = "Sarah",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(40.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .clickable { navigate(Screen.Profile) }
                        )
                    }
                }
                Spacer(Modifier.height(16.dp))
                Row(
                    Modifier
                        .fillMaxWidth()
                        .background(Color.White.copy(alpha = 0.12f), RoundedCornerShape(16.dp))
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("☀️", fontSize = 18.sp)
                        Column {
                            Text("22°C · Sunny", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.White)
                            Text("Perfect park weather", fontSize = 11.sp, color = Blue200)
                        }
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text("22 Families", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.White)
                        Text("nearby right now", fontSize = 11.sp, color = Blue200)
                    }
                }
            }

            // Quick actions
            Row(
                Modifier.fillMaxWidth().padding(horizontal = 20.dp).padding(top = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                QuickAction("📍", "Live Map", Blue50, Blue100, Modifier.weight(1f)) { navigate(Screen.Map) }
                QuickAction("🎉", "Events", Orange100, Orange200, Modifier.weight(1f)) { navigate(Screen.Event) }
                QuickAction("🤝", "Playdate", Green50, Green200, Modifier.weight(1f)) { navigate(Screen.Playdate) }
                QuickAction("⚙️", "Settings", Gray50, Gray200, Modifier.weight(1f)) { navigate(Screen.Settings) }
            }

            // Who's nearby
            Column(Modifier.padding(horizontal = 20.dp).padding(top = 20.dp)) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Who's Nearby? 👀", fontSize = 16.sp, fontWeight = FontWeight.ExtraBold, color = Gray800)
                    Text("See all", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Blue500)
                }
                Spacer(Modifier.height(12.dp))
                Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    nearbyFamilies.forEach { f ->
                        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Box {
                                AsyncImage(
                                    model = f.avatar,
                                    contentDescription = f.name,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.size(56.dp).clip(RoundedCornerShape(16.dp)).border(2.5.dp, Color.White, RoundedCornerShape(16.dp))
                                )
                                if (f.badge) {
                                    Box(
                                        Modifier.align(Alignment.BottomEnd).size(20.dp).clip(CircleShape).background(Blue500).border(2.dp, Color.White, CircleShape),
                                        contentAlignment = Alignment.Center
                                    ) { Text("✓", fontSize = 8.sp, color = Color.White) }
                                }
                            }
                            Text(f.name.split(" ")[0], fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Gray700)
                            Text("${f.ages} yrs", fontSize = 9.sp, color = Gray400)
                        }
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Box(
                            Modifier.size(56.dp).clip(RoundedCornerShape(16.dp)).background(Gray100).border(2.dp, Gray300, RoundedCornerShape(16.dp)),
                            contentAlignment = Alignment.Center
                        ) { Text("+", fontSize = 24.sp, color = Gray400) }
                        Text("Invite", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Gray400)
                    }
                }
            }

            // Active right now
            Column(Modifier.padding(horizontal = 20.dp).padding(top = 20.dp)) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("🔥 Active Right Now", fontSize = 16.sp, fontWeight = FontWeight.ExtraBold, color = Gray800)
                    Text("Map view", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Blue500, modifier = Modifier.clickable { navigate(Screen.Map) })
                }
                Spacer(Modifier.height(12.dp))
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    parks.forEachIndexed { idx, park ->
                        Box(
                            Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(16.dp))
                                .background(Color.White)
                                .border(1.dp, Gray100, RoundedCornerShape(16.dp))
                                .clickable { navigate(Screen.Place) }
                        ) {
                            if (idx == 0) FeaturedParkCard(park) else CompactParkCard(park)
                        }
                    }
                }
            }

            // AI Recommendation
            Row(
                Modifier
                    .padding(horizontal = 20.dp)
                    .padding(top = 16.dp, bottom = 8.dp)
                    .background(Brush.linearGradient(listOf(Color(0xFFF0F9FF), Color(0xFFE0F2FE))), RoundedCornerShape(16.dp))
                    .padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(Modifier.size(40.dp).clip(RoundedCornerShape(12.dp)).background(Color.White), contentAlignment = Alignment.Center) {
                    Text("🤖", fontSize = 20.sp)
                }
                Column {
                    Text("AI PICK FOR YOU", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Blue700)
                    Text("Riverside Park is perfect now", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Gray800)
                    Text("3 families with 3–5 year olds just arrived", fontSize = 11.sp, color = Gray500)
                }
            }
        }

        BottomNav(active = Screen.Home, navigate = navigate, modifier = Modifier.align(Alignment.BottomCenter))
    }
}

@Composable
private fun QuickAction(icon: String, label: String, bg: Color, iconBg: Color, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(bg)
            .clickable(onClick = onClick)
            .padding(vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Box(Modifier.size(40.dp).clip(RoundedCornerShape(12.dp)).background(iconBg), contentAlignment = Alignment.Center) {
            Text(icon, fontSize = 18.sp)
        }
        Text(label, fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Gray600)
    }
}

@Composable
private fun FeaturedParkCard(park: Park) {
    Column {
        Box {
            AsyncImage(
                model = park.image, contentDescription = park.name, contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxWidth().height(144.dp)
            )
            Box(
                Modifier.align(Alignment.TopEnd).padding(10.dp).background(park.levelBg, RoundedCornerShape(50)).padding(horizontal = 10.dp, vertical = 4.dp)
            ) {
                Text("● ${park.level}", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = park.levelColor)
            }
            Row(
                Modifier.align(Alignment.TopStart).padding(10.dp).background(Color.White.copy(alpha = 0.9f), RoundedCornerShape(12.dp)).padding(horizontal = 8.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text("🏆", fontSize = 11.sp)
                Text("Most Active", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color(0xFFEA580C))
            }
        }
        Column(Modifier.padding(14.dp)) {
            Text(park.name, fontSize = 14.sp, fontWeight = FontWeight.ExtraBold, color = Gray800)
            Spacer(Modifier.height(6.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("👨‍👩‍👧 ${park.families} families", fontSize = 11.sp, color = Gray500)
                Text("👶 ${park.children} kids", fontSize = 11.sp, color = Gray500)
                Text("📏 ${park.distance}", fontSize = 11.sp, color = Gray500)
            }
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                Tag("Ages ${park.ageGroup}", Blue50, Blue700)
                park.tags.forEach { Tag(it, Gray50, Gray500) }
            }
        }
    }
}

@Composable
private fun CompactParkCard(park: Park) {
    Row(Modifier.padding(12.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        AsyncImage(
            model = park.image, contentDescription = park.name, contentScale = ContentScale.Crop,
            modifier = Modifier.size(64.dp).clip(RoundedCornerShape(12.dp))
        )
        Column(Modifier.weight(1f)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(park.name, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Gray800, modifier = Modifier.weight(1f))
                Box(Modifier.background(park.levelBg, RoundedCornerShape(50)).padding(horizontal = 6.dp, vertical = 2.dp)) {
                    Text(park.level, fontSize = 10.sp, fontWeight = FontWeight.Bold, color = park.levelColor)
                }
            }
            Spacer(Modifier.height(4.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("👨‍👩‍👧 ${park.families}", fontSize = 11.sp, color = Gray500)
                Text("👶 ${park.children}", fontSize = 11.sp, color = Gray500)
                Text(park.distance, fontSize = 11.sp, color = Gray500)
            }
            Spacer(Modifier.height(6.dp))
            Tag("Ages ${park.ageGroup}", Blue50, Blue700)
        }
    }
}

@Composable
private fun Tag(text: String, bg: Color, fg: Color) {
    Box(Modifier.background(bg, RoundedCornerShape(8.dp)).padding(horizontal = 8.dp, vertical = 2.dp)) {
        Text(text, fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = fg)
    }
}
