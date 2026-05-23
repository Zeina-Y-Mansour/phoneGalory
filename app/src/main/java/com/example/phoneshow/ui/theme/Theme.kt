package com.example.phoneshow.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable

private val AppColorScheme = lightColorScheme(
    primary         = PrimaryBlue,
    onPrimary       = CardWhite,
    secondary       = AccentOrange,
    background      = BackgroundGray,
    surface         = CardWhite,
    onBackground    = TextDark,
    onSurface       = TextDark,
)

@Composable
fun PhoneShowTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = AppColorScheme,
        typography  = Typography(),
        content     = content
    )
}