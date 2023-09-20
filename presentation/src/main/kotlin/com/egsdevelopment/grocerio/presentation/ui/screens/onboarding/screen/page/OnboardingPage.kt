package com.egsdevelopment.grocerio.presentation.ui.screens.onboarding.screen.page

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.Dp
import com.egsdevelopment.grocerio.presentation.ui.composables.button.GrocerioButton
import com.egsdevelopment.grocerio.presentation.ui.composables.info.TitleSubtitleCombined
import com.egsdevelopment.grocerio.presentation.ui.designsystem.theme.GrocerioTheme
import com.egsdevelopment.grocerio.presentation.ui.state.model.button.ButtonsDisplayModel

@Composable
fun OnboardingPage(
    @StringRes title: Int,
    @StringRes subtitle: Int,
    @StringRes iconContentDescription: Int,
    @DrawableRes icon: Int,
    iconWidth: Dp,
    buttonsDisplayModel: ButtonsDisplayModel
) {

    Column(
        modifier = Modifier
            .windowInsetsPadding(WindowInsets.safeDrawing)
            .padding(
                horizontal = GrocerioTheme.dimensions.size_32
            ),
    ) {
        Spacer(modifier = Modifier.weight(1f))
        Column(
            modifier = Modifier
                .height(GrocerioTheme.dimensions.size_110)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                modifier = Modifier
                    .width(iconWidth)
                    .height(GrocerioTheme.dimensions.size_110),
                painter = painterResource(id = icon),
                contentDescription = stringResource(id = iconContentDescription),
            )
        }
        Spacer(modifier = Modifier.weight(1f))
        TitleSubtitleCombined(
            modifier = Modifier
                .fillMaxWidth(),
            title = title,
            subtitle = subtitle
        )
        Spacer(modifier = Modifier.weight(1f))
        Column(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Bottom
        ) {
            buttonsDisplayModel.buttonList.forEachIndexed { index, buttonDisplayModel ->
                GrocerioButton(
                    model = buttonDisplayModel,
                    enabled = true
                )
                if (index != buttonsDisplayModel.buttonList.lastIndex) {
                    Spacer(modifier = Modifier.height(GrocerioTheme.dimensions.size_16))
                }
            }
        }
    }
}