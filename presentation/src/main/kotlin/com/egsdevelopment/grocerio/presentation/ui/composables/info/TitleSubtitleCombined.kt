package com.egsdevelopment.grocerio.presentation.ui.composables.info

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import com.egsdevelopment.grocerio.presentation.R
import com.egsdevelopment.grocerio.presentation.ui.composables.text.TextH1
import com.egsdevelopment.grocerio.presentation.ui.composables.text.TextRegular
import com.egsdevelopment.grocerio.presentation.ui.designsystem.theme.GrocerioTheme

@Composable
fun TitleSubtitleCombined(
    modifier: Modifier = Modifier,
    @StringRes title: Int,
    @StringRes subtitle: Int
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        TextH1(textId = title)
        Spacer(modifier = Modifier.height(GrocerioTheme.dimensions.size_48))
        TextRegular(
            textId = subtitle,
            align = TextAlign.Center
        )
    }
}

@Preview
@Composable
private fun Preview() {
    GrocerioTheme {
        TitleSubtitleCombined(
            title = R.string.app_name,
            subtitle = R.string.subtitle
        )
    }
}