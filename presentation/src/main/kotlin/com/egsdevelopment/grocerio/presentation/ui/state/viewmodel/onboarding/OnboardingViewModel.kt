package com.egsdevelopment.grocerio.presentation.ui.state.viewmodel.onboarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.egsdevelopment.grocerio.localstorage.usecase.SaveHasCompletedOnboarding
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OnboardingViewModel @Inject constructor(
    private val saveHasCompletedOnboarding: SaveHasCompletedOnboarding
) : ViewModel() {

    fun completed() {
        viewModelScope.launch {
            saveHasCompletedOnboarding(true)
        }
    }
}