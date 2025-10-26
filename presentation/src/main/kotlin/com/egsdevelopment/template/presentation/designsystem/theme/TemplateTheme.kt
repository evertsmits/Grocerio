package com.egsdevelopment.template.presentation.designsystem.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import com.egsdevelopment.template.presentation.designsystem.color.LocalColors
import com.egsdevelopment.template.presentation.designsystem.color.model.ColorsDefinition
import com.egsdevelopment.template.presentation.designsystem.color.templateDarkColors
import com.egsdevelopment.template.presentation.designsystem.color.templateLightColors
import com.egsdevelopment.template.presentation.designsystem.dimension.Dimension
import com.egsdevelopment.template.presentation.designsystem.dimension.LocalDimension
import com.egsdevelopment.template.presentation.designsystem.typography.LocalTypography
import com.egsdevelopment.template.presentation.designsystem.typography.model.TypographyDefinition
import com.egsdevelopment.template.presentation.designsystem.typography.templateTypography

@Composable
fun TemplateTheme(
    content: @Composable () -> Unit
) {

    val colors = if (isSystemInDarkTheme()) templateDarkColors else templateLightColors
    CompositionLocalProvider(
        LocalColors provides colors,
        LocalTypography provides templateTypography
    ) {
        content()
    }
}

object TemplateTheme {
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