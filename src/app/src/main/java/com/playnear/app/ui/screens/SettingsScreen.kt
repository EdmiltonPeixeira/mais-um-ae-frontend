package com.playnear.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material3.Icon
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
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

private data class ToggleItem(val id: String, val label: String, val sublabel: String, val icon: String, val default: Boolean)
private val toggles = listOf(
    ToggleItem("location", "Share my location", "Show me on the map", "📍", true),
    ToggleItem("checkins", "Auto check-in", "When I arrive at a park", "✅", false),
    ToggleItem("notifications", "Push notifications", "Friends, parks & events", "🔔", true),
    ToggleItem("chat", "Parent chat", "After mutual consent only", "💬", true),
    ToggleItem("visibility", "Profile visibility", "Visible to verified parents", "👁️", true),
    ToggleItem("weather", "Weather alerts", "For outdoor activities", "⛅", true),
)

private data class SettingRow(val icon: String, val label: String, val detail: String?, val highlight: Boolean = false)
private data class SettingSection(val title: String, val items: List<SettingRow>)

private val sections = listOf(
    SettingSection("Account", listOf(
        SettingRow("👤", "Edit Profile", "Sarah Johnson"),
        SettingRow("🔑", "Change Password", "••••••••"),
        SettingRow("📧", "Email", "sarah.j@email.com"),
    )),
    SettingSection("Privacy & Safety", listOf(
        SettingRow("🛡️", "Child Safety Mode", "Enabled", highlight = true),
        SettingRow("🚫", "Blocked Users", "0 users"),
        SettingRow("📋", "Privacy Policy", null),
        SettingRow("🆘", "Emergency Contacts", "2 contacts"),
    )),
    SettingSection("Preferences", listOf(
        SettingRow("🗺️", "Default map radius", "5 km"),
        SettingRow("👶", "Age groups shown", "0–12 years"),
        SettingRow("🌍", "Language", "English"),
    )),
    SettingSection("Support", listOf(
        SettingRow("❓", "Help Center", null),
        SettingRow("⭐", "Rate PlayNear", null),
        SettingRow("📨", "Send Feedback", null),
    )),
)

@Composable
fun SettingsScreen(navigate: (Screen) -> Unit) {
    val toggleStates = remember { mutableStateMapOf<String, Boolean>().apply { toggles.forEach { put(it.id, it.default) } } }

    Column(Modifier.fillMaxSize().background(Gray50).verticalScroll(rememberScrollState())) {
        // Header
        Row(
            Modifier.fillMaxWidth().background(Color.White).padding(horizontal = 20.dp).padding(top = 52.dp, bottom = 16.dp),
            verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(Icons.Filled.ArrowBack, contentDescription = "Back", tint = Gray700, modifier = Modifier.clickable { navigate(Screen.Profile) })
            Text("Settings", fontSize = 16.sp, fontWeight = FontWeight.ExtraBold, color = Gray800)
        }

        Column(Modifier.padding(horizontal = 20.dp).padding(top = 20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            // Profile card
            Row(
                Modifier.fillMaxWidth().background(Color.White, RoundedCornerShape(16.dp)).border(1.dp, Gray100, RoundedCornerShape(16.dp)).padding(16.dp),
                verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                AsyncImage(
                    model = "https://images.unsplash.com/photo-1508214751196-bcfd4ca60f91?w=100&h=100&fit=crop&auto=format",
                    contentDescription = "Sarah", contentScale = ContentScale.Crop,
                    modifier = Modifier.size(56.dp).clip(RoundedCornerShape(16.dp))
                )
                Column(Modifier.weight(1f)) {
                    Text("Sarah Johnson", fontSize = 13.sp, fontWeight = FontWeight.ExtraBold, color = Gray800)
                    Text("sarah.j@email.com", fontSize = 11.sp, color = Gray500)
                    Text("● Verified Parent", fontSize = 10.sp, color = Green500, fontWeight = FontWeight.SemiBold)
                }
                Text(
                    "View", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Blue500,
                    modifier = Modifier.background(Blue50, RoundedCornerShape(12.dp)).clickable { navigate(Screen.Profile) }.padding(horizontal = 12.dp, vertical = 8.dp)
                )
            }

            // Quick toggles
            Column(Modifier.background(Color.White, RoundedCornerShape(16.dp)).border(1.dp, Gray100, RoundedCornerShape(16.dp)).padding(16.dp)) {
                Text("QUICK SETTINGS", fontSize = 11.sp, fontWeight = FontWeight.ExtraBold, color = Gray400)
                Spacer(Modifier.height(12.dp))
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    toggles.forEach { t ->
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            Box(Modifier.size(36.dp).clip(RoundedCornerShape(12.dp)).background(Gray50), contentAlignment = Alignment.Center) {
                                Text(t.icon, fontSize = 16.sp)
                            }
                            Column(Modifier.weight(1f)) {
                                Text(t.label, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Gray700)
                                Text(t.sublabel, fontSize = 10.sp, color = Gray400)
                            }
                            Switch(
                                checked = toggleStates[t.id] == true,
                                onCheckedChange = { toggleStates[t.id] = it },
                                colors = SwitchDefaults.colors(checkedTrackColor = Blue500)
                            )
                        }
                    }
                }
            }

            // Sections
            sections.forEach { section ->
                Column(Modifier.background(Color.White, RoundedCornerShape(16.dp)).border(1.dp, Gray100, RoundedCornerShape(16.dp))) {
                    Text(
                        section.title.uppercase(), fontSize = 11.sp, fontWeight = FontWeight.ExtraBold, color = Gray400,
                        modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 8.dp)
                    )
                    section.items.forEachIndexed { idx, item ->
                        Row(
                            Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Box(
                                Modifier.size(36.dp).clip(RoundedCornerShape(12.dp)).background(if (item.highlight) Color(0xFFFFF0EB) else Gray50),
                                contentAlignment = Alignment.Center
                            ) { Text(item.icon, fontSize = 16.sp) }
                            Column(Modifier.weight(1f)) {
                                Text(item.label, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = if (item.highlight) Orange700 else Gray700)
                                if (item.detail != null) Text(item.detail, fontSize = 11.sp, color = Gray400)
                            }
                            Icon(Icons.Filled.ChevronRight, contentDescription = null, tint = Gray300)
                        }
                    }
                }
            }

            // Sign out
            Column {
                Text(
                    "Sign Out", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Rose600,
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Rose50, RoundedCornerShape(16.dp))
                        .border(1.5.dp, Rose100, RoundedCornerShape(16.dp))
                        .clickable { navigate(Screen.Login) }
                        .padding(vertical = 14.dp)
                )
                Spacer(Modifier.height(12.dp))
                Text(
                    "PlayNear v2.4.1 · Made with ❤️ for families",
                    fontSize = 10.sp, color = Gray400, fontWeight = FontWeight.Medium,
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(32.dp))
            }
        }
    }
}
