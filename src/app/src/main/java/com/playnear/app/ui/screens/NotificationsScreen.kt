package com.playnear.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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

private data class NotificationItem(
    val icon: String, val bg: Color, val title: String, val body: String,
    val time: String, val unread: Boolean, val avatar: String?
)

private val notifications = listOf(
    NotificationItem("👋", Blue50, "Emma is at Riverside Park!", "Your friend just checked in with Oliver (4)", "2 min ago", true,
        "https://images.unsplash.com/photo-1508214751196-bcfd4ca60f91?w=60&h=60&fit=crop&auto=format"),
    NotificationItem("🔥", Orange100, "Riverside Park is getting busy!", "12 families are there now — peak time!", "15 min ago", true, null),
    NotificationItem("🤝", Green50, "Playdate invitation from Mark", "Saturday 3pm at Oak Meadow — ages 4–7", "1h ago", true,
        "https://images.unsplash.com/photo-1531427186611-ecfd6d936c79?w=60&h=60&fit=crop&auto=format"),
    NotificationItem("⛅", Gray50, "Weather alert for tomorrow", "Rain expected — indoor venues recommended", "3h ago", false, null),
    NotificationItem("🎉", Purple50, "New family event nearby", "Summer Family Picnic — this Sunday, City Park", "5h ago", false, null),
    NotificationItem("🏅", Amber100, "You earned a new badge!", "\"Community Star\" — 50 check-ins completed", "1d ago", false, null),
    NotificationItem("📢", Gray50, "PlayNear Community Update", "New safety features added — tap to learn more", "2d ago", false, null),
)

private val filterTabs = listOf("All", "Friends", "Parks", "Events")

@Composable
fun NotificationsScreen(navigate: (Screen) -> Unit) {
    Column(Modifier.fillMaxSize().background(Gray50).verticalScroll(rememberScrollState())) {
        // Header
        Column(Modifier.fillMaxWidth().background(Color.White).padding(horizontal = 20.dp).padding(top = 52.dp, bottom = 16.dp)) {
            Row(Modifier.fillMaxWidth().padding(bottom = 12.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Icon(Icons.Filled.ArrowBack, contentDescription = "Back", tint = Gray700, modifier = Modifier.clickable { navigate(Screen.Home) })
                Text("Notifications", fontSize = 16.sp, fontWeight = FontWeight.ExtraBold, color = Gray800, modifier = Modifier.weight(1f))
                Text("Mark all read", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Blue500)
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                filterTabs.forEach { tab ->
                    val active = tab == "All"
                    Text(
                        tab, fontSize = 12.sp, fontWeight = FontWeight.Bold,
                        color = if (active) Color.White else Gray500,
                        modifier = Modifier.background(if (active) Blue500 else Gray100, RoundedCornerShape(50)).padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }
            }
        }

        // Today
        Column(Modifier.padding(horizontal = 20.dp).padding(top = 16.dp)) {
            Text("TODAY", fontSize = 11.sp, fontWeight = FontWeight.ExtraBold, color = Gray400)
            Spacer(Modifier.height(12.dp))
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                notifications.filter { it.unread }.forEach { n -> NotificationCard(n, unreadStyle = true) }
            }
        }

        // Earlier
        Column(Modifier.padding(horizontal = 20.dp).padding(top = 20.dp, bottom = 32.dp)) {
            Text("EARLIER", fontSize = 11.sp, fontWeight = FontWeight.ExtraBold, color = Gray400)
            Spacer(Modifier.height(12.dp))
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                notifications.filter { !it.unread }.forEach { n -> NotificationCard(n, unreadStyle = false) }
            }
        }
    }
}

@Composable
private fun NotificationCard(n: NotificationItem, unreadStyle: Boolean) {
    Box(
        Modifier
            .fillMaxWidth()
            .background(Color.White.copy(alpha = if (unreadStyle) 1f else 0.8f), RoundedCornerShape(16.dp))
            .border(1.dp, Gray100, RoundedCornerShape(16.dp))
            .padding(14.dp)
    ) {
        if (unreadStyle) {
            Box(Modifier.align(Alignment.TopEnd).size(8.dp).clip(CircleShape).background(Blue500))
        }
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Box {
                if (n.avatar != null) {
                    AsyncImage(model = n.avatar, contentDescription = null, contentScale = ContentScale.Crop, modifier = Modifier.size(48.dp).clip(RoundedCornerShape(16.dp)))
                    Box(
                        Modifier.align(Alignment.BottomEnd).size(24.dp).clip(RoundedCornerShape(12.dp)).background(n.bg).border(2.dp, Color.White, RoundedCornerShape(12.dp)),
                        contentAlignment = Alignment.Center
                    ) { Text(n.icon, fontSize = 13.sp) }
                } else {
                    Box(Modifier.size(48.dp).clip(RoundedCornerShape(16.dp)).background(n.bg), contentAlignment = Alignment.Center) {
                        Text(n.icon, fontSize = 22.sp)
                    }
                }
            }
            Column(Modifier.weight(1f).padding(end = 16.dp)) {
                Text(n.title, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = if (unreadStyle) Gray800 else Gray700)
                Text(n.body, fontSize = 11.sp, color = Gray500, fontWeight = FontWeight.Medium, lineHeight = 15.sp)
                Spacer(Modifier.height(4.dp))
                Text(n.time, fontSize = 10.sp, color = Gray400)
            }
        }
    }
}
