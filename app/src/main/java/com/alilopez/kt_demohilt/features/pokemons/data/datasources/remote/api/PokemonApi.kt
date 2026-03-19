package com.alilopez.kt_demohilt.features.pokemons.data.datasources.remote.api

import com.alilopez.kt_demohilt.features.pokemons.data.datasources.remote.models.PokemonListResponse
import retrofit2.http.GET

interface PokemonApi {
    @GET("pokemon")
    suspend fun getPokemons(): PokemonListResponse
}