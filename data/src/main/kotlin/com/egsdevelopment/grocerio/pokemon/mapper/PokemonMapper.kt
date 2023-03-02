package com.egsdevelopment.grocerio.pokemon.mapper

import com.egsdevelopment.grocerio.pokemon.models.Pokemon
import com.egsdevelopment.grocerio.pokemon.models.PokemonEntity
import com.egsdevelopment.grocerio.pokemon.models.PokemonResponseEntity
import javax.inject.Inject

class PokemonMapper @Inject constructor() {

    fun mapResponse(entity: PokemonResponseEntity?): Result<List<Pokemon>> = runCatching {
        entity!!.results!!.mapNotNull { pokemonEntity ->
            mapItem(pokemonEntity).getOrNull()
        }
    }

    private fun mapItem(pokemonEntity: PokemonEntity?): Result<Pokemon> = runCatching {
        with(pokemonEntity!!) {
            Pokemon(
                name = name!!
            )
        }
    }
}