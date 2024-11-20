package com.egsdevelopment.grocerio.presentation.ui.composables.info

import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.egsdevelopment.grocerio.presentation.R
import com.egsdevelopment.grocerio.presentation.ui.designsystem.theme.GrocerioTheme

@Composable
fun IconTitleSubtitleCombinedOnLight(
    @StringRes title: Int,
    @StringRes subTitle: Int
) {
    Column(
        modifier = Modifier
            .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            modifier = Modifier
                .width(GrocerioTheme.dimensions.size_150)
                .height(GrocerioTheme.dimensions.size_200),
            painter = painterResource(id = R.drawable.ic_empty_state),
            contentDescription = stringResource(id = R.string.cd_empty_state_home),
        )
        Spacer(modifier = Modifier.height(GrocerioTheme.dimensions.size_16))
        TitleSubtitleCombinedOnLight(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            title = title,
            subtitle = subTitle
        )
    }
}

@PreviewLightDark
@Composable
private fun Preview() {
    GrocerioTheme {
        Surface(
            color = GrocerioTheme.colors.background
        ) {
            IconTitleSubtitleCombinedOnLight(
                title = R.string.home_screen_empty_state_title,
                subTitle = R.string.home_screen_empty_state_description
            )
        }
    }
}