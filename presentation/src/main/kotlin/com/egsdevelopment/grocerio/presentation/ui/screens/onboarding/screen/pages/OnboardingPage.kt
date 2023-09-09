package com.egsdevelopment.grocerio.presentation.ui.screens.onboarding.screen.pages

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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
import com.egsdevelopment.grocerio.presentation.ui.composables.text.TextH1
import com.egsdevelopment.grocerio.presentation.ui.composables.text.TextRegular
import com.egsdevelopment.grocerio.presentation.ui.designsystem.theme.GrocerioTheme
import com.egsdevelopment.grocerio.presentation.ui.state.model.onboarding.OnboardingButtonRowDisplayModel

@Composable
fun OnboardingPage(
    @StringRes title: Int,
    @StringRes subtitle: Int,
    @StringRes iconContentDescription: Int,
    @DrawableRes icon: Int,
    iconWidth: Dp,
    iconHeight: Dp,
    onboardingButtonRowDisplayModel: OnboardingButtonRowDisplayModel
) {

    Column(
        modifier = Modifier
            .windowInsetsPadding(WindowInsets.safeDrawing)
            .padding(
                horizontal = GrocerioTheme.dimensions.size_32
            )
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                modifier = Modifier
                    .width(iconWidth)
                    .height(iconHeight),
                painter = painterResource(id = icon),
                contentDescription = stringResource(id = iconContentDescription),
            )
        }
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            TextH1(textId = title)
            Spacer(modifier = Modifier.height(GrocerioTheme.dimensions.size_48))
            TextRegular(textId = subtitle)
        }
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Bottom
        ) {
            onboardingButtonRowDisplayModel.buttonList.forEachIndexed { index, onboardingButtonDisplayModel ->
                GrocerioButton(
                    text = onboardingButtonDisplayModel.text,
                    onClick = onboardingButtonDisplayModel.onClick
                )
                if (index != onboardingButtonRowDisplayModel.buttonList.lastIndex) {
                    Spacer(modifier = Modifier.height(GrocerioTheme.dimensions.size_16))
                }
            }
        }
    }
}