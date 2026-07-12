package com.playnear.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.playnear.app.Screen
import com.playnear.app.ui.theme.*

private data class HourBar(val time: String, val h: Int)
private val hours = listOf(
    HourBar("6am", 15), HourBar("8am", 35), HourBar("10am", 65), HourBar("12pm", 85),
    HourBar("2pm", 90), HourBar("4pm", 100), HourBar("6pm", 70), HourBar("8pm", 30), HourBar("10pm", 5)
)

private data class Review(val name: String, val avatar: String, val text: String, val stars: Int, val ago: String, val badge: Boolean)
private val reviews = listOf(
    Review("Emma W.", "https://images.unsplash.com/photo-1508214751196-bcfd4ca60f91?w=60&h=60&fit=crop&auto=format",
        "Best playground in the city! My 4-year-old loves the sandpit.", 5, "2h ago", true),
    Review("Mark A.", "https://images.unsplash.com/photo-1531427186611-ecfd6d936c79?w=60&h=60&fit=crop&auto=format",
        "Great shaded area, clean bathrooms. Met 3 new families here!", 5, "1d ago", true),
    Review("Lisa T.", "https://images.unsplash.com/photo-1544005313-94ddf0286df2?w=60&h=60&fit=crop&auto=format",
        "Perfect for toddlers. Always busy on weekends but worth it.", 4, "3d ago", false),
)

private val photos = listOf(
    "https://images.unsplash.com/photo-1527525443983-6e60c75fff46?w=120&h=120&fit=crop&auto=format",
    "https://images.unsplash.com/photo-1596462502278-27bfdc403348?w=120&h=120&fit=crop&auto=format",
    "https://images.unsplash.com/photo-1567965371427-6d12955e4856?w=120&h=120&fit=crop&auto=format",
    "https://images.unsplash.com/photo-1555041469-a586c61ea9bc?w=120&h=120&fit=crop&auto=format",
)

private val facilities = listOf(
    "🚻" to "Restrooms", "🅿️" to "Parking", "🌡️" to "Water", "♿" to "Accessible",
    "🍦" to "Food", "🌳" to "Shade", "🔐" to "Fenced", "🐕" to "Dog-free",
)

@Composable
fun PlaceDetailsScreen(navigate: (Screen) -> Unit) {
    var checkedIn by remember { mutableStateOf(false) }
    var going by remember { mutableStateOf(false) }

    Box(Modifier.fillMaxSize().background(Gray50)) {
        Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(bottom = 110.dp)) {
            // Hero image
            Box(Modifier.fillMaxWidth().height(240.dp)) {
                AsyncImage(
                    model = "https://images.unsplash.com/photo-1527525443983-6e60c75fff46?w=780&h=480&fit=crop&auto=format",
                    contentDescription = "Riverside Park",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    Modifier.align(Alignment.TopStart).padding(top = 56.dp, start = 16.dp).size(40.dp)
                        .clip(RoundedCornerShape(12.dp)).background(Color.White.copy(alpha = 0.9f)).clickable { navigate(Screen.Home) },
                    contentAlignment = Alignment.Center
                ) { Icon(Icons.Filled.ArrowBack, contentDescription = "Back", tint = Ink900) }
                Box(
                    Modifier.align(Alignment.TopEnd).padding(top = 56.dp, end = 16.dp).size(40.dp)
                        .clip(RoundedCornerShape(12.dp)).background(Color.White.copy(alpha = 0.9f)),
                    contentAlignment = Alignment.Center
                ) { Text("🤍", fontSize = 16.sp) }
                Row(
                    Modifier.align(Alignment.BottomStart).padding(16.dp).background(Color.White.copy(alpha = 0.95f), RoundedCornerShape(12.dp)).padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text("🟢", fontSize = 8.sp)
                    Text("12 families here now", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Gray800)
                }
                Row(
                    Modifier.align(Alignment.BottomEnd).padding(16.dp).background(Color.White.copy(alpha = 0.95f), RoundedCornerShape(12.dp)).padding(horizontal = 12.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text("☀️", fontSize = 13.sp)
                    Text("22°C", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Gray800)
                }
            }

            Column(Modifier.padding(horizontal = 20.dp).padding(top = 16.dp)) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Column {
                        Text("Riverside Park", fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = Gray800)
                        Text("📍 Parkway Rd, Copenhagen · 0.4 km away", fontSize = 13.sp, color = Gray500, fontWeight = FontWeight.Medium)
                    }
                    Row(
                        Modifier.background(Amber100, RoundedCornerShape(12.dp)).padding(horizontal = 10.dp, vertical = 6.dp),
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text("⭐", fontSize = 13.sp)
                        Text("4.8", fontSize = 13.sp, fontWeight = FontWeight.ExtraBold, color = Color(0xFFA16207))
                    }
                }

                Spacer(Modifier.height(16.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("👨‍👩‍👧" to "12" to "Families", "👶" to "18" to "Kids", "🎂" to "3–8" to "Avg Age", "🛡️" to "98%" to "Safety").forEach { (pair, label) ->
                        val (icon, value) = pair
                        Column(
                            modifier = Modifier.weight(1f).background(Color.White, RoundedCornerShape(16.dp)).border(1.dp, Gray100, RoundedCornerShape(16.dp)).padding(vertical = 12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(icon, fontSize = 16.sp)
                            Text(value, fontSize = 13.sp, fontWeight = FontWeight.ExtraBold, color = Gray800)
                            Text(label, fontSize = 10.sp, color = Gray400)
                        }
                    }
                }

                Spacer(Modifier.height(16.dp))
                Column(Modifier.background(Color.White, RoundedCornerShape(16.dp)).border(1.dp, Gray100, RoundedCornerShape(16.dp)).padding(16.dp)) {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Peak Hours Today", fontSize = 13.sp, fontWeight = FontWeight.ExtraBold, color = Gray800)
                        Box(Modifier.background(Orange100, RoundedCornerShape(50)).padding(horizontal = 8.dp, vertical = 2.dp)) {
                            Text("Busiest: 4pm", fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = Orange600)
                        }
                    }
                    Spacer(Modifier.height(12.dp))
                    Row(Modifier.fillMaxWidth().height(64.dp), horizontalArrangement = Arrangement.spacedBy(4.dp), verticalAlignment = Alignment.Bottom) {
                        hours.forEachIndexed { i, hb ->
                            Box(
                                Modifier
                                    .weight(1f)
                                    .fillMaxHeight(hb.h / 100f)
                                    .background(
                                        if (i == 6) Blue700 else if (i in 4..6) Blue300 else Gray200,
                                        RoundedCornerShape(topStart = 4.dp, topEnd = 4.dp)
                                    )
                            )
                        }
                    }
                    Row(Modifier.fillMaxWidth().padding(top = 4.dp)) {
                        hours.forEach { hb ->
                            Text(hb.time, fontSize = 8.sp, color = Gray400, modifier = Modifier.weight(1f), textAlign = androidx.compose.ui.text.style.TextAlign.Center)
                        }
                    }
                }

                Spacer(Modifier.height(16.dp))
                Text("Facilities", fontSize = 13.sp, fontWeight = FontWeight.ExtraBold, color = Gray800)
                Spacer(Modifier.height(10.dp))
                FacilitiesGrid()

                Spacer(Modifier.height(16.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Community Photos", fontSize = 13.sp, fontWeight = FontWeight.ExtraBold, color = Gray800)
                    Text("See all 48", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Blue500)
                }
                Spacer(Modifier.height(10.dp))
                Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    photos.forEachIndexed { i, src ->
                        Box(Modifier.size(76.dp).clip(RoundedCornerShape(16.dp))) {
                            AsyncImage(model = src, contentDescription = "Community photo", contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize())
                            if (i == 3) {
                                Box(Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.5f)), contentAlignment = Alignment.Center) {
                                    Text("+44", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                }
                            }
                        }
                    }
                }

                Spacer(Modifier.height(16.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Parent Reviews", fontSize = 13.sp, fontWeight = FontWeight.ExtraBold, color = Gray800)
                    Text("Write review", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Blue500)
                }
                Spacer(Modifier.height(10.dp))
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    reviews.forEach { r ->
                        Column(Modifier.fillMaxWidth().background(Color.White, RoundedCornerShape(16.dp)).border(1.dp, Gray100, RoundedCornerShape(16.dp)).padding(14.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                AsyncImage(model = r.avatar, contentDescription = r.name, contentScale = ContentScale.Crop, modifier = Modifier.size(36.dp).clip(RoundedCornerShape(12.dp)))
                                Column {
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        Text(r.name, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Gray800)
                                        if (r.badge) {
                                            Box(Modifier.background(Blue500, RoundedCornerShape(50)).padding(horizontal = 6.dp, vertical = 1.dp)) {
                                                Text("✓ Verified", fontSize = 9.sp, fontWeight = FontWeight.Bold, color = Color.White)
                                            }
                                        }
                                    }
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        Text("⭐".repeat(r.stars), fontSize = 9.sp)
                                        Text(r.ago, fontSize = 10.sp, color = Gray400)
                                    }
                                }
                            }
                            Spacer(Modifier.height(6.dp))
                            Text(r.text, fontSize = 13.sp, color = Gray600, fontWeight = FontWeight.Medium, lineHeight = 18.sp)
                        }
                    }
                }
            }
        }

        // Action bar
        Row(
            Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .background(Color.White.copy(alpha = 0.97f))
                .padding(horizontal = 20.dp)
                .padding(top = 16.dp, bottom = 40.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                if (going) "✓ I'm Going!" else "🚗 I'm Going",
                fontSize = 13.sp, fontWeight = FontWeight.Bold,
                color = if (going) Green600 else Color.White,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                modifier = Modifier
                    .weight(1f)
                    .background(if (going) Green100 else Blue700, RoundedCornerShape(16.dp))
                    .clickable { going = !going }
                    .padding(vertical = 14.dp)
            )
            Text(
                if (checkedIn) "✓ Checked In" else "📍 Check In",
                fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Green600,
                modifier = Modifier
                    .background(if (checkedIn) Green100 else Green50, RoundedCornerShape(16.dp))
                    .border(2.dp, Green200, RoundedCornerShape(16.dp))
                    .clickable { checkedIn = !checkedIn }
                    .padding(horizontal = 16.dp, vertical = 14.dp)
            )
            Text(
                "🤝 Invite", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Orange600,
                modifier = Modifier
                    .background(Orange100, RoundedCornerShape(16.dp))
                    .border(2.dp, Orange200, RoundedCornerShape(16.dp))
                    .clickable { navigate(Screen.Playdate) }
                    .padding(horizontal = 16.dp, vertical = 14.dp)
            )
        }
    }
}

@Composable
private fun FacilitiesGrid() {
    val rows = facilities.chunked(4)
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        rows.forEach { row ->
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                row.forEach { (icon, label) ->
                    Column(
                        modifier = Modifier.weight(1f).background(Color.White, RoundedCornerShape(12.dp)).border(1.dp, Gray100, RoundedCornerShape(12.dp)).padding(vertical = 10.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(icon, fontSize = 20.sp)
                        Text(label, fontSize = 10.sp, fontWeight = FontWeight.SemiBold, color = Gray500)
                    }
                }
            }
        }
    }
}
