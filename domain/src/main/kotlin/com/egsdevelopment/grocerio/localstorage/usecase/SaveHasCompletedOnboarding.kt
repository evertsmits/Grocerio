package com.egsdevelopment.grocerio.localstorage.usecase

import com.egsdevelopment.grocerio.localstorage.repository.LocalStorageRepository
import javax.inject.Inject

class SaveHasCompletedOnboarding
    @Inject
    constructor(
        private val repository: LocalStorageRepository,
    ) {
        suspend operator fun invoke(hasCompletedOnboarding: Boolean) {
            repository.saveHasCompletedOnboarding(hasCompletedOnboarding)
        }
    }
