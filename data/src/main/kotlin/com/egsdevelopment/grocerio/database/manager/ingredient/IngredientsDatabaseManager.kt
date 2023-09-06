package com.egsdevelopment.grocerio.database.manager.ingredient

import android.database.sqlite.SQLiteException
import com.egsdevelopment.grocerio.database.AppDatabase
import com.egsdevelopment.grocerio.database.dao.dish.DishDao
import com.egsdevelopment.grocerio.database.dao.ingredient.IngredientDao
import com.egsdevelopment.grocerio.database.manager.dish.DishDatabaseManager
import com.egsdevelopment.grocerio.database.manager.dishwithingredients.DishWithIngredientsDatabaseManager
import com.egsdevelopment.grocerio.database.managers.DatabaseManager
import com.egsdevelopment.grocerio.database.mapper.ingredient.IngredientDBMapper
import com.egsdevelopment.grocerio.errors.InsertAllDishesError
import com.egsdevelopment.grocerio.errors.InsertAllIngredientsError
import com.egsdevelopment.grocerio.errors.SelectAllDishesError
import com.egsdevelopment.grocerio.errors.SelectAllIngredientsError
import com.egsdevelopment.grocerio.errors.SelectForIdIngredientError
import com.egsdevelopment.grocerio.helper.ExceptionMesssageFactory
import com.egsdevelopment.grocerio.ingredient.models.Ingredient
import javax.inject.Inject

/**
 * @author e.smits
 * @version 1
 * @since 01-03-2023
 */
class IngredientsDatabaseManager @Inject constructor(
    private val db: AppDatabase,
    private val ingredientDBMapper: IngredientDBMapper,
    private val exceptionMesssageFactory: ExceptionMesssageFactory,
): DatabaseManager<Ingredient> {

    private companion object {
        const val TAG = "IngredientsDatabaseManager"
    }
    override suspend fun fetchAllData(): Result<List<Ingredient>> {
        return try {
            val dbResult = db.ingredientDao().selectAll()
            ingredientDBMapper.mapDBEntityList(dbResult)
        } catch (exc: SQLiteException) {
            Result.failure(
                SelectAllIngredientsError(exceptionMesssageFactory.getSQLSelectErrorMessageForTag(TAG, exc))
            )
        }
    }

    override suspend fun fetchForId(id: Int): Result<Ingredient> {
        return try {
            val dbResult = db.ingredientDao().selectForId(id)
            ingredientDBMapper.mapDBEntity(dbResult)
        } catch (exc: SQLiteException) {
            Result.failure(
                SelectForIdIngredientError(exceptionMesssageFactory.getSQLSelectErrorMessageForTag(TAG, exc))
            )
        }
    }

    override suspend fun updateWithId(id: Int, data: Ingredient): Result<Unit> {
        //no-op
        return Result.success(Unit)
    }

    override suspend fun storeAllData(list: List<Ingredient>): Result<Unit> {
        return try {
            val mapped = ingredientDBMapper.mapDomainList(list).getOrThrow()
            Result.success(db.ingredientDao().insertAll(mapped))
        } catch (exc: SQLiteException) {
            Result.failure(
                InsertAllIngredientsError(exceptionMesssageFactory.getSQLInsertAllErrorMessageForTag(TAG, exc))
            )
        }
    }
}