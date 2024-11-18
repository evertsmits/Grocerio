package com.egsdevelopment.grocerio.presentation.ui.composables.button

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import com.egsdevelopment.grocerio.presentation.R
import com.egsdevelopment.grocerio.presentation.ui.designsystem.theme.GrocerioTheme

@Composable
fun CircleIconButton(
    @DrawableRes icon: Int,
    enabled: Boolean,
    iconHeight: Dp,
    iconWidth: Dp,
    backgroundColor: Color,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .size(GrocerioTheme.dimensions.size_48)
            .background(
                color = if (!enabled) GrocerioTheme.colors.buttonDisabledColor else backgroundColor,
                shape = CircleShape
            )
            .clip(CircleShape)
            .clickable(
                enabled = enabled,
                onClick = onClick
            )
        ,
        contentAlignment = Alignment.Center
    ) {
        Icon(
            modifier = Modifier
                .width(iconWidth)
                .height(iconHeight),
            painter = painterResource(id = icon),
            contentDescription = null,
            tint = Color.Unspecified
        )
    }
}

@Preview
@Composable
fun CircleIconButtonPreview() {
    CircleIconButton(
        icon = R.drawable.ic_minus,
        iconHeight = GrocerioTheme.dimensions.size_8,
        iconWidth = GrocerioTheme.dimensions.size_20,
        backgroundColor = GrocerioTheme.colors.dishAmountButtonBackground,
        enabled = true,
        onClick = {}
    )
}