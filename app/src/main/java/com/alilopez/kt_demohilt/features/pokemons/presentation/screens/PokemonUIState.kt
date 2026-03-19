package com.alilopez.kt_demohilt.features.pokemons.presentation.screens

import com.alilopez.kt_demohilt.features.pokemons.domain.entities.Pokemon

data class PokemonUIState (
    val isLoading: Boolean = false,
    val pokemons: List<Pokemon> = emptyList(),
    val error: String? = null,
    val isRefreshing: Boolean = false
)