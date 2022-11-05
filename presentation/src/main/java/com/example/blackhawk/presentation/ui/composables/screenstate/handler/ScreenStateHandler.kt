package com.example.blackhawk.presentation.ui.composables.screenstate.handler

import androidx.compose.runtime.Composable
import com.example.blackhawk.presentation.ui.base.viewmodel.BaseViewModel
import com.example.blackhawk.presentation.ui.composables.screenstate.loading.LoadingScreen

@Composable
fun <VD: Any> ScreenStateHandler(
    screenState: BaseViewModel.ScreenState<VD>,
    content: @Composable (VD) -> Unit
) {
    when (screenState) {
        is BaseViewModel.ScreenState.Error -> TODO()
        BaseViewModel.ScreenState.Loading -> LoadingScreen()
        is BaseViewModel.ScreenState.Success -> content(screenState.viewData)
    }
}