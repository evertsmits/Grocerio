package com.egsdevelopment.grocerio.dish.usecases.lockeddishes

import com.egsdevelopment.grocerio.dish.keeper.LockedDishKeeper
import javax.inject.Inject

class OffsetPositions @Inject constructor(
    private val lockedDishKeeper: LockedDishKeeper
) {

    operator fun invoke(offset: Int) {
        lockedDishKeeper.offsetPositions(offset)
    }
}