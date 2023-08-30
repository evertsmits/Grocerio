package com.egsdevelopment.grocerio.presentation.ui.composables.screenstate.handler

import androidx.compose.runtime.Composable
import com.egsdevelopment.grocerio.presentation.ui.state.viewmodel.base.BaseViewModel
import com.egsdevelopment.grocerio.presentation.ui.composables.screenstate.error.ErrorScreen
import com.egsdevelopment.grocerio.presentation.ui.composables.screenstate.loading.LoadingScreen

@Composable
fun <VD: Any> ScreenStateHandler(
    screenState: BaseViewModel.ScreenState<VD>,
    content: @Composable (VD) -> Unit
) {
    when (screenState) {
        is BaseViewModel.ScreenState.Error -> ErrorScreen()
        BaseViewModel.ScreenState.Loading -> LoadingScreen()
        is BaseViewModel.ScreenState.Success -> content(screenState.viewData)
    }
}