package com.egsdevelopment.grocerio.presentation.ui.composables.text

import androidx.annotation.StringRes
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import com.egsdevelopment.grocerio.presentation.ui.designsystem.theme.GrocerioTheme

@Composable
fun TextRegular(
    @StringRes textId: Int,
    textStyle: TextStyle = GrocerioTheme.typography.regular
) {
    Text(
        textAlign = TextAlign.Center,
        text = stringResource(id = textId),
        style = textStyle,
        color = GrocerioTheme.colors.textRegular
    )
}

@Composable
fun TextRegular(
    text: String,
    textStyle: TextStyle = GrocerioTheme.typography.regular
) {
    Text(
        textAlign = TextAlign.Center,
        text = text,
        style = textStyle,
        color = GrocerioTheme.colors.textRegular
    )
}