package com.egsdevelopment.grocerio.database.formatter

import javax.inject.Inject

class IntToBooleanFormatter @Inject constructor() {

    fun convertIntToBoolean(input: Int?): Boolean {
        return when (input) {
            0 -> false
            1 -> true
            else -> false
        }
    }

    fun convertBooleanToInt(input: Boolean): Int {
        return when (input) {
            false -> 0
            true -> 1
        }
    }
}