package com.playnear.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.playnear.app.Screen
import com.playnear.app.ui.theme.*

private enum class AuthMode { LOGIN, SIGNUP }

@Composable
fun LoginScreen(navigate: (Screen) -> Unit) {
    var mode by remember { mutableStateOf(AuthMode.LOGIN) }
    var email by remember { mutableStateOf("sarah.johnson@email.com") }
    var password by remember { mutableStateOf("password123") }
    var name by remember { mutableStateOf("") }
    var showPass by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Gray50)
            .verticalScroll(rememberScrollState())
    ) {
        // Header
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.linearGradient(listOf(Blue900, Blue500)))
                .padding(top = 64.dp, bottom = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                Modifier
                    .size(64.dp)
                    .background(Color.White.copy(alpha = 0.15f), RoundedCornerShape(20.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text("🌳", fontSize = 28.sp)
            }
            Spacer(Modifier.height(12.dp))
            Text("PlayNear", fontSize = 22.sp, fontWeight = FontWeight.ExtraBold, color = Color.White)
            Text("Where families connect", fontSize = 13.sp, fontWeight = FontWeight.Medium, color = Blue200)
        }

        // Tab switcher
        Row(
            modifier = Modifier
                .padding(horizontal = 24.dp)
                .padding(top = 24.dp)
                .background(Blue50, RoundedCornerShape(16.dp))
                .padding(4.dp)
        ) {
            listOf(AuthMode.LOGIN to "Sign In", AuthMode.SIGNUP to "Create Account").forEach { (m, label) ->
                val selected = mode == m
                Text(
                    label,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    color = if (selected) Blue900 else Gray500,
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    modifier = Modifier
                        .weight(1f)
                        .background(if (selected) Color.White else Color.Transparent, RoundedCornerShape(12.dp))
                        .clickable { mode = m }
                        .padding(vertical = 10.dp)
                )
            }
        }

        // Form
        Column(
            modifier = Modifier.padding(horizontal = 24.dp).padding(top = 24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            if (mode == AuthMode.SIGNUP) {
                LabeledField("FULL NAME", name, { name = it }, placeholder = "Sarah Johnson")
            }
            LabeledField("EMAIL", email, { email = it }, highlighted = true)
            Column {
                Text("PASSWORD", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Gray500, letterSpacing = 0.5.sp)
                Spacer(Modifier.height(6.dp))
                Box {
                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        visualTransformation = if (showPass) VisualTransformation.None else PasswordVisualTransformation(),
                        colors = OutlinedTextFieldDefaults.colors(
                            unfocusedContainerColor = Gray100,
                            focusedContainerColor = Gray100,
                            unfocusedBorderColor = Color.Transparent,
                            focusedBorderColor = Color.Transparent,
                        ),
                        shape = RoundedCornerShape(16.dp),
                        trailingIcon = {
                            Text(
                                if (showPass) "Hide" else "Show",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Gray400,
                                modifier = Modifier.clickable { showPass = !showPass }.padding(end = 8.dp)
                            )
                        },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            if (mode == AuthMode.LOGIN) {
                Text(
                    "Forgot password?",
                    color = Blue500,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 13.sp,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = androidx.compose.ui.text.style.TextAlign.End
                )
            }

            Button(
                onClick = { navigate(Screen.Home) },
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Blue700),
                modifier = Modifier.fillMaxWidth().height(52.dp)
            ) {
                Text(if (mode == AuthMode.LOGIN) "Sign In" else "Create Account", fontWeight = FontWeight.Bold, fontSize = 15.sp)
            }

            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                HorizontalDivider(Modifier.weight(1f), color = Gray200)
                Text("or continue with", fontSize = 11.sp, color = Gray400, fontWeight = FontWeight.Medium)
                HorizontalDivider(Modifier.weight(1f), color = Gray200)
            }

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                listOf("🍎", "G", "f").forEach { icon ->
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .border(1.5.dp, Gray200, RoundedCornerShape(16.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(icon, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Gray700)
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp, bottom = 32.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("🔒 ", fontSize = 13.sp)
                Text(
                    "All accounts are verified for child safety",
                    fontSize = 11.sp,
                    color = Gray400,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

@Composable
private fun LabeledField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String = "",
    highlighted: Boolean = false,
) {
    Column {
        Text(label, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Gray500, letterSpacing = 0.5.sp)
        Spacer(Modifier.height(6.dp))
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = { if (placeholder.isNotEmpty()) Text(placeholder) },
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedContainerColor = Gray100,
                focusedContainerColor = Gray100,
                unfocusedBorderColor = if (highlighted) Blue500 else Color.Transparent,
                focusedBorderColor = Blue500,
            ),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth()
        )
    }
}
