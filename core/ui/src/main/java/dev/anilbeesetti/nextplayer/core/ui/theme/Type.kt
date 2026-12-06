package dev.anilbeesetti.nextplayer.core.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import dev.anilbeesetti.nextplayer.core.ui.R

/** Interface family. Two weights only: 400 for text, 500 for emphasis. */
val GeistFamily = FontFamily(
    Font(
        resId = R.font.geist_regular,
        weight = FontWeight.Normal,
    ),
    Font(
        resId = R.font.geist_medium,
        weight = FontWeight.Medium,
    ),
)

/** Figures and meta such as duration, size and resolution. Monospaced, so columns line up. */
val GeistMonoFamily = FontFamily(
    Font(
        resId = R.font.geist_mono_regular,
        weight = FontWeight.Normal,
    ),
)

private fun style(
    size: Int,
    lineHeight: Int,
    weight: FontWeight = FontWeight.Normal,
    letterSpacing: Double = 0.0,
) = TextStyle(
    fontFamily = GeistFamily,
    fontWeight = weight,
    fontSize = size.sp,
    lineHeight = lineHeight.sp,
    letterSpacing = letterSpacing.sp,
)

// Tight tracking only on large display text. Everything under 16sp keeps zero or slightly open tracking.
val Typography = Typography(
    displayLarge = style(
        size = 56,
        lineHeight = 60,
        letterSpacing = -1.5,
    ),
    displayMedium = style(
        size = 44,
        lineHeight = 50,
        letterSpacing = -1.0,
    ),
    displaySmall = style(
        size = 36,
        lineHeight = 42,
        letterSpacing = -0.5,
    ),
    headlineLarge = style(
        size = 32,
        lineHeight = 40,
        letterSpacing = -0.5,
    ),
    headlineMedium = style(
        size = 28,
        lineHeight = 36,
        letterSpacing = -0.25,
    ),
    headlineSmall = style(
        size = 24,
        lineHeight = 32,
    ),
    titleLarge = style(
        size = 22,
        lineHeight = 28,
        weight = FontWeight.Medium,
    ),
    titleMedium = style(
        size = 16,
        lineHeight = 24,
        weight = FontWeight.Medium,
    ),
    titleSmall = style(
        size = 14,
        lineHeight = 20,
        weight = FontWeight.Medium,
    ),
    bodyLarge = style(
        size = 16,
        lineHeight = 24,
    ),
    bodyMedium = style(
        size = 14,
        lineHeight = 20,
    ),
    bodySmall = style(
        size = 13,
        lineHeight = 18,
        letterSpacing = 0.1,
    ),
    labelLarge = style(
        size = 14,
        lineHeight = 20,
        weight = FontWeight.Medium,
    ),
    labelMedium = style(
        size = 12,
        lineHeight = 16,
        weight = FontWeight.Medium,
        letterSpacing = 0.1,
    ),
    labelSmall = style(
        size = 11,
        lineHeight = 16,
        weight = FontWeight.Medium,
        letterSpacing = 0.2,
    ),
)

/** Muted monospaced style for figures and meta text. */
val Typography.meta: TextStyle
    get() = labelMedium.copy(
        fontFamily = GeistMonoFamily,
        fontWeight = FontWeight.Normal,
        letterSpacing = 0.sp,
    )
