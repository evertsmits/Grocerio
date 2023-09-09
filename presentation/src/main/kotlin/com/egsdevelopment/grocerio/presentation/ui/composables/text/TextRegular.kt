package com.egsdevelopment.grocerio.presentation.ui.composables.text

import androidx.annotation.StringRes
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import com.egsdevelopment.grocerio.presentation.R
import com.egsdevelopment.grocerio.presentation.ui.designsystem.theme.GrocerioTheme

@Composable
fun TextRegular(@StringRes textId: Int) {
    Text(
        textAlign = TextAlign.Center,
        text = stringResource(id = textId),
        style = GrocerioTheme.typography.regular,
        color = GrocerioTheme.colors.textRegular
    )
}