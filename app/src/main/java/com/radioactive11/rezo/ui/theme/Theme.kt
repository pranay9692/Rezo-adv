package com.radioactive11.rezo.ui.theme

import androidx.compose.material3.LocalContentColor
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.foundation.isSystemInDarkTheme
import com.radioactive11.rezo.data.AppPrefs
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.compositeOver

// Rezo's colours on Material's colour roles, so built-in pieces (buttons, sheets, menus, the
// navigation bar, text fields) look like Rezo without restyling each one. Dark only, on every phone,
// whatever the phone's own light/dark setting is.
//
// The surface levels climb the gray ramp: the page is true black, cards are gray900, and things
// that sit on top (menus, sheets, dialogs) get lighter. Text on them is white or gray400.
val RezoColorScheme = darkColorScheme(
    // Pulse is the one accent: Play buttons, the current song, the selected tab, focus.
    primary = Palette.pulse500,
    onPrimary = Palette.black,
    primaryContainer = Palette.pulse700,
    onPrimaryContainer = Palette.white,
    inversePrimary = Palette.pulse600,

    // Rezo has no second accent, so the "secondary" roles are neutral grays. Material uses them for
    // tonal buttons and selected chips.
    secondary = Palette.gray200,
    onSecondary = Palette.black,
    secondaryContainer = Palette.gray700,
    onSecondaryContainer = Palette.white,

    tertiary = Palette.pulse300,
    onTertiary = Palette.black,
    tertiaryContainer = Palette.gray800,
    onTertiaryContainer = Palette.pulse300,

    background = Palette.black,
    onBackground = Palette.textPrimary,
    surface = Palette.black,
    onSurface = Palette.textPrimary,
    surfaceVariant = Palette.gray800,
    onSurfaceVariant = Palette.textSecondary,
    // Material lifts raised surfaces by tinting them with this. White keeps the lift neutral gray
    // instead of orange.
    surfaceTint = Palette.white,

    surfaceDim = Palette.black,
    surfaceBright = Palette.gray700,
    surfaceContainerLowest = Palette.black,
    surfaceContainerLow = Palette.gray950,
    surfaceContainer = Palette.gray900,
    surfaceContainerHigh = Palette.gray850,
    surfaceContainerHighest = Palette.gray800,

    inverseSurface = Palette.gray100,
    inverseOnSurface = Palette.gray900,

    error = Palette.danger,
    onError = Palette.black,
    errorContainer = Palette.danger.copy(alpha = 0.18f).compositeOver(Palette.black),
    onErrorContainer = Palette.danger,

    // Hairlines: outlined buttons and fields use outline, dividers use outlineVariant.
    outline = Palette.borderStrong,
    outlineVariant = Palette.borderSubtle,
    scrim = Color.Black,
)

// The accent colours offered in Settings.
val Accents = listOf(
    "Orange" to Palette.pulse500,
    "Pink" to Color(0xFFFF4F8B),
    "Blue" to Palette.blue500,
    "Green" to Palette.green500,
)

private val LightColors = lightColorScheme(
    onPrimary = Color.Black,
    secondaryContainer = Color(0xFFE4E4E9),
    onSecondaryContainer = Color.Black,
    background = Color(0xFFF7F7F9),
    onBackground = Color(0xFF111113),
    surface = Color(0xFFF7F7F9),
    onSurface = Color(0xFF111113),
    surfaceVariant = Color(0xFFE9E9EE),
    onSurfaceVariant = Color(0xFF5B5B63),
    surfaceContainerLowest = Color.White,
    surfaceContainerLow = Color.White,
    surfaceContainer = Color.White,
    surfaceContainerHigh = Color.White,
    surfaceContainerHighest = Color(0xFFE9E9EE),
    outline = Color(0x47000000),
    outlineVariant = Color(0x1F000000),
)

@Composable
fun isAppDark(): Boolean = when (AppPrefs.theme) {
    "light" -> false
    "phone" -> isSystemInDarkTheme()
    else -> true
}

@Composable
fun RezoTheme(dark: Boolean = isAppDark(), content: @Composable () -> Unit) {
    var colors = if (dark) RezoColorScheme else LightColors
    colors = colors.copy(
        primary = if (dark) Color(0xFFE5E5EA) else Color(0xFF3A3A3C),
        onPrimary = if (dark) Color.Black else Color.White,
    )
    if (AppPrefs.christmas) {
        colors = colors.copy(
            primary = Color(0xFFE5484D),
            onPrimary = Color.White,
            secondaryContainer = Color(0xFF1F6B45),
            onSecondaryContainer = Color.White,
        )
    }
    if (AppPrefs.contrast) {
        colors = colors.copy(
            onSurfaceVariant = if (dark) Palette.gray200 else Color(0xFF2A2A2F),
            outlineVariant = colors.outline,
        )
    }
    MaterialTheme(
        colorScheme = colors,
        typography = RezoTypography,
        shapes = RezoShapes,
    ) {
        CompositionLocalProvider(LocalContentColor provides colors.onBackground, content = content)
    }
}
