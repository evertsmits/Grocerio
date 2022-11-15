package com.egsdevelopment.blackhawk.pokemon.api

import com.egsdevelopment.blackhawk.pokemon.models.PokemonResponseEntity
import retrofit2.Response
import retrofit2.http.GET

interface PokemonApi {

    @GET("pokemon")
    suspend fun fetchAllPokemon(): Response<PokemonResponseEntity?>?
}