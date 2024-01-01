package com.egsdevelopment.grocerio.presentation.ui.composables.screens

import androidx.compose.foundation.background
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.egsdevelopment.grocerio.presentation.ui.composables.screenstate.screen.ScreenWithState
import com.egsdevelopment.grocerio.presentation.ui.designsystem.theme.GrocerioTheme
import com.egsdevelopment.grocerio.presentation.ui.state.viewmodel.manage.ManageViewModel

@Composable
fun ManageScreenContent(
    viewModel: ManageViewModel = hiltViewModel()
) {
    val state by viewModel.screenState.collectAsStateWithLifecycle()
    ScreenWithState(modifier = Modifier.background(GrocerioTheme.colors.background), state = state) {

    }
}