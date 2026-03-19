package com.alilopez.kt_demohilt.features.pokemons.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alilopez.kt_demohilt.features.pokemons.domain.usescases.GetPokemonsUseCase
import com.alilopez.kt_demohilt.features.pokemons.presentation.screens.PokemonUIState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PokemonViewModel @Inject constructor(
    private val getPokemonsUseCase: GetPokemonsUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(PokemonUIState())
    val uiState: StateFlow<PokemonUIState> = _uiState.asStateFlow()

    init {
        getPokemons()
    }

    fun getPokemons() {
        viewModelScope.launch {
            _uiState.value = PokemonUIState(isLoading = true)
            getPokemonsUseCase()
                .onSuccess {
                    _uiState.value = PokemonUIState(pokemons = it)
                }
                .onFailure {
                    _uiState.value = PokemonUIState(error = it.message)
                }
        }
    }
}