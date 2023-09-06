package com.egsdevelopment.grocerio.presentation.ui.designsystem.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import com.egsdevelopment.grocerio.presentation.ui.designsystem.color.LocalColors
import com.egsdevelopment.grocerio.presentation.ui.designsystem.color.grocerioDarkColors
import com.egsdevelopment.grocerio.presentation.ui.designsystem.color.grocerioLightColors
import com.egsdevelopment.grocerio.presentation.ui.designsystem.color.model.ColorsDefinition
import com.egsdevelopment.grocerio.presentation.ui.designsystem.dimension.Dimension
import com.egsdevelopment.grocerio.presentation.ui.designsystem.dimension.LocalDimension
import com.egsdevelopment.grocerio.presentation.ui.designsystem.typography.LocalTypography
import com.egsdevelopment.grocerio.presentation.ui.designsystem.typography.grocerioTypography
import com.egsdevelopment.grocerio.presentation.ui.designsystem.typography.model.TypographyDefinition

@Composable
fun GrocerioTheme(
    content: @Composable () -> Unit
) {

    val colors = if (isSystemInDarkTheme()) grocerioDarkColors else grocerioLightColors
    CompositionLocalProvider(
        LocalColors provides colors,
        LocalTypography provides grocerioTypography
    ) {
        content()
    }
}

object GrocerioTheme {
    val colors: ColorsDefinition
        @Composable
        @ReadOnlyComposable
        get() = LocalColors.current

    val typography: TypographyDefinition
        @Composable
        @ReadOnlyComposable
        get() = LocalTypography.current

    val dimensions: Dimension
        @Composable
        @ReadOnlyComposable
        get() = LocalDimension.current
}