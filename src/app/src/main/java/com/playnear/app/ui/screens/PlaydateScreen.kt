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
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import com.playnear.app.ui.theme.*

private data class Candidate(
    val id: Int, val name: String, val avatar: String, val kids: String,
    val compatibility: Int, val distance: String, val badge: Boolean, val status: String,
)

private val candidates = listOf(
    Candidate(1, "Emma & Oliver", "https://images.unsplash.com/photo-1508214751196-bcfd4ca60f91?w=100&h=100&fit=crop&auto=format", "4 yrs", 95, "0.3 km", true, "Online now"),
    Candidate(2, "Mark & Sofia", "https://images.unsplash.com/photo-1531427186611-ecfd6d936c79?w=100&h=100&fit=crop&auto=format", "5, 7 yrs", 88, "0.8 km", true, "Active 1h ago"),
    Candidate(3, "Lisa Chen", "https://images.unsplash.com/photo-1544005313-94ddf0286df2?w=100&h=100&fit=crop&auto=format", "3 yrs", 82, "1.2 km", true, "At Riverside Park"),
    Candidate(4, "Tom & Mia", "https://images.unsplash.com/photo-1517841905240-472988babdf9?w=100&h=100&fit=crop&auto=format", "6, 8 yrs", 74, "2.1 km", false, "Active 3h ago"),
)

private const val selectedDate = "Sat, Jul 12"
private const val selectedTime = "3:00 PM"
private const val selectedLocation = "Riverside Park"

@Composable
fun PlaydateScreen(navigate: (Screen) -> Unit) {
    var invited by remember { mutableStateOf(setOf<Int>()) }
    var sent by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf("Hi! We'd love to meet you at Riverside Park this Saturday with the kids. Let us know if you're interested! 🌳") }

    if (sent) {
        Column(
            Modifier.fillMaxSize().background(Brush.linearGradient(listOf(Green50, Green100))).padding(horizontal = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center
        ) {
            Box(Modifier.size(96.dp).background(Color.White, RoundedCornerShape(24.dp)), contentAlignment = Alignment.Center) {
                Text("🎉", fontSize = 44.sp)
            }
            Spacer(Modifier.height(24.dp))
            Text("Invitations Sent!", fontSize = 22.sp, fontWeight = FontWeight.ExtraBold, color = Gray800, textAlign = androidx.compose.ui.text.style.TextAlign.Center)
            Spacer(Modifier.height(8.dp))
            Text(
                "Your playdate invitations have been sent to ${invited.size} ${if (invited.size == 1) "family" else "families"}. You'll get notified when they respond!",
                fontSize = 13.sp, color = Gray500, fontWeight = FontWeight.Medium, textAlign = androidx.compose.ui.text.style.TextAlign.Center, lineHeight = 18.sp
            )
            Spacer(Modifier.height(32.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    "Invite More", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Gray500,
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    modifier = Modifier.weight(1f).background(Color.White, RoundedCornerShape(16.dp)).border(1.5.dp, Gray200, RoundedCornerShape(16.dp))
                        .clickable { sent = false; invited = setOf() }.padding(vertical = 14.dp)
                )
                Text(
                    "Go Home", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.White,
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    modifier = Modifier.weight(1f).background(Brush.linearGradient(listOf(Green600, Green500)), RoundedCornerShape(16.dp))
                        .clickable { navigate(Screen.Home) }.padding(vertical = 14.dp)
                )
            }
        }
        return
    }

    Column(Modifier.fillMaxSize().background(Gray50)) {
        // Header
        Column(Modifier.fillMaxWidth().background(Brush.linearGradient(listOf(Green800, Green400))).padding(horizontal = 20.dp).padding(top = 56.dp, bottom = 20.dp)) {
            Row(Modifier.fillMaxWidth().padding(bottom = 12.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Icon(Icons.Filled.ArrowBack, contentDescription = "Back", tint = Color.White, modifier = Modifier.clickable { navigate(Screen.Home) })
                Text("Invite to Playdate", fontSize = 15.sp, fontWeight = FontWeight.ExtraBold, color = Color.White, modifier = Modifier.weight(1f))
                Text("🤝", fontSize = 14.sp)
            }
            Row(
                Modifier.fillMaxWidth().background(Color.White.copy(alpha = 0.15f), RoundedCornerShape(16.dp)).padding(12.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("📍", fontSize = 14.sp)
                        Text(selectedLocation, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    }
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("📅", fontSize = 14.sp)
                        Text("$selectedDate · $selectedTime", fontSize = 11.sp, fontWeight = FontWeight.Medium, color = Green100)
                    }
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text("Ages 3–8", fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = Color.White)
                    Text("Max 5 families", fontSize = 10.sp, fontWeight = FontWeight.Medium, color = Green100)
                }
            }
        }

        Column(Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp).padding(top = 20.dp, bottom = 24.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Box(Modifier.size(28.dp).background(Blue100, RoundedCornerShape(8.dp)), contentAlignment = Alignment.Center) { Text("🤖", fontSize = 14.sp) }
                Column {
                    Text("AI-Matched Families", fontSize = 13.sp, fontWeight = FontWeight.ExtraBold, color = Gray800)
                    Text("Sorted by child age compatibility", fontSize = 10.sp, color = Gray400)
                }
            }
            Spacer(Modifier.height(12.dp))

            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                candidates.forEach { c ->
                    val isInvited = invited.contains(c.id)
                    Column(
                        Modifier
                            .fillMaxWidth()
                            .background(Color.White, RoundedCornerShape(16.dp))
                            .border(if (isInvited) 2.dp else 1.dp, if (isInvited) Green400 else Gray100, RoundedCornerShape(16.dp))
                            .padding(14.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            AsyncImage(model = c.avatar, contentDescription = c.name, contentScale = ContentScale.Crop, modifier = Modifier.size(48.dp).clip(RoundedCornerShape(16.dp)))
                            Column(Modifier.weight(1f)) {
                                Text(c.name, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Gray800)
                                Text("👶 ${c.kids} · 📏 ${c.distance}", fontSize = 11.sp, color = Gray400)
                                Text(
                                    (if (c.status.contains("Park")) "🟢 " else "⚪ ") + c.status,
                                    fontSize = 10.sp, fontWeight = FontWeight.SemiBold,
                                    color = if (c.status.contains("Park")) Green600 else Gray400
                                )
                            }
                            Column(horizontalAlignment = Alignment.End, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Box(Modifier.width(56.dp).height(6.dp).background(Gray100, RoundedCornerShape(50))) {
                                        Box(Modifier.fillMaxHeight().fillMaxWidth(c.compatibility / 100f).background(Green400, RoundedCornerShape(50)))
                                    }
                                    Text("${c.compatibility}%", fontSize = 10.sp, fontWeight = FontWeight.ExtraBold, color = Green600)
                                }
                                Text(
                                    if (isInvited) "✓ Invited" else "+ Invite",
                                    fontSize = 12.sp, fontWeight = FontWeight.Bold,
                                    color = if (isInvited) Green600 else Color.White,
                                    modifier = Modifier
                                        .background(if (isInvited) Green100 else Green800, RoundedCornerShape(12.dp))
                                        .clickable { invited = if (isInvited) invited - c.id else invited + c.id }
                                        .padding(horizontal = 12.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(16.dp))
            Text("PERSONAL MESSAGE", fontSize = 11.sp, fontWeight = FontWeight.ExtraBold, color = Gray500)
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(
                value = message, onValueChange = { message = it }, minLines = 3,
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Gray200, unfocusedBorderColor = Gray200),
                shape = androidx.compose.foundation.shape.RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(12.dp))
            Row(
                Modifier.fillMaxWidth().background(Green50, RoundedCornerShape(12.dp)).padding(12.dp),
                verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("🔒", fontSize = 13.sp)
                Text(
                    "Chat is only enabled after both families accept. Children's identities remain private.",
                    fontSize = 10.sp, color = Green700, fontWeight = FontWeight.Medium, lineHeight = 14.sp
                )
            }
        }

        // Action bar
        Box(Modifier.fillMaxWidth().background(Color.White.copy(alpha = 0.97f)).padding(horizontal = 20.dp).padding(top = 16.dp, bottom = 40.dp)) {
            Text(
                if (invited.isNotEmpty()) "🤝 Send ${invited.size} Invitation${if (invited.size > 1) "s" else ""}" else "Select families to invite",
                fontSize = 13.sp, fontWeight = FontWeight.Bold,
                color = if (invited.isNotEmpty()) Color.White else Gray400,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        if (invited.isNotEmpty()) Brush.linearGradient(listOf(Green800, Green400)) else Brush.linearGradient(listOf(Gray200, Gray200)),
                        RoundedCornerShape(16.dp)
                    )
                    .clickable { if (invited.isNotEmpty()) sent = true }
                    .padding(vertical = 14.dp)
            )
        }
    }
}
