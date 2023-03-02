package com.egsdevelopment.grocerio.database.module

import com.egsdevelopment.grocerio.database.manager.RoomDatabaseManager
import com.egsdevelopment.grocerio.database.managers.DatabaseManager
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * @author e.smits
 * @version 1
 * @since 01-03-2023
 */
@Module
@InstallIn(SingletonComponent::class)
class RoomDatabaseModule {

    @Provides
    fun provideRoomDatabaseManager(roomDatabaseManager: RoomDatabaseManager): DatabaseManager = roomDatabaseManager
}