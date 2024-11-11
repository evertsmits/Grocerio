package com.egsdevelopment.grocerio.dish.manager

import com.egsdevelopment.grocerio.dish.fetcher.DishesFetcher
import com.egsdevelopment.grocerio.dish.mapper.DishEntryMapper
import com.egsdevelopment.grocerio.dish.models.DishEntry
import com.egsdevelopment.grocerio.dish.models.DishesGenerateOptions
import com.egsdevelopment.grocerio.dishwithingredients.models.DishWithIngredients
import com.egsdevelopment.grocerio.errors.keeper.DishKeeperError
import javax.inject.Inject

class DishesManagerImpl @Inject constructor(
    private val dishEntryMapper: DishEntryMapper,
    private val dishesFetcher: DishesFetcher
) : DishesManager {

    private companion object {
        const val TAG = "DishesManagerImpl"
        const val MATCH_DISH_ERROR = "$TAG: Could not match a dish with dishid in current dishes list"
        const val INDEX_OF_DISH_ERROR = "$TAG: Could not find index for the given dishentry"
    }

    private val dbDishes: MutableList<DishWithIngredients> = mutableListOf()
    private val currentDishes: MutableList<DishEntry> = mutableListOf()

    override suspend fun fetchDishesFromDB(): Result<Unit> = runCatching {
        dbDishes.clear()
        dbDishes.addAll(dishesFetcher.fetchDBData().getOrThrow())
    }

    override fun setLockedStateDishEntry(dishId: Int, lockedState: Boolean): Result<Unit> {
        val dishEntry = getDishEntryForId(dishId).getOrThrow()
        val lockedDishEntry = setLockedStateForDishEntry(dishEntry, lockedState = lockedState)
        val index = getDishEntryIndex(dishEntry).getOrThrow()
        removeDishEntry(dishId)
        addDishEntryAtIndex(index, lockedDishEntry)
        return Result.success(Unit)
    }

    override fun getCurrentDishes(): List<DishWithIngredients> {
        return currentDishes.mapNotNull { dishEntry ->
            val matched = dbDishes.firstOrNull { it.dish.id == dishEntry.dishId }
            matched?.let {
                it.copy(dish = it.dish.copy(isLocked = dishEntry.isLocked))
            }
        }
    }

    override fun generateDishes(options: DishesGenerateOptions) {
        val filteredDishList = filterDbDishesBasedOnOptions(options)
        val filteredDishEntryList = dishEntryMapper.mapDomainList(filteredDishList)
        return if (currentDishes.size == 0) {
            generateDishesHandleCurrentListEmpty(
                filteredDishEntryList = filteredDishEntryList
            )
        } else if (options.amountOfDishes < currentDishes.size) {
            generateDishesHandleCurrentListLarger(
                chosenAmount = options.amountOfDishes,
                filteredDishEntryList = filteredDishEntryList
            )
        } else if (options.amountOfDishes > currentDishes.size) {
            generateDishesHandleCurrentListSmaller(
                chosenAmount = options.amountOfDishes,
                filteredDishList = filteredDishList,
                filteredDishEntryList = filteredDishEntryList
            )
        } else {
            generateDishesHandleCurrentListEquals(
                chosenAmount = options.amountOfDishes,
                filteredDishEntryList = filteredDishEntryList
            )
        }
    }

    private fun updateCurrentDishes(dishes: List<DishEntry>) {
        currentDishes.clear()
        currentDishes.addAll(dishes)
    }

    private fun generateDishesHandleCurrentListEmpty(
        filteredDishEntryList: List<DishEntry>
    ) {
        updateCurrentDishes(
            dishes = filteredDishEntryList
        )
    }

    private fun generateDishesHandleCurrentListLarger(
        chosenAmount: Int,
        filteredDishEntryList: List<DishEntry>
    ) {
        val newDishEntryList = mutableListOf<DishEntry>()
        val splitIndex = chosenAmount - 1
        val upperSplitLockedDishEntries =
            currentDishes.filterIndexed { index, dishEntry -> index >= splitIndex && dishEntry.isLocked }
        newDishEntryList.addAll(upperSplitLockedDishEntries)
        repeat(chosenAmount - upperSplitLockedDishEntries.size) { index ->
            if (!currentDishes[index].isLocked) {
                newDishEntryList.add(index, filteredDishEntryList[index])
            } else {
                newDishEntryList.add(index, currentDishes[index])
            }
        }
        updateCurrentDishes(newDishEntryList)
    }

    private fun generateDishesHandleCurrentListSmaller(
        chosenAmount: Int,
        filteredDishEntryList: List<DishEntry>,
        filteredDishList: List<DishWithIngredients>
    ) {
        val newDishEntryList = mutableListOf<DishEntry>()
        repeat(chosenAmount - (chosenAmount - currentDishes.size)) { index ->
            if (currentDishes[index].isLocked) {
                newDishEntryList.add(currentDishes[index])
            } else {
                newDishEntryList.add(filteredDishEntryList[index])
            }
        }
        filteredDishEntryList.subList(
            chosenAmount - (chosenAmount - (currentDishes.size - 1)),
            filteredDishList.lastIndex
        ).forEach { dishEntry ->
            newDishEntryList.add(dishEntry)
        }
        updateCurrentDishes(newDishEntryList)
    }

    private fun generateDishesHandleCurrentListEquals(
        chosenAmount: Int,
        filteredDishEntryList: List<DishEntry>
    ) {
        val newDishEntryList = mutableListOf<DishEntry>()
        repeat(chosenAmount) { index ->
            if (currentDishes[index].isLocked) {
                newDishEntryList.add(currentDishes[index])
            } else {
                filteredDishEntryList.getOrNull(index)?.let {
                    newDishEntryList.add(it)
                }
            }
        }
        updateCurrentDishes(newDishEntryList)
    }

    private fun filterDbDishesBasedOnOptions(options: DishesGenerateOptions): List<DishWithIngredients> {
        return dbDishes
            .asSequence()
            .shuffled()
            .filter { dishWithIngredients ->
                if (currentDishes.size > 0) {
                    (currentDishes.firstOrNull { it.dishId == dishWithIngredients.dish.id } == null) &&
                        dishWithIngredients.dish.isSelected
                } else dishWithIngredients.dish.isSelected
            }
            .take(options.amountOfDishes)
            .toList()
    }

    private fun removeDishEntry(dishId: Int) = runCatching {
        val dishEntry = getDishEntryForId(dishId).getOrThrow()
        val index = getDishEntryIndex(dishEntry).getOrThrow()
        removeDishEntryAtIndex(index)
    }

    private fun setLockedStateForDishEntry(dishEntry: DishEntry, lockedState: Boolean): DishEntry {
        return dishEntry.copy(isLocked = lockedState)
    }

    private fun removeDishEntryAtIndex(index: Int) {
        currentDishes.removeAt(index)
    }

    private fun addDishEntryAtIndex(index: Int, dishEntry: DishEntry) {
        currentDishes.add(index, dishEntry)
    }

    private fun getDishEntryForId(dishId: Int): Result<DishEntry> {
        val matchedDish =
            currentDishes.find { it.dishId == dishId } ?: return Result.failure(DishKeeperError(MATCH_DISH_ERROR))
        return Result.success(matchedDish)
    }

    private fun getDishEntryIndex(dishEntry: DishEntry): Result<Int> {
        val index = currentDishes.indexOf(dishEntry)
        if (index == -1) return Result.failure(DishKeeperError(INDEX_OF_DISH_ERROR))
        return Result.success(index)
    }
}