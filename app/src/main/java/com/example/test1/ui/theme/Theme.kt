package com.example.test1.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = AlmaPurpleLight,
    onPrimary = Color.White,
    secondary = AlmaGrayTaupe,
    onSecondary = Color.White,
    tertiary = AlmaPurple,
    background = AlmaDarkBackground,
    onBackground = Color.White,
    surface = AlmaDarkBackground,
    onSurface = Color.White,
)

private val LightColorScheme = lightColorScheme(
    primary = AlmaPurple,
    onPrimary = Color.White,
    secondary = AlmaGrayTaupe,
    onSecondary = Color.White,
    tertiary = AlmaPurpleDark,
    background = AlmaBackground,
    onBackground = AlmaCharcoal,
    surface = AlmaBackground,
    onSurface = AlmaCharcoal,
)

@Composable
fun Test1Theme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false, // disabled so Alma brand colors always apply
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}