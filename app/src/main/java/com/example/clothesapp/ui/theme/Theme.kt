package com.example.clothesapp.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val LightColorScheme = lightColorScheme(
    primary            = CharcoalBlack,
    onPrimary          = PureWhite,
    primaryContainer   = LightGray,
    onPrimaryContainer = CharcoalBlack,
    secondary          = MediumGray,
    onSecondary        = PureWhite,
    secondaryContainer = SurfaceGray,
    onSecondaryContainer = CharcoalBlack,
    tertiary           = GoldAccent,
    onTertiary         = PureWhite,
    background         = SoftWhite,
    onBackground       = CharcoalBlack,
    surface            = PureWhite,
    onSurface          = CharcoalBlack,
    surfaceVariant     = WarmCream,
    onSurfaceVariant   = MediumGray,
    outline            = BorderGray,
    outlineVariant     = LightGray
)

private val DarkColorScheme = darkColorScheme(
    primary            = WarmCream,
    onPrimary          = DeepBlack,
    primaryContainer   = DarkCard,
    onPrimaryContainer = WarmCream,
    secondary          = DarkTextSecondary,
    onSecondary        = DarkBackground,
    secondaryContainer = DarkSurface,
    onSecondaryContainer = DarkText,
    tertiary           = GoldAccent,
    onTertiary         = DeepBlack,
    background         = DarkBackground,
    onBackground       = DarkText,
    surface            = DarkSurface,
    onSurface          = DarkText,
    surfaceVariant     = DarkCard,
    onSurfaceVariant   = DarkTextSecondary,
    outline            = DarkBorder,
    outlineVariant     = DarkCard
)

@Composable
fun ClothesAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            WindowCompat.getInsetsController(window, view)
                .isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography  = Typography,
        content     = content
    )
}