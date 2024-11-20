package com.egsdevelopment.grocerio.dish.manager

import com.egsdevelopment.grocerio.dish.fetcher.DishesFetcher
import com.egsdevelopment.grocerio.dish.mapper.DishEntryMapper
import com.egsdevelopment.grocerio.dish.models.DishEntry
import com.egsdevelopment.grocerio.dish.models.DishesGenerateOptions
import com.egsdevelopment.grocerio.dishwithingredients.models.DishWithIngredients
import com.egsdevelopment.grocerio.errors.keeper.DishKeeperError
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import timber.log.Timber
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

    private val _changeSelectedStateDish = MutableSharedFlow<Unit>()
    val changeSelectedStateDish: SharedFlow<Unit> = _changeSelectedStateDish.asSharedFlow()

    private val _currentDishes = MutableStateFlow<List<DishEntry>>(emptyList())
    val currentDishes: StateFlow<List<DishEntry>> = _currentDishes.asStateFlow()

    override suspend fun fetchDishesFromDB(): Result<Unit> = runCatching {
        dbDishes.clear()
        dbDishes.addAll(dishesFetcher.fetchDBData().getOrThrow())
        updateCurrentDishes(emptyList())
    }

    override suspend fun onUpdatedDish() {
        fetchDishesFromDB()
        _changeSelectedStateDish.emit(Unit)
    }

    override fun setLockedStateDishEntry(dishId: Int, lockedState: Boolean): Result<Unit> {
        val dishEntry = getDishEntryForId(dishId).getOrThrow()
        val lockedDishEntry = setLockedStateForDishEntry(dishEntry, lockedState = lockedState)
        val index = getDishEntryIndex(dishEntry).getOrThrow()
        removeDishEntry(dishId)
        addDishEntryAtIndex(index, lockedDishEntry)
        return Result.success(Unit)
    }

    override fun observeCurrentDishes(): Flow<List<DishWithIngredients>> {
        return currentDishes.map { dishes ->
            dishes.mapNotNull { currentDishEntry ->
                val matchedDBDish = dbDishes.firstOrNull { dbDish ->
                    dbDish.dish.id == currentDishEntry.dishId
                }
                matchedDBDish?.let {
                    it.copy(dish = it.dish.copy(isLocked = currentDishEntry.isLocked))
                }
            }
        }
    }

    override fun observeChangeSelectedStateDish(): Flow<Unit> {
        return changeSelectedStateDish
    }

    override fun getCurrentDishes(): List<DishWithIngredients> {
        return _currentDishes.value.mapNotNull { currentDishEntry ->
            val matchedDBDish = dbDishes.firstOrNull { dbDish ->
                dbDish.dish.id == currentDishEntry.dishId
            }
            matchedDBDish?.let {
                it.copy(dish = it.dish.copy(isLocked = currentDishEntry.isLocked))
            }
        }
    }

    override fun generateDishes(options: DishesGenerateOptions) {
        val filteredDishList = filterDbDishesBasedOnOptions(options)
        val filteredDishEntryList = dishEntryMapper.mapDomainList(filteredDishList)
        return if (_currentDishes.value.isEmpty()) {
            generateDishesHandleCurrentListEmpty(
                filteredDishEntryList = filteredDishEntryList
            )
        } else if (options.amountOfDishes < _currentDishes.value.size) {
            generateDishesHandleCurrentListLarger(
                chosenAmount = options.amountOfDishes,
                filteredDishEntryList = filteredDishEntryList
            )
        } else if (options.amountOfDishes > _currentDishes.value.size) {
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

    override fun getSelectedDishCount(): Int {
        return dbDishes.count { it.dish.isSelected }
    }

    private fun updateCurrentDishes(dishes: List<DishEntry>) {
        _currentDishes.value = dishes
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
            _currentDishes.value.filterIndexed { index, dishEntry -> index >= splitIndex && dishEntry.isLocked }
        newDishEntryList.addAll(upperSplitLockedDishEntries)
        repeat(chosenAmount - upperSplitLockedDishEntries.size) { index ->
            if (_currentDishes.value[index].isLocked) {
                newDishEntryList.add(index, _currentDishes.value[index])
            } else {
                newDishEntryList.add(index, filteredDishEntryList[index])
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
        repeat(chosenAmount - (chosenAmount - _currentDishes.value.size)) { index ->
            if (_currentDishes.value[index].isLocked) {
                newDishEntryList.add(_currentDishes.value[index])
            } else {
                newDishEntryList.add(filteredDishEntryList[index])
            }
        }
        filteredDishEntryList.subList(
            chosenAmount - (chosenAmount - (_currentDishes.value.size - 1)),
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
            if (_currentDishes.value[index].isLocked) {
                newDishEntryList.add(_currentDishes.value[index])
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
                dishWithIngredients.dish.isSelected &&
                        _currentDishes.value.find { it.dishId == dishWithIngredients.dish.id}?.isLocked != true
            }
            .distinct()
            .take(options.amountOfDishes)
            .toMutableList()
            .also { list ->
                if (list.size != options.amountOfDishes) {
                    do {
                        val potentialFillerDish: DishWithIngredients = dbDishes.random()
                        if (!list.contains(potentialFillerDish)) {
                            list.add(potentialFillerDish)
                        }
                    } while (list.size != options.amountOfDishes)
                }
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
        val mutableDishes = _currentDishes.value.toMutableList()
        mutableDishes.removeAt(index)
        _currentDishes.value = mutableDishes
    }

    private fun addDishEntryAtIndex(index: Int, dishEntry: DishEntry) {
        val mutableDishes = _currentDishes.value.toMutableList()
        mutableDishes.add(index, dishEntry)
        _currentDishes.value = mutableDishes
    }

    private fun getDishEntryForId(dishId: Int): Result<DishEntry> {
        val matchedDish =
            _currentDishes.value.find { it.dishId == dishId } ?: return Result.failure(DishKeeperError(MATCH_DISH_ERROR))
        return Result.success(matchedDish)
    }

    private fun getDishEntryIndex(dishEntry: DishEntry): Result<Int> {
        val index = _currentDishes.value.indexOf(dishEntry)
        if (index == -1) return Result.failure(DishKeeperError(INDEX_OF_DISH_ERROR))
        return Result.success(index)
    }
}