package com.egsdevelopment.grocerio.presentation.ui.designsystem.typography

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import com.egsdevelopment.grocerio.presentation.R

internal val LocalTypography = staticCompositionLocalOf {  }

private val robotoMedium = FontFamily(
    Font(resId = R.font.robotomedium)
)

private val robotoBold = FontFamily(
    Font(resId = R.font.robotobold)
)

private val montserratRegular = FontFamily(
    Font(resId = R.font.montserratregular)
)

private val montserratBold = FontFamily(
    Font(resId = R.font.montserratbold)
)
