package com.nutriweek.app.core.designsystem

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.material3.Shapes
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.unit.dp

private val LightColors: ColorScheme = lightColorScheme(
    primary = GreenPrimary,
    onPrimary = GreenOnPrimary,
    primaryContainer = GreenContainer,
    onPrimaryContainer = OnGreenContainer,

    secondary = AmberSecondary,
    onSecondary = OnAmberSecondary,
    secondaryContainer = AmberContainer,
    onSecondaryContainer = OnAmberContainer,

    tertiary = BlueTertiary,
    onTertiary = OnBlueTertiary,
    tertiaryContainer = BlueContainer,
    onTertiaryContainer = OnBlueContainer,

    background = NeutralBackground,
    onBackground = TextPrimary,
    surface = NeutralSurface,
    onSurface = TextPrimary,
    surfaceVariant = NeutralSurface,
    onSurfaceVariant = TextSecondary,
    outline = NeutralOutline
)

private val DarkColors: ColorScheme = darkColorScheme(
    primary = GreenPrimaryDarkMode,
    onPrimary = GreenOnPrimaryDarkMode,
    primaryContainer = GreenPrimaryDark, // uso del tono más profundo como container
    onPrimaryContainer = GreenOnPrimary,

    secondary = AmberSecondaryDarkMode,
    onSecondary = OnAmberSecondaryDarkMode,
    secondaryContainer = AmberContainer,
    onSecondaryContainer = OnAmberContainer,

    tertiary = BlueTertiaryDarkMode,
    onTertiary = OnBlueTertiaryDarkMode,
    tertiaryContainer = BlueContainer,
    onTertiaryContainer = OnBlueContainer,

    background = NeutralBackgroundDark,
    onBackground = TextPrimaryDark,
    surface = NeutralSurfaceDark,
    onSurface = TextPrimaryDark,
    surfaceVariant = NeutralSurfaceDark,
    onSurfaceVariant = TextSecondaryDark,
    outline = NeutralOutlineDark
)

private val NutriShapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp),
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(14.dp),   // tarjetas y campos
    large = RoundedCornerShape(18.dp),    // diálogos
    extraLarge = RoundedCornerShape(24.dp)
)

/**
 * NutriTheme: aplica MaterialTheme con paleta clara/oscura.
 *
 * @param useDynamicColor Si true y Android 12+ (S), usa dynamic color del sistema.
 *                        Útil si quieres integrar con el tema del dispositivo.
 */
@Composable
fun NutriTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    useDynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        useDynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColors
        else -> LightColors
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = NutriTypography,
        shapes = NutriShapes,
        content = content
    )
}
