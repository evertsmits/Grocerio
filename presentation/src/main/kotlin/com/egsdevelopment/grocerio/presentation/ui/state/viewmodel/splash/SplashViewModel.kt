package com.egsdevelopment.grocerio.presentation.ui.state.viewmodel.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.egsdevelopment.grocerio.localstorage.usecase.GetHasCompletedOnboarding
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val getHasCompletedOnboarding: GetHasCompletedOnboarding
) : ViewModel() {

    private val _hasCompletedOnboardingState: MutableStateFlow<Boolean?> = MutableStateFlow(null)
    val hasCompletedOnboardingState: StateFlow<Boolean?> =
        _hasCompletedOnboardingState.asStateFlow()

    init {
        getHasCompletedOnboardingState()
    }

    private fun getHasCompletedOnboardingState() {
        viewModelScope.launch {
            getHasCompletedOnboarding().first {
                _hasCompletedOnboardingState.value = it
                true
            }
        }
    }
}