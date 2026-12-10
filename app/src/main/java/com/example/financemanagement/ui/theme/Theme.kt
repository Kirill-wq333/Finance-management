package com.example.financemanagement.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

object FinanceTheme {
    val backLightMode = Color(0xFFF1FFF3)
    val lightGreen = Color(0xFFDFF7E2)
    val mainGreen = Color(0xFF00D09E)
    val greenBar = Color(0xFF0E3E3E)
    val lettersAndIcons = Color(0xFF093030)
    val backDarkMode = Color(0xFF052224)
    val secondaryDarkMode = Color(0xFF031314)
    val lightBlueBtn = Color(0xFF6DB6FE)
    val blueBtn = Color(0xFF3299FF)
    val oceanBlueBtn = Color(0xFF0068FF)
}

// primary - l=mainGreen d=lightGreen
// onPrimary - l=backDarkMode d=lightGreen
// primaryContainer - l=lightGreen d=greenBar
// inversePrimary - l=mainGreen d=lightGreen
// background - l=White d=backDarkMode
// onBackground - l=backLightMode d=lettersAndIcons
// onTertiaryContainer - l=lightGreen d=lettersAndIcons
// tertiary - l=greenBar d=backLightMode
// onTertiary - l=Color(0xFF363130) d=backLightMode
// outline - l=lettersAndIcons d=lightGreen
// outlineVariant - l=lettersAndIcons d=backLightMode
// surfaceTint - l=backLightMode d=White
// surface - l=greenBar d=mainGreen
// onSurface - l=backLightMode d=lettersAndIcons
// inverseSurface - l=blueBtn d=mainGreen
// scrim - l=backDarkMode d=backLightMode
// secondary - l=backLightMode d=backDarkMode
// onSecondary - l=mainGreen d=backDarkMode
// secondaryContainer - l=greenBar d=lightGreen

private val LightColorScheme = lightColorScheme(
    primary = FinanceTheme.mainGreen,
    onPrimary = FinanceTheme.backDarkMode,
    primaryContainer = FinanceTheme.lightGreen,
    onPrimaryContainer = FinanceTheme.lettersAndIcons,
    inversePrimary = FinanceTheme.mainGreen,
    background = Color.White,
    onBackground = FinanceTheme.backLightMode,
    onTertiaryContainer = FinanceTheme.lightGreen,
    tertiary = FinanceTheme.greenBar,
    onTertiary = Color(0xFF363130),
    outline = FinanceTheme.lettersAndIcons,
    outlineVariant = FinanceTheme.lettersAndIcons,
    surfaceTint = FinanceTheme.backLightMode,
    surface = FinanceTheme.greenBar,
    onSurface = FinanceTheme.backLightMode,
    inverseSurface = FinanceTheme.blueBtn,
    scrim = FinanceTheme.backDarkMode,
    secondary = FinanceTheme.backLightMode,
    onSecondary = FinanceTheme.mainGreen,
    secondaryContainer = FinanceTheme.greenBar,
)

private val DarkColorScheme = darkColorScheme(
    primary = FinanceTheme.lightGreen,
    onPrimary = FinanceTheme.lightGreen,
    primaryContainer = FinanceTheme.greenBar,
    onPrimaryContainer = FinanceTheme.greenBar,
    inversePrimary = FinanceTheme.backLightMode,
    background = FinanceTheme.backDarkMode,
    onBackground = FinanceTheme.lettersAndIcons,
    onTertiaryContainer = FinanceTheme.lettersAndIcons,
    tertiary = FinanceTheme.backLightMode,
    onTertiary = FinanceTheme.backLightMode,
    outline = FinanceTheme.lightGreen,
    outlineVariant = FinanceTheme.backLightMode,
    surfaceTint = Color.White,
    surface = FinanceTheme.mainGreen,
    onSurface = FinanceTheme.lettersAndIcons,
    inverseSurface = FinanceTheme.mainGreen,
    scrim = FinanceTheme.backLightMode,
    secondary = FinanceTheme.backDarkMode,
    onSecondary = FinanceTheme.backDarkMode,
    secondaryContainer = FinanceTheme.lightGreen,
)
val LocalFinanceColorScheme = staticCompositionLocalOf { LightColorScheme }
@Composable
fun FinanceManagementTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val financeColorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = financeColorScheme,
        typography = Typography,
        content = {
            CompositionLocalProvider(
                LocalFinanceColorScheme provides financeColorScheme
            ) {
                content()
            }
        }
    )
}