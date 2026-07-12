package com.playnear.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Tune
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
import com.playnear.app.Screen
import com.playnear.app.ui.components.BottomNav
import com.playnear.app.ui.theme.*

private data class Pin(val xPct: Float, val yPct: Float, val name: String, val families: Int, val level: String, val emoji: String)

private val pins = listOf(
    Pin(0.55f, 0.38f, "Riverside Park", 12, "high", "🌳"),
    Pin(0.30f, 0.55f, "Oak Meadow", 7, "medium", "⛺"),
    Pin(0.72f, 0.62f, "Harbour Beach", 3, "low", "🏖️"),
    Pin(0.45f, 0.72f, "City Square", 5, "medium", "🏛️"),
    Pin(0.18f, 0.30f, "Forest Trail", 2, "low", "🌲"),
    Pin(0.80f, 0.25f, "Sports Complex", 9, "high", "⚽"),
)

private data class LevelColors(val bg: Color, val border: Color, val dot: Color)

private val levelColors = mapOf(
    "high" to LevelColors(Green100, Green500, Green600),
    "medium" to LevelColors(Amber100, Color(0xFFF59E0B), Color(0xFFD97706)),
    "low" to LevelColors(Gray100, Gray400, Gray500),
)

private val ageFilters = listOf("All Ages", "0–2", "3–5", "6–8", "9–12")
private val typeFilters = listOf("All", "Parks", "Beaches", "Indoor", "Accessible")

@Composable
fun MapScreen(navigate: (Screen) -> Unit) {
    var selectedPinName by remember { mutableStateOf("Riverside Park") }
    var activeFilter by remember { mutableStateOf("All Ages") }
    var showFilters by remember { mutableStateOf(false) }
    val selected = pins.find { it.name == selectedPinName }

    Box(Modifier.fillMaxSize()) {
        // Simulated map background
        Box(
            Modifier
                .fillMaxSize()
                .background(Brush.linearGradient(listOf(Color(0xFFE8F4E8), Color(0xFFD4EDE4), Color(0xFFC8E6F0), Color(0xFFD4E8F5))))
        )

        // Pins
        androidx.compose.foundation.layout.BoxWithConstraints(Modifier.fillMaxSize()) {
            val w = maxWidth
            val h = maxHeight
            pins.forEach { pin ->
                val colors = levelColors.getValue(pin.level)
                val isSelected = selectedPinName == pin.name
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .offset(x = w * pin.xPct - 30.dp, y = h * pin.yPct - 60.dp)
                        .clickable { selectedPinName = pin.name }
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        modifier = Modifier
                            .background(if (isSelected) colors.border else Color.White, RoundedCornerShape(16.dp))
                            .padding(horizontal = 10.dp, vertical = 6.dp)
                    ) {
                        Text(pin.emoji, fontSize = 13.sp)
                        Text("${pin.families}", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = if (isSelected) Color.White else Gray700)
                    }
                }
            }
        }

        // Top bar
        Column(Modifier.fillMaxWidth().padding(top = 56.dp, start = 16.dp, end = 16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier
                        .weight(1f)
                        .background(Color.White.copy(alpha = 0.95f), RoundedCornerShape(16.dp))
                        .padding(horizontal = 16.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(Icons.Filled.Search, contentDescription = null, tint = Gray400, modifier = Modifier.size(18.dp))
                    Text("Search parks, playgrounds...", fontSize = 13.sp, color = Gray400, fontWeight = FontWeight.Medium)
                }
                Box(
                    Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(if (showFilters) Blue500 else Color.White.copy(alpha = 0.95f))
                        .clickable { showFilters = !showFilters },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Filled.Tune, contentDescription = "Filters", tint = if (showFilters) Color.White else Gray700, modifier = Modifier.size(18.dp))
                }
            }

            if (showFilters) {
                Spacer(Modifier.height(8.dp))
                Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    ageFilters.forEach { f ->
                        val active = activeFilter == f
                        Text(
                            f, fontSize = 11.sp, fontWeight = FontWeight.Bold,
                            color = if (active) Color.White else Gray700,
                            modifier = Modifier
                                .background(if (active) Blue500 else Color.White.copy(alpha = 0.9f), RoundedCornerShape(50))
                                .clickable { activeFilter = f }
                                .padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }
                }
                Spacer(Modifier.height(6.dp))
                Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    typeFilters.forEach { f ->
                        Text(
                            f, fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = Gray700,
                            modifier = Modifier
                                .background(Color.White.copy(alpha = 0.9f), RoundedCornerShape(50))
                                .padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }
                }
            }
        }

        // Legend
        Column(
            Modifier
                .align(Alignment.TopEnd)
                .padding(top = 112.dp, end = 16.dp)
                .background(Color.White.copy(alpha = 0.95f), RoundedCornerShape(16.dp))
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            listOf("High" to Green500, "Med" to Color(0xFFF59E0B), "Low" to Gray400).forEach { (label, color) ->
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Box(Modifier.size(8.dp).clip(CircleShape).background(color))
                    Text(label, fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Gray600)
                }
            }
        }

        // My location button
        Box(
            Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 16.dp, bottom = 220.dp)
                .size(48.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(Color.White),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Filled.MyLocation, contentDescription = "My location", tint = Blue500, modifier = Modifier.size(20.dp))
        }

        // Selected place card
        if (selected != null) {
            val colors = levelColors.getValue(selected.level)
            Column(
                Modifier
                    .align(Alignment.BottomCenter)
                    .padding(start = 16.dp, end = 16.dp, bottom = 88.dp)
                    .background(Color.White.copy(alpha = 0.97f), RoundedCornerShape(24.dp))
                    .padding(16.dp)
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Box(Modifier.size(56.dp).clip(RoundedCornerShape(16.dp)).background(Color(0xFFF0F9FF)), contentAlignment = Alignment.Center) {
                        Text(selected.emoji, fontSize = 26.sp)
                    }
                    Column(Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(selected.name, fontSize = 14.sp, fontWeight = FontWeight.ExtraBold, color = Gray800)
                            Box(Modifier.background(colors.bg, RoundedCornerShape(50)).padding(horizontal = 8.dp, vertical = 2.dp)) {
                                Text(selected.level.replaceFirstChar { it.uppercase() }, fontSize = 10.sp, fontWeight = FontWeight.Bold, color = colors.dot)
                            }
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text("👨‍👩‍👧 ${selected.families} families", fontSize = 11.sp, color = Gray500)
                            Text("⭐ 4.8", fontSize = 11.sp, color = Gray500)
                            Text("🅿️ Available", fontSize = 11.sp, color = Gray500)
                        }
                        Spacer(Modifier.height(10.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                "View Details", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color.White,
                                modifier = Modifier
                                    .weight(1f)
                                    .background(Brush.linearGradient(listOf(Blue800, Blue500)), RoundedCornerShape(12.dp))
                                    .clickable { navigate(Screen.Place) }
                                    .padding(vertical = 8.dp),
                                textAlign = androidx.compose.ui.text.style.TextAlign.Center
                            )
                            Text(
                                "✓ Check In", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Green600,
                                modifier = Modifier
                                    .background(Green50, RoundedCornerShape(12.dp))
                                    .padding(horizontal = 12.dp, vertical = 8.dp)
                            )
                        }
                    }
                }
            }
        }

        BottomNav(active = Screen.Map, navigate = navigate, modifier = Modifier.align(Alignment.BottomCenter))
    }
}
