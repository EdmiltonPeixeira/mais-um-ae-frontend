package com.playnear.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.TextStyle
import androidx.compose.material3.Typography

private val PlayNearColorScheme = lightColorScheme(
    primary = Blue500,
    onPrimary = White,
    secondary = Green400,
    background = AppBackground,
    surface = White,
    error = Rose600,
)

private val PlayNearTypography = Typography(
    bodyLarge = TextStyle(fontWeight = FontWeight.Medium),
    bodyMedium = TextStyle(fontWeight = FontWeight.Medium),
)

@Composable
fun PlayNearTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = PlayNearColorScheme,
        typography = PlayNearTypography,
        content = content
    )
}
