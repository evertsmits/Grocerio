package com.egsdevelopment.template.model.errors.keeper

class DishKeeperError(
    override val message: String,
) : Throwable(message)
