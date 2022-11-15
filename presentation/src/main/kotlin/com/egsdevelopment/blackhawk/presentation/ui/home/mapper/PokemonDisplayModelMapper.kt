package com.egsdevelopment.blackhawk.presentation.ui.home.mapper

import com.egsdevelopment.blackhawk.pokemon.models.Pokemon
import com.egsdevelopment.blackhawk.presentation.ui.home.model.PokemonDisplayModel
import javax.inject.Inject

class PokemonDisplayModelMapper @Inject constructor() {

    fun map(domain: List<Pokemon>): List<PokemonDisplayModel> {
        return domain.map { pokemon ->
            PokemonDisplayModel(
                name = pokemon.name
            )
        }
    }
}