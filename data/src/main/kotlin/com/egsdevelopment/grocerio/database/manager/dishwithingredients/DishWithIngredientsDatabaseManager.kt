package com.egsdevelopment.grocerio.database.manager.dishwithingredients

import android.database.sqlite.SQLiteException
import com.egsdevelopment.grocerio.database.AppDatabase
import com.egsdevelopment.grocerio.database.dao.dishingredient.DishIngredientDao
import com.egsdevelopment.grocerio.database.manager.dish.DishDatabaseManager
import com.egsdevelopment.grocerio.database.managers.DatabaseManager
import com.egsdevelopment.grocerio.database.mapper.dishwithingredients.DishWithIngredientsMapper
import com.egsdevelopment.grocerio.dishwithingredients.models.DishWithIngredients
import com.egsdevelopment.grocerio.errors.InsertAllDishesError
import com.egsdevelopment.grocerio.errors.InsertAllDishesWithIngredientsError
import com.egsdevelopment.grocerio.errors.SelectAllDishesError
import com.egsdevelopment.grocerio.errors.SelectAllDishesWithIngredientsError
import com.egsdevelopment.grocerio.errors.SelectForIdDishWithIngredientsError
import com.egsdevelopment.grocerio.helper.ExceptionMesssageFactory
import javax.inject.Inject

class DishWithIngredientsDatabaseManager @Inject constructor(
    private val db: AppDatabase,
    private val dishWithIngredientsMapper: DishWithIngredientsMapper,
    private val exceptionMesssageFactory: ExceptionMesssageFactory,
) : DatabaseManager<DishWithIngredients> {

    private companion object {
        const val TAG = "DishWithIngredientsDatabaseManager"
    }
    override suspend fun fetchAllData(): Result<List<DishWithIngredients>> {
        return try {
            val dbResult = db.dishIngredientDao().getDishesWithIngredients()
            dishWithIngredientsMapper.mapDBEntityList(dbResult)
        } catch (exc: SQLiteException) {
            Result.failure(
                SelectAllDishesWithIngredientsError(exceptionMesssageFactory.getSQLSelectErrorMessageForTag(TAG, exc))
            )
        }
    }

    override suspend fun fetchForId(id: Int): Result<DishWithIngredients> {
        return try {
            val dbResult = db.dishIngredientDao().getDishWithIngredientsForDishId(id)
            dishWithIngredientsMapper.mapDBEntity(dbResult)
        } catch (exc: SQLiteException) {
            Result.failure(
                SelectForIdDishWithIngredientsError(exceptionMesssageFactory.getSQLSelectErrorMessageForTag(TAG, exc))
            )
        }
    }

    override suspend fun updateWithId(id: Int, data: DishWithIngredients): Result<Unit> {
        //no-op
        return Result.success(Unit)
    }

    override suspend fun storeAllData(list: List<DishWithIngredients>): Result<Unit> {
        //no-op
        return Result.success(Unit)
    }
}