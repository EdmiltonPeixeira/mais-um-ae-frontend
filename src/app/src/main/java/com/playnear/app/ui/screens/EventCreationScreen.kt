package com.playnear.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.playnear.app.Screen
import com.playnear.app.ui.theme.*

private data class EventType(val id: String, val icon: String, val label: String)
private val eventTypes = listOf(
    EventType("playdate", "🤝", "Playdate"),
    EventType("picnic", "🧺", "Picnic"),
    EventType("birthday", "🎂", "Birthday"),
    EventType("sports", "⚽", "Sports"),
    EventType("art", "🎨", "Art & Craft"),
    EventType("nature", "🌿", "Nature Walk"),
)

private val ageGroups = listOf("0–2", "3–5", "6–8", "9–12", "All ages")

@OptIn(androidx.compose.foundation.layout.ExperimentalLayoutApi::class)
@Composable
fun EventCreationScreen(navigate: (Screen) -> Unit) {
    var eventType by remember { mutableStateOf("playdate") }
    var title by remember { mutableStateOf("Saturday Playdate at Riverside Park") }
    var date by remember { mutableStateOf("2026-07-12") }
    var time by remember { mutableStateOf("15:00") }
    var maxFamilies by remember { mutableStateOf(5) }
    var selectedAges by remember { mutableStateOf(setOf("3–5", "6–8")) }
    var description by remember { mutableStateOf("Come join us for a fun afternoon at Riverside Park! Kids can enjoy the sandpit, swings, and open play areas. Parents, bring snacks to share 🍎") }
    var step by remember { mutableStateOf(1) }

    Column(Modifier.fillMaxSize().background(Gray50)) {
        // Header
        Column(Modifier.fillMaxWidth().background(Brush.linearGradient(listOf(Purple600, Purple400))).padding(horizontal = 20.dp).padding(top = 56.dp, bottom = 20.dp)) {
            Row(Modifier.fillMaxWidth().padding(bottom = 12.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Icon(Icons.Filled.ArrowBack, contentDescription = "Back", tint = Color.White, modifier = Modifier.clickable { navigate(Screen.Feed) })
                Text("Create Event", fontSize = 15.sp, fontWeight = FontWeight.ExtraBold, color = Color.White, modifier = Modifier.weight(1f))
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    (1..3).forEach { s ->
                        Box(
                            Modifier.height(6.dp).width(if (s <= step) 20.dp else 8.dp)
                                .background(if (s <= step) Color.White else Color.White.copy(alpha = 0.3f), RoundedCornerShape(50))
                        )
                    }
                }
            }
            Text(
                when (step) { 1 -> "Step 1 of 3 · Event Details"; 2 -> "Step 2 of 3 · Location & Time"; else -> "Step 3 of 3 · Preferences" },
                fontSize = 13.sp, fontWeight = FontWeight.Medium, color = Purple100
            )
        }

        Column(Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp).padding(top = 20.dp, bottom = 24.dp), verticalArrangement = Arrangement.spacedBy(20.dp)) {
            when (step) {
                1 -> {
                    Column {
                        Text("EVENT TYPE", fontSize = 11.sp, fontWeight = FontWeight.ExtraBold, color = Gray500)
                        Spacer(Modifier.height(10.dp))
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            eventTypes.chunked(3).forEach { row ->
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    row.forEach { et ->
                                        val selected = eventType == et.id
                                        Column(
                                            modifier = Modifier
                                                .weight(1f)
                                                .background(if (selected) Purple50 else Color.White, RoundedCornerShape(16.dp))
                                                .border(if (selected) 2.dp else 1.5.dp, if (selected) Purple600 else Gray100, RoundedCornerShape(16.dp))
                                                .clickable { eventType = et.id }
                                                .padding(vertical = 12.dp),
                                            horizontalAlignment = Alignment.CenterHorizontally,
                                            verticalArrangement = Arrangement.spacedBy(6.dp)
                                        ) {
                                            Text(et.icon, fontSize = 22.sp)
                                            Text(et.label, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = if (selected) Purple600 else Gray500)
                                        }
                                    }
                                }
                            }
                        }
                    }

                    Column {
                        Text("EVENT TITLE", fontSize = 11.sp, fontWeight = FontWeight.ExtraBold, color = Gray500)
                        Spacer(Modifier.height(8.dp))
                        OutlinedTextField(
                            value = title, onValueChange = { title = it },
                            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Purple600, unfocusedBorderColor = Purple600),
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    Column {
                        Text("DESCRIPTION", fontSize = 11.sp, fontWeight = FontWeight.ExtraBold, color = Gray500)
                        Spacer(Modifier.height(8.dp))
                        OutlinedTextField(
                            value = description, onValueChange = { description = it },
                            minLines = 4,
                            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Gray200, unfocusedBorderColor = Gray200),
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
                2 -> {
                    Column {
                        Text("LOCATION", fontSize = 11.sp, fontWeight = FontWeight.ExtraBold, color = Gray500)
                        Spacer(Modifier.height(8.dp))
                        Row(
                            Modifier.fillMaxWidth().background(Color.White, RoundedCornerShape(16.dp)).border(2.dp, Purple600, RoundedCornerShape(16.dp)).padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text("📍", fontSize = 16.sp)
                            Text("Riverside Park", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Gray800, modifier = Modifier.weight(1f))
                            Text("Change", fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = Purple600)
                        }
                    }

                    Box(
                        Modifier.fillMaxWidth().height(128.dp).background(Brush.linearGradient(listOf(Color(0xFFE8F4E8), Color(0xFFC8E6F0))), RoundedCornerShape(16.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("🗺️", fontSize = 30.sp)
                            Text("Riverside Park · 0.4 km", fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = Gray400)
                        }
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        Column(Modifier.weight(1f)) {
                            Text("DATE", fontSize = 11.sp, fontWeight = FontWeight.ExtraBold, color = Gray500)
                            Spacer(Modifier.height(8.dp))
                            OutlinedTextField(
                                value = date, onValueChange = { date = it }, shape = RoundedCornerShape(16.dp),
                                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Gray200, unfocusedBorderColor = Gray200),
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                        Column(Modifier.weight(1f)) {
                            Text("TIME", fontSize = 11.sp, fontWeight = FontWeight.ExtraBold, color = Gray500)
                            Spacer(Modifier.height(8.dp))
                            OutlinedTextField(
                                value = time, onValueChange = { time = it }, shape = RoundedCornerShape(16.dp),
                                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Gray200, unfocusedBorderColor = Gray200),
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }
                else -> {
                    Column {
                        Text("CHILDREN'S AGE GROUPS", fontSize = 11.sp, fontWeight = FontWeight.ExtraBold, color = Gray500)
                        Spacer(Modifier.height(10.dp))
                        androidx.compose.foundation.layout.FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            ageGroups.forEach { age ->
                                val selected = selectedAges.contains(age)
                                Text(
                                    "$age yrs", fontSize = 13.sp, fontWeight = FontWeight.Bold,
                                    color = if (selected) Color.White else Gray500,
                                    modifier = Modifier
                                        .background(if (selected) Purple600 else Color.White, RoundedCornerShape(12.dp))
                                        .border(if (selected) 2.dp else 1.5.dp, if (selected) Purple600 else Gray200, RoundedCornerShape(12.dp))
                                        .clickable { selectedAges = if (selected) selectedAges - age else selectedAges + age }
                                        .padding(horizontal = 16.dp, vertical = 10.dp)
                                )
                            }
                        }
                    }

                    Column {
                        Text("MAX FAMILIES: $maxFamilies", fontSize = 11.sp, fontWeight = FontWeight.ExtraBold, color = Gray500)
                        Spacer(Modifier.height(10.dp))
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                            Text(
                                "−", fontSize = 20.sp, fontWeight = FontWeight.Bold,
                                modifier = Modifier.background(Color.White, RoundedCornerShape(12.dp)).border(1.5.dp, Gray200, RoundedCornerShape(12.dp))
                                    .clickable { maxFamilies = maxOf(1, maxFamilies - 1) }.padding(horizontal = 14.dp, vertical = 8.dp)
                            )
                            Box(Modifier.weight(1f).height(8.dp).background(Gray100, RoundedCornerShape(50))) {
                                Box(Modifier.fillMaxHeight().fillMaxWidth(maxFamilies / 20f).background(Purple600, RoundedCornerShape(50)))
                            }
                            Text(
                                "+", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.White,
                                modifier = Modifier.background(Purple600, RoundedCornerShape(12.dp))
                                    .clickable { maxFamilies = minOf(20, maxFamilies + 1) }.padding(horizontal = 14.dp, vertical = 8.dp)
                            )
                        }
                    }

                    Column(Modifier.background(Color.White, RoundedCornerShape(16.dp)).border(1.5.dp, Gray100, RoundedCornerShape(16.dp)).padding(16.dp)) {
                        listOf(
                            Triple("Require approval to join", "You review each family", true),
                            Triple("Notify nearby families", "AI-matched by age compatibility", true),
                            Triple("Share on community feed", "Public event post", false),
                        ).forEach { (label, sublabel, checked) ->
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.padding(vertical = 8.dp)) {
                                Box(
                                    Modifier.size(20.dp).background(if (checked) Purple600 else Color.White, RoundedCornerShape(6.dp))
                                        .border(if (checked) 0.dp else 2.dp, Gray200, RoundedCornerShape(6.dp)),
                                    contentAlignment = Alignment.Center
                                ) { if (checked) Text("✓", fontSize = 10.sp, color = Color.White, fontWeight = FontWeight.Bold) }
                                Column {
                                    Text(label, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Gray700)
                                    Text(sublabel, fontSize = 10.sp, color = Gray400)
                                }
                            }
                        }
                    }
                }
            }
        }

        // Action bar
        Row(
            Modifier.fillMaxWidth().background(Color.White.copy(alpha = 0.97f)).padding(horizontal = 20.dp).padding(top = 16.dp, bottom = 40.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (step > 1) {
                Text(
                    "Back", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Gray500,
                    modifier = Modifier.background(Gray100, RoundedCornerShape(16.dp)).clickable { step-- }.padding(horizontal = 20.dp, vertical = 14.dp)
                )
            }
            Text(
                if (step < 3) "Continue →" else "🎉 Create Event",
                fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.White,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                modifier = Modifier
                    .weight(1f)
                    .background(Brush.linearGradient(listOf(Purple700, Purple600)), RoundedCornerShape(16.dp))
                    .clickable { if (step < 3) step++ else navigate(Screen.Feed) }
                    .padding(vertical = 14.dp)
            )
        }
    }
}
