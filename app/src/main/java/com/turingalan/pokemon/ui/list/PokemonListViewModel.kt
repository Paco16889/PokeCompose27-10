package com.turingalan.pokemon.ui.list

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.turingalan.pokemon.data.model.Pokemon
import com.turingalan.pokemon.data.repository.PokemonRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject




@HiltViewModel
class PokemonListViewModel @Inject constructor(

    private val repository: PokemonRepository

): ViewModel() {
    private val _uiState: MutableStateFlow<ListUiState> =
        MutableStateFlow(ListUiState())

    val uiState: StateFlow<ListUiState>
        get() = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            val allPokemon = repository.readAll()
            val listUiState = allPokemon.asListUiState()

            _uiState.value = listUiState
        }

    }




}
data class ListItemUiState(
    val id: Long,
    val name: String,
    val spriteId: Int,
)

data class ListUiState(
    val list: List<ListItemUiState> = listOf()
)