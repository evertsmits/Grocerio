package com.egsdevelopment.grocerio.errors.keeper

class DishKeeperError(
    override val message: String,
) : Throwable(message)
