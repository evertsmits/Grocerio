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
        const val TAG = "DishesKeeper"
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

    private fun updateCurrentDishes(list: List<DishEntry>) {
        currentDishes.clear()
        currentDishes.addAll(list)
    }

    // nu heb je 4 verse dishes maar nu moeten ze in een lijst van max 4 komen rekening houdend met locked items
    /**
     * stel je heb t volgende (pre requirement is dat je niet minder mag genereren dan de som van locked + 1
     *
     * dish 1
     * dish 2
     * dish 3 locked
     * dish 4
     * dish 5 locked
     * dish 6 locked
     * dish 7
     * dish 8 locked
     *
     * en je wil nu 6 dishes
     *
     *
     * dish 1
     * dish 2
     * dish 3
     * dish 4
     * dish 5
     * dish 6
     *
     * dish 8 locked
     *
     * dish 1
     * dish 2
     * dish 3
     * dish 4
     * dish 5
     * dish 8 locked
     *
     * dish 1
     * dish 2
     * dish 3 locked
     * dish 4
     * dish 5 locked
     * dish 8 locked
     *
     * if check of currentdishes < options.amountOfDishes
     *      split index bepalen door options.amountOfDishes -1
     *      offset bepalen door check of er een locked item zit op split index (als het zo is is offset van plaatsing van locked items -1 (geld alleen voor items onder de split index)
     *      subset van dishes boven de options.amountOfDishes die locked zijn pakken
     *      vul de subset in de nieuwe lijst
     *      vul de nieuwe lijst met nieuwe dishes tot aan pickeddishes size - subset size
     *      vervang op basis van index de locked dishes
     *      we pakken alle locked dishes
     *      die zetten we vervolgens achteraan in de lijst
     *      we pakken een pickeddish om de overige plekken mee te vullen
     * else
     *      we maken een lijst met options.amountOfDishes aantal dishes
     *      dan vullen we voor elke non locked een nieuw item in uit pickeddishes
     */

    override fun generateDishes(options: DishesGenerateOptions) {
        val filteredDishList = dbDishes
            .asSequence()
            .shuffled()
            .filter { dishWithIngredients ->
                if (currentDishes.size > 0) {
                    currentDishes.firstOrNull { it.dishId == dishWithIngredients.dish.id } == null
                } else true
            }
            .take(options.amountOfDishes)
            .toList()
        val filteredDishEntryList = dishEntryMapper.mapDomainList(filteredDishList)

        val newDishEntryList = mutableListOf<DishEntry>()
        return if (currentDishes.size == 0) {
            updateCurrentDishes(filteredDishEntryList)
        } else if (options.amountOfDishes < currentDishes.size) {
            val splitIndex = options.amountOfDishes - 1
            val upperSplitLockedDishEntries = currentDishes.filterIndexed { index, dishEntry -> index >= splitIndex && dishEntry.isLocked }
            newDishEntryList.addAll(upperSplitLockedDishEntries)
            repeat(options.amountOfDishes - upperSplitLockedDishEntries.size) { index ->
                if (!currentDishes[index].isLocked) {
                    newDishEntryList.add(index, filteredDishEntryList[index])
                } else {
                    newDishEntryList.add(index, currentDishes[index])
                }
            }
            updateCurrentDishes(newDishEntryList)
        } else if (options.amountOfDishes > currentDishes.size) {
            repeat(options.amountOfDishes - (options.amountOfDishes - currentDishes.size)) { index ->
                if (currentDishes[index].isLocked) {
                    newDishEntryList.add(currentDishes[index])
                } else {
                    newDishEntryList.add(filteredDishEntryList[index])
                }
            }
            filteredDishEntryList.subList(options.amountOfDishes - (options.amountOfDishes - (currentDishes.size - 1)), filteredDishList.lastIndex).forEach {
                newDishEntryList.add(it)
            }
            updateCurrentDishes(newDishEntryList)
        } else {
            repeat(options.amountOfDishes) { index ->
                if (currentDishes[index].isLocked) {
                    newDishEntryList.add(currentDishes[index])
                } else {
                    newDishEntryList.add(filteredDishEntryList[index])
                }
            }
            updateCurrentDishes(newDishEntryList)
        }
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
        val matchedDish = currentDishes.find { it.dishId == dishId } ?: return Result.failure(DishKeeperError(MATCH_DISH_ERROR))
        return Result.success(matchedDish)
    }

    private fun getDishEntryIndex(dishEntry: DishEntry): Result<Int> {
        val index = currentDishes.indexOf(dishEntry)
        if (index == -1) return Result.failure(DishKeeperError(INDEX_OF_DISH_ERROR))
        return Result.success(index)
    }
}