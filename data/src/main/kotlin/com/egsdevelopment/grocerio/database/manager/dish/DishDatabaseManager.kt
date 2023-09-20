package com.egsdevelopment.grocerio.database.manager.dish

import android.database.sqlite.SQLiteException
import com.egsdevelopment.grocerio.database.AppDatabase
import com.egsdevelopment.grocerio.database.managers.DatabaseManager
import com.egsdevelopment.grocerio.database.mapper.dish.DishDBMapper
import com.egsdevelopment.grocerio.dish.keeper.LockedDishesKeeper
import com.egsdevelopment.grocerio.dish.models.Dish
import com.egsdevelopment.grocerio.errors.InsertAllDishesError
import com.egsdevelopment.grocerio.errors.SelectAllDishesError
import com.egsdevelopment.grocerio.errors.SelectForIdDishError
import com.egsdevelopment.grocerio.errors.UpdateForIdDishError
import com.egsdevelopment.grocerio.helper.ExceptionMesssageFactory
import javax.inject.Inject

class DishDatabaseManager @Inject constructor(
    private val db: AppDatabase,
    private val dishDBMapper: DishDBMapper,
    private val exceptionMesssageFactory: ExceptionMesssageFactory,
) : DatabaseManager<Dish> {

    private companion object {
        const val TAG = "DishDatabaseManager"
    }

    override suspend fun fetchAllData(): Result<List<Dish>> {
        return try {
            val dbResult = db.dishDao().selectAll()
            dishDBMapper.mapDBEntityList(dbResult)
        } catch (exc: SQLiteException) {
            Result.failure(SelectAllDishesError(exceptionMesssageFactory.getSQLSelectErrorMessageForTag(TAG, exc)))
        }
    }

    override suspend fun fetchForId(id: Int): Result<Dish> {
        return try {
            val dbResult = db.dishDao().selectForId(id)
            dishDBMapper.mapDBEntity(dbResult)
        } catch (exc: SQLiteException) {
            Result.failure(
                SelectForIdDishError(exceptionMesssageFactory.getSQLSelectErrorMessageForTag(TAG, exc))
            )
        }
    }

    override suspend fun updateWithId(id: Int, data: Dish): Result<Unit> {
        return try {
            val dbEntity = dishDBMapper.mapDomain(data).getOrThrow()
            Result.success(db.dishDao().update(dbEntity))
        } catch (exc: SQLiteException) {
            Result.failure(
                UpdateForIdDishError(exceptionMesssageFactory.getSQLUpdateErrorMessageForTag(TAG, exc))
            )
        }
    }

    override suspend fun storeAllData(list: List<Dish>): Result<Unit> {
        return try {
            val mapped = dishDBMapper.mapDomainList(list).getOrThrow()
            Result.success(db.dishDao().insertAll(mapped))
        } catch (exc: SQLiteException) {
            Result.failure(InsertAllDishesError(exceptionMesssageFactory.getSQLInsertAllErrorMessageForTag(TAG, exc)))
        }
    }
}