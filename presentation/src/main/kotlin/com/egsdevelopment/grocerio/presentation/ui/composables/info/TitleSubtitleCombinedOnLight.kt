package com.egsdevelopment.grocerio.presentation.ui.composables.info

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.egsdevelopment.grocerio.presentation.R
import com.egsdevelopment.grocerio.presentation.ui.composables.text.TextH1OnLight
import com.egsdevelopment.grocerio.presentation.ui.composables.text.TextRegularOnLight
import com.egsdevelopment.grocerio.presentation.ui.designsystem.theme.GrocerioTheme

@Composable
fun TitleSubtitleCombinedOnLight(
    modifier: Modifier = Modifier,
    horizontalAlignment: Alignment.Horizontal,
    verticalArrangement: Arrangement.Vertical,
    @StringRes title: Int,
    @StringRes subtitle: Int
) {
    Column(
        modifier = modifier,
        horizontalAlignment = horizontalAlignment,
        verticalArrangement = verticalArrangement
    ) {
        TextH1OnLight(textId = title)
        Spacer(modifier = Modifier.height(GrocerioTheme.dimensions.size_48))
        TextRegularOnLight(textId = subtitle)
    }
}

@Preview(
    showBackground = true
)
@Composable
private fun Preview() {
    GrocerioTheme {
        TitleSubtitleCombinedOnLight(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top,
            title = R.string.app_name,
            subtitle = R.string.subtitle
        )
    }
}