package com.alilopez.kt_demohilt.features.pokemons.data.datasources.remote.models

import com.google.gson.annotations.SerializedName

data class PokemonListResponse(
    @SerializedName("results")
    val results: List<PokemonDto>
)