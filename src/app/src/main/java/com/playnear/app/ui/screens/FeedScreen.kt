package com.playnear.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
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
import com.playnear.app.ui.components.BottomNav
import com.playnear.app.ui.theme.*

private data class Post(
    val id: Int, val author: String, val avatar: String, val verified: Boolean,
    val time: String, val location: String?, val text: String, val image: String?,
    val likes: Int, val comments: Int, val liked: Boolean, val type: String,
)

private val posts = listOf(
    Post(1, "Emma & Oliver", "https://images.unsplash.com/photo-1508214751196-bcfd4ca60f91?w=80&h=80&fit=crop&auto=format", true,
        "10 min ago", "Riverside Park",
        "Beautiful morning at Riverside Park! Oliver made 3 new friends already 🎉 Perfect weather, the sandpit area is amazing today!",
        "https://images.unsplash.com/photo-1527525443983-6e60c75fff46?w=400&h=280&fit=crop&auto=format", 24, 8, true, "photo"),
    Post(2, "Mark Anderson", "https://images.unsplash.com/photo-1531427186611-ecfd6d936c79?w=80&h=80&fit=crop&auto=format", true,
        "1h ago", null,
        "💡 Tip for parents: Oak Meadow Playground has a great shaded area perfect for toddlers during the warm afternoon hours. Highly recommend!",
        null, 45, 12, false, "tip"),
    Post(3, "Lisa & Tom", "https://images.unsplash.com/photo-1544005313-94ddf0286df2?w=80&h=80&fit=crop&auto=format", false,
        "2h ago", "Oak Meadow",
        "🎉 Organizing a playdate this Saturday at Oak Meadow! Kids ages 3-6 welcome. Who's in? Drop a comment!",
        null, 18, 23, false, "event"),
    Post(4, "Mia Chen", "https://images.unsplash.com/photo-1517841905240-472988babdf9?w=80&h=80&fit=crop&auto=format", true,
        "4h ago", "Harbour Beach",
        "Low tide today = perfect beach day! Tide pools full of little crabs and starfish. Kids absolutely loved it 🦀",
        "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?w=400&h=240&fit=crop&auto=format", 67, 15, false, "photo"),
)

private data class Story(val name: String, val avatar: String?, val active: Boolean)
private val stories = listOf(
    Story("Your Story", null, false),
    Story("Emma W.", "https://images.unsplash.com/photo-1508214751196-bcfd4ca60f91?w=80&h=80&fit=crop&auto=format", true),
    Story("Mark A.", "https://images.unsplash.com/photo-1531427186611-ecfd6d936c79?w=80&h=80&fit=crop&auto=format", true),
    Story("Lisa T.", "https://images.unsplash.com/photo-1544005313-94ddf0286df2?w=80&h=80&fit=crop&auto=format", false),
    Story("Mia C.", "https://images.unsplash.com/photo-1517841905240-472988babdf9?w=80&h=80&fit=crop&auto=format", true),
)

private val feedTabs = listOf("For You", "Following", "Events", "Tips")

@Composable
fun FeedScreen(navigate: (Screen) -> Unit) {
    var likedPosts by remember { mutableStateOf(setOf(1)) }
    var activeTab by remember { mutableStateOf("For You") }

    Box(Modifier.fillMaxSize().background(Gray50)) {
        Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(bottom = 100.dp)) {
            // Header
            Row(
                Modifier.fillMaxWidth().background(Color.White).padding(horizontal = 20.dp).padding(top = 52.dp, bottom = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Community", fontSize = 18.sp, fontWeight = FontWeight.ExtraBold, color = Gray800)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Box(
                        Modifier.size(36.dp).clip(RoundedCornerShape(12.dp)).background(Gray50).clickable { navigate(Screen.Notifications) },
                        contentAlignment = Alignment.Center
                    ) { Text("🔔", fontSize = 15.sp) }
                    Box(Modifier.size(36.dp).clip(RoundedCornerShape(12.dp)).background(Gray50), contentAlignment = Alignment.Center) {
                        Text("✉️", fontSize = 15.sp)
                    }
                }
            }

            // Tabs
            Row(Modifier.fillMaxWidth().background(Color.White).padding(horizontal = 20.dp, vertical = 8.dp), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                feedTabs.forEach { tab ->
                    val active = activeTab == tab
                    Text(
                        tab, fontSize = 13.sp, fontWeight = FontWeight.Bold,
                        color = if (active) Blue500 else Gray400,
                        modifier = Modifier.clickable { activeTab = tab }.padding(bottom = 6.dp)
                    )
                }
            }
            HorizontalDivider(color = Gray100)

            // Stories
            Row(
                Modifier.fillMaxWidth().background(Color.White).horizontalScroll(rememberScrollState()).padding(start = 20.dp, top = 12.dp, bottom = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                stories.forEach { s ->
                    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Box(
                            Modifier.size(56.dp).clip(RoundedCornerShape(16.dp))
                                .border(if (s.active) 2.5.dp else 2.dp, if (s.active) Blue500 else Gray200, RoundedCornerShape(16.dp))
                                .background(if (s.avatar == null) Gray100 else Color.Transparent),
                            contentAlignment = Alignment.Center
                        ) {
                            if (s.avatar != null) {
                                AsyncImage(model = s.avatar, contentDescription = s.name, contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize())
                            } else {
                                Text("+", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Blue400)
                            }
                        }
                        Text(s.name, fontSize = 10.sp, fontWeight = FontWeight.SemiBold, color = Gray700)
                    }
                }
            }
            HorizontalDivider(color = Gray100)

            // Feed
            Column(Modifier.padding(horizontal = 16.dp).padding(top = 12.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                posts.forEach { post ->
                    val isLiked = likedPosts.contains(post.id)
                    Column(Modifier.fillMaxWidth().background(Color.White, RoundedCornerShape(16.dp)).border(1.dp, Gray100, RoundedCornerShape(16.dp))) {
                        Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp).padding(top = 12.dp, bottom = 8.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            Box {
                                AsyncImage(model = post.avatar, contentDescription = post.author, contentScale = ContentScale.Crop, modifier = Modifier.size(40.dp).clip(RoundedCornerShape(12.dp)))
                                if (post.verified) {
                                    Box(Modifier.align(Alignment.BottomEnd).size(16.dp).clip(CircleShape).background(Blue500).border(1.5.dp, Color.White, CircleShape), contentAlignment = Alignment.Center) {
                                        Text("✓", fontSize = 8.sp, color = Color.White)
                                    }
                                }
                            }
                            Column(Modifier.weight(1f)) {
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Text(post.author, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Gray800)
                                    if (post.type == "tip") Box(Modifier.background(Amber100, RoundedCornerShape(50)).padding(horizontal = 6.dp, vertical = 1.dp)) {
                                        Text("💡 TIP", fontSize = 9.sp, fontWeight = FontWeight.Bold, color = Color(0xFFB45309))
                                    }
                                    if (post.type == "event") Box(Modifier.background(Purple100, RoundedCornerShape(50)).padding(horizontal = 6.dp, vertical = 1.dp)) {
                                        Text("🎉 EVENT", fontSize = 9.sp, fontWeight = FontWeight.Bold, color = Purple600)
                                    }
                                }
                                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Text(post.time, fontSize = 10.sp, color = Gray400)
                                    if (post.location != null) Text("· 📍 ${post.location}", fontSize = 10.sp, color = Gray400)
                                }
                            }
                            Text("···", fontSize = 18.sp, color = Gray400)
                        }

                        Text(post.text, fontSize = 13.sp, color = Gray700, fontWeight = FontWeight.Medium, lineHeight = 18.sp, modifier = Modifier.padding(horizontal = 16.dp).padding(bottom = 8.dp))

                        if (post.image != null) {
                            AsyncImage(
                                model = post.image, contentDescription = "Post", contentScale = ContentScale.Crop,
                                modifier = Modifier.padding(horizontal = 16.dp).padding(bottom = 12.dp).fillMaxWidth().height(180.dp).clip(RoundedCornerShape(12.dp))
                            )
                        }

                        Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp).padding(bottom = 12.dp, top = 6.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp),
                                modifier = Modifier
                                    .background(if (isLiked) Rose50 else Gray50, RoundedCornerShape(12.dp))
                                    .clickable { likedPosts = if (isLiked) likedPosts - post.id else likedPosts + post.id }
                                    .padding(horizontal = 10.dp, vertical = 6.dp)
                            ) {
                                Text(if (isLiked) "❤️" else "🤍", fontSize = 15.sp)
                                val delta = (if (isLiked && !post.liked) 1 else if (!isLiked && post.liked) -1 else 0)
                                Text("${post.likes + delta}", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = if (isLiked) Rose500 else Gray400)
                            }
                            Row(
                                verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp),
                                modifier = Modifier.background(Gray50, RoundedCornerShape(12.dp)).padding(horizontal = 10.dp, vertical = 6.dp)
                            ) {
                                Text("💬", fontSize = 15.sp)
                                Text("${post.comments}", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Gray400)
                            }
                            Spacer(Modifier.weight(1f))
                            Text("🔗", fontSize = 15.sp, modifier = Modifier.background(Gray50, RoundedCornerShape(12.dp)).padding(horizontal = 10.dp, vertical = 6.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("📌", fontSize = 15.sp, modifier = Modifier.background(Gray50, RoundedCornerShape(12.dp)).padding(horizontal = 10.dp, vertical = 6.dp))
                        }
                    }
                }
            }
        }

        // FAB
        Box(
            Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 20.dp, bottom = 105.dp)
                .size(56.dp)
                .clip(RoundedCornerShape(18.dp))
                .background(androidx.compose.ui.graphics.Brush.linearGradient(listOf(Blue800, Blue500)))
                .clickable { navigate(Screen.Event) },
            contentAlignment = Alignment.Center
        ) { Text("+", fontSize = 26.sp, color = Color.White) }

        BottomNav(active = Screen.Feed, navigate = navigate, modifier = Modifier.align(Alignment.BottomCenter))
    }
}
