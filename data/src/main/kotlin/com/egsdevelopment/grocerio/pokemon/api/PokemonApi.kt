package com.egsdevelopment.grocerio.pokemon.api

import com.egsdevelopment.grocerio.pokemon.models.PokemonResponseEntity
import retrofit2.Response
import retrofit2.http.GET

interface PokemonApi {

    @GET("pokemon")
    suspend fun fetchAllPokemon(): Response<PokemonResponseEntity?>?
}