package com.egsdevelopment.grocerio.dish.module

import com.egsdevelopment.grocerio.dish.keeper.LockedDishKeeper
import com.egsdevelopment.grocerio.dish.keeper.LockedDishesKeeper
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
    fun provideLockedDishKeeper(keeper: LockedDishesKeeper): LockedDishKeeper = keeper
}