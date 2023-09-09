package com.egsdevelopment.grocerio.presentation.ui.composables.circleindicator

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.egsdevelopment.grocerio.presentation.ui.designsystem.theme.GrocerioTheme

/**
 * Circle indicator for showing progress in for example onboarding flows
 * please note that the index count starts from 1 since a pager always returns 1 as the first page
 */
@Composable
fun CircleIndicator(
    modifier: Modifier = Modifier,
    amountOfIndicators: Int,
    chosenIndicatorIndex: Int
) {
    Row(
        modifier =modifier
    ) {
        for (i in 0..<amountOfIndicators) {
            val background by animateColorAsState(
                targetValue = if (i == chosenIndicatorIndex) GrocerioTheme.colors.onboardingDotSelected else GrocerioTheme.colors.onboardingDotUnselected,
                animationSpec = tween(350, easing = LinearOutSlowInEasing),
                label = "circleindicator_background_color_animation"
            )
            Box(
                modifier = Modifier
                    .size(GrocerioTheme.dimensions.size_16)
                    .background(
                        color = background,
                        shape = CircleShape
                    )
            )
            if (i != amountOfIndicators - 1) {
                Spacer(modifier = Modifier.width(GrocerioTheme.dimensions.size_8))
            }
        }
    }
}

@Preview
@Composable
fun Preview() {
    CircleIndicator(amountOfIndicators = 3, chosenIndicatorIndex = 1)
}