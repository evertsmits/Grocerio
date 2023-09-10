package com.egsdevelopment.grocerio.presentation.ui.designsystem.typography

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.egsdevelopment.grocerio.presentation.R
import com.egsdevelopment.grocerio.presentation.ui.designsystem.typography.model.TypographyDefinition

internal val LocalTypography = staticCompositionLocalOf { grocerioTypography }

private val robotoRegular = FontFamily(
    Font(resId = R.font.robotoregular)
)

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

private val dosisRegular = FontFamily(
    Font(resId = R.font.dosisregular)
)

private val dosisBold = FontFamily(
    Font(resId = R.font.dosisbold)
)

internal val grocerioTypography = TypographyDefinition(
    bigRoboto = TextStyle(
        fontFamily = robotoRegular,
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold,
    ),
    h1 = TextStyle(
        fontFamily = robotoBold,
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold,
    ),
    h2 = TextStyle(
        fontFamily = dosisBold,
        fontSize = 16.sp,
        fontWeight = FontWeight.Bold
    ),
    button = TextStyle(
        fontFamily = robotoMedium,
        fontSize = 16.sp,
        fontWeight = FontWeight.Medium
    ),
    buttonSmall = TextStyle(
        fontFamily = robotoMedium,
        fontSize = 12.sp,
        fontWeight = FontWeight.Medium
    ),
    chip = TextStyle(
        fontFamily = dosisRegular,
        fontSize = 16.sp,
        fontWeight = FontWeight.Normal
    ),
    montserratRegular = TextStyle(
        fontFamily = montserratRegular,
        fontSize = 16.sp,
        fontWeight = FontWeight.Normal
    ),
    dosisRegular = TextStyle(
        fontFamily = dosisRegular,
        fontSize = 16.sp,
        fontWeight = FontWeight.Normal
    ),
    dosisBold = TextStyle(
        fontFamily = dosisBold,
        fontSize = 16.sp,
        fontWeight = FontWeight.Bold
    ),
    regular = TextStyle(
        fontFamily = montserratRegular,
        fontSize = 16.sp,
        fontWeight = FontWeight.Normal
    ),
    regularBold = TextStyle(
        fontFamily = montserratBold,
        fontSize = 16.sp,
        fontWeight = FontWeight.Bold
    ),
    small = TextStyle(
        fontFamily = dosisRegular,
        fontSize = 14.sp,
        fontWeight = FontWeight.Normal
    )
)
