package com.playnear.app.ui.screens

import androidx.compose.animation.core.tween
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.playnear.app.Screen
import com.playnear.app.ui.theme.*
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(navigate: (Screen) -> Unit) {
    var loaded by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        delay(300)
        loaded = true
    }

    val offsetY by animateDpAsState(if (loaded) 0.dp else 30.dp, tween(700), label = "offset")
    val alpha by animateFloatAsState(if (loaded) 1f else 0f, tween(700), label = "alpha")

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.linearGradient(listOf(Blue900, Blue500, Color(0xFF06B6D4)))
            )
    ) {
        // Decorative circles
        Box(
            Modifier
                .size(240.dp)
                .align(Alignment.TopEnd)
                .offset(x = 60.dp, y = (-60).dp)
                .background(Blue400.copy(alpha = 0.2f), CircleShape)
        )
        Box(
            Modifier
                .size(200.dp)
                .align(Alignment.BottomStart)
                .offset(x = (-80).dp, y = (-80).dp)
                .background(Green400.copy(alpha = 0.15f), CircleShape)
        )

        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .offset(y = offsetY)
                .alpha(alpha)
                .padding(horizontal = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(112.dp)
                    .clip(RoundedCornerShape(36.dp))
                    .background(Color.White.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) {
                Text("🌳", fontSize = 48.sp)
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("PlayNear", fontSize = 34.sp, fontWeight = FontWeight.ExtraBold, color = Color.White)
                Text(
                    "WHERE FAMILIES CONNECT",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = Blue200,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }

            Text(
                "Discover nearby playgrounds where families are gathering right now",
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = Color.White.copy(alpha = 0.7f),
                textAlign = TextAlign.Center,
                modifier = Modifier.widthIn(max = 220.dp)
            )
        }

        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 80.dp)
                .padding(horizontal = 32.dp)
                .fillMaxWidth()
                .alpha(alpha),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(
                onClick = { navigate(Screen.Onboarding) },
                colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = Blue700),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth().height(56.dp)
            ) {
                Text("Get Started →", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }
            Text(
                "Already have an account? Sign in",
                color = Color.White.copy(alpha = 0.7f),
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.clickable { navigate(Screen.Login) }
            )
        }

        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 40.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            repeat(3) { i ->
                Box(
                    Modifier
                        .height(6.dp)
                        .width(if (i == 0) 24.dp else 8.dp)
                        .clip(RoundedCornerShape(50))
                        .background(Color.White.copy(alpha = 0.6f))
                )
            }
        }
    }
}
