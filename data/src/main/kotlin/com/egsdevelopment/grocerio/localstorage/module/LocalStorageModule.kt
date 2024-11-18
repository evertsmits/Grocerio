package com.egsdevelopment.grocerio.localstorage.module

import com.egsdevelopment.grocerio.localstorage.repository.LocalStorageRepository
import com.egsdevelopment.grocerio.localstorage.repository.LocalStorageRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class LocalStorageModule {

    @Provides
    @Singleton
    fun provideLocalStorageRepository(
        repository: LocalStorageRepositoryImpl
    ): LocalStorageRepository = repository
}