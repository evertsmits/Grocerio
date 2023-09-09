package com.egsdevelopment.grocerio.presentation.ui.composables.text

import androidx.annotation.StringRes
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.egsdevelopment.grocerio.presentation.R
import com.egsdevelopment.grocerio.presentation.ui.designsystem.theme.GrocerioTheme

@Composable
fun TextH1(@StringRes textId: Int) {
    Text(
        text = stringResource(id = textId),
        style = GrocerioTheme.typography.h1,
        color = GrocerioTheme.colors.textRegular
    )
}