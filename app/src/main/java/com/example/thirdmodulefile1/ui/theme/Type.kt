package com.example.thirdmodulefile1.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.example.thirdmodulefile1.R

val Montserrat = FontFamily(
    Font(R.font.montserrat_regular, FontWeight.Normal),
    Font(R.font.montserrat_medium, FontWeight.Medium),
    Font(R.font.montserrat_bold, FontWeight.Bold),
)

private val baseline = Typography()

val AppTypography = Typography(
    displayLarge = baseline.displayLarge.copy(fontFamily = Montserrat),
    displayMedium = baseline.displayMedium.copy(fontFamily = Montserrat),
    displaySmall = baseline.displaySmall.copy(fontFamily = Montserrat),
    headlineLarge = baseline.headlineLarge.copy(fontFamily = Montserrat),
    headlineMedium = baseline.headlineMedium.copy(fontFamily = Montserrat),
    headlineSmall = baseline.headlineSmall.copy(fontFamily = Montserrat),
    titleLarge = baseline.titleLarge.copy(fontFamily = Montserrat),
    titleMedium = baseline.titleMedium.copy(fontFamily = Montserrat),
    titleSmall = baseline.titleSmall.copy(fontFamily = Montserrat),
    bodyLarge = baseline.bodyLarge.copy(fontFamily = Montserrat),
    bodyMedium = baseline.bodyMedium.copy(fontFamily = Montserrat),
    bodySmall = baseline.bodySmall.copy(fontFamily = Montserrat),
    labelLarge = baseline.labelLarge.copy(fontFamily = Montserrat),
    labelMedium = baseline.labelMedium.copy(fontFamily = Montserrat),
    labelSmall = baseline.labelSmall.copy(fontFamily = Montserrat),
)
