package com.egsdevelopment.grocerio.presentation.ui.composables.text

import androidx.annotation.StringRes
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import com.egsdevelopment.grocerio.presentation.ui.designsystem.theme.GrocerioTheme

@Composable
fun TextBig(
    @StringRes textId: Int,
    textStyle: TextStyle = GrocerioTheme.typography.bigRoboto.copy(fontSize = 18.sp)
) {
    Text(
        textAlign = TextAlign.Center,
        text = stringResource(id = textId),
        style = textStyle,
        color = GrocerioTheme.colors.textRegular
    )
}

@Composable
fun TextBig(
    text: String,
    textStyle: TextStyle = GrocerioTheme.typography.regular.copy(fontSize = 18.sp)
) {
    Text(
        textAlign = TextAlign.Center,
        text = text,
        style = textStyle,
        color = GrocerioTheme.colors.textRegular
    )
}