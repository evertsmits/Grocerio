package com.egsdevelopment.grocerio.presentation.ui.home.mapper

import com.egsdevelopment.grocerio.pokemon.models.Pokemon
import com.egsdevelopment.grocerio.presentation.ui.home.model.PokemonDisplayModel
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