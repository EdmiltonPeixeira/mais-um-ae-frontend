package com.playnear.app.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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

private data class OnboardSlide(
    val gradient: List<Color>,
    val icon: String,
    val title: String,
    val subtitle: String,
    val image: String,
    val ctaColor: Color,
)

private val slides = listOf(
    OnboardSlide(
        gradient = listOf(Color(0xFF1E3A8A), Color(0xFF3B82F6)),
        icon = "📍",
        title = "Discover Nearby Families",
        subtitle = "Find parks and playgrounds where families are gathering right now — in real time.",
        image = "https://images.unsplash.com/photo-1596462502278-27bfdc403348?w=360&h=240&fit=crop&auto=format",
        ctaColor = Color(0xFF1E3A8A),
    ),
    OnboardSlide(
        gradient = listOf(Color(0xFF064E3B), Color(0xFF34D399)),
        icon = "🤝",
        title = "Connect with Parents",
        subtitle = "Meet parents with kids the same age in your neighborhood. Build lasting friendships.",
        image = "https://images.unsplash.com/photo-1567965371427-6d12955e4856?w=360&h=240&fit=crop&auto=format",
        ctaColor = Color(0xFF064E3B),
    ),
    OnboardSlide(
        gradient = listOf(Color(0xFF7C2D12), Color(0xFFFF6B52)),
        icon = "🛡️",
        title = "Safe & Trusted Community",
        subtitle = "Every parent is verified. Safety ratings on every location. Peace of mind guaranteed.",
        image = "https://images.unsplash.com/photo-1544820001-3f77b9f1de90?w=360&h=240&fit=crop&auto=format",
        ctaColor = Color(0xFF7C2D12),
    ),
)

@Composable
fun OnboardingScreen(navigate: (Screen) -> Unit) {
    var slide by remember { mutableStateOf(0) }
    val current = slides[slide]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.linearGradient(current.gradient))
    ) {
        Row(Modifier.fillMaxWidth().padding(top = 56.dp, start = 24.dp, end = 24.dp), horizontalArrangement = Arrangement.End) {
            Text(
                "Skip",
                color = Color.White.copy(alpha = 0.6f),
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp,
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color.White.copy(alpha = 0.1f))
                    .clickable { navigate(Screen.Login) }
                    .padding(horizontal = 12.dp, vertical = 6.dp)
            )
        }

        Box(Modifier.weight(1f).fillMaxWidth().padding(horizontal = 32.dp), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    Modifier
                        .clip(RoundedCornerShape(24.dp))
                        .border(3.dp, Color.White.copy(alpha = 0.2f), RoundedCornerShape(24.dp))
                ) {
                    AsyncImage(
                        model = current.image,
                        contentDescription = current.title,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxWidth().height(200.dp)
                    )
                }
                Text(current.icon, fontSize = 44.sp, modifier = Modifier.padding(top = 4.dp))
            }
        }

        Column(Modifier.padding(horizontal = 32.dp).padding(bottom = 4.dp)) {
            Text(current.title, fontSize = 28.sp, fontWeight = FontWeight.ExtraBold, color = Color.White, lineHeight = 34.sp)
            Spacer(Modifier.height(12.dp))
            Text(current.subtitle, fontSize = 16.sp, fontWeight = FontWeight.Medium, color = Color.White.copy(alpha = 0.7f), lineHeight = 22.sp)
        }

        Column(
            modifier = Modifier.padding(horizontal = 32.dp).padding(bottom = 64.dp, top = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                slides.forEachIndexed { i, _ ->
                    Box(
                        Modifier
                            .padding(horizontal = 3.dp)
                            .height(8.dp)
                            .width(if (i == slide) 28.dp else 8.dp)
                            .clip(RoundedCornerShape(50))
                            .background(if (i == slide) Color.White else Color.White.copy(alpha = 0.4f))
                            .clickable { slide = i }
                    )
                }
            }

            Button(
                onClick = { if (slide < slides.size - 1) slide++ else navigate(Screen.Login) },
                colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = current.ctaColor),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth().height(56.dp)
            ) {
                Text(if (slide < slides.size - 1) "Next →" else "Join PlayNear →", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }
        }
    }
}
