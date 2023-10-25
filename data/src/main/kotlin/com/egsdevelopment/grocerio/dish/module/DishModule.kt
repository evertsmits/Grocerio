package com.egsdevelopment.grocerio.dish.module

import com.egsdevelopment.grocerio.dish.fetcher.DishesFetcher
import com.egsdevelopment.grocerio.dish.manager.DishesManager
import com.egsdevelopment.grocerio.dish.manager.DishesManagerImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class DishModule {

    @Provides
    @Singleton
    fun provideDishesManager(manager: DishesManagerImpl): DishesManager = manager
}