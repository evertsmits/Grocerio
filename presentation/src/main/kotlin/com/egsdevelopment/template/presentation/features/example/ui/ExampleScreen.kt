package com.egsdevelopment.template.presentation.features.example.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.egsdevelopment.template.presentation.R
import com.egsdevelopment.template.presentation.designsystem.theme.TemplateTheme

@Composable
fun ExampleScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            color = TemplateTheme.colors.textRegular,
            text = stringResource(R.string.example_text)
        )
    }
}