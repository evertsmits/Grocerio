package com.egsdevelopment.grocerio.localstorage.usecase

import com.egsdevelopment.grocerio.localstorage.repository.LocalStorageRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetHasCompletedOnboarding
    @Inject
    constructor(
        private val repository: LocalStorageRepository,
    ) {
        suspend operator fun invoke(): Flow<Boolean> {
            return repository.getHasCompletedOnboarding()
        }
    }
