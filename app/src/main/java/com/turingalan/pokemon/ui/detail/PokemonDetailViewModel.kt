
package com.turingalan.pokemon.ui.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.turingalan.pokemon.data.repository.PokemonRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject


data class DetailUiState(
    val name: String = "",
    val artworkId: Int? = null,
)

@HiltViewModel
class PokemonDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val pokemonRepository: PokemonRepository
):ViewModel() {
    private val _uiState: MutableStateFlow<DetailUiState> = MutableStateFlow(DetailUiState())
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()

    init{
        val pokemonId: Long? = savedStateHandle["pokemonId"]

        pokemonId?.let { id ->
            val pokemon = pokemonRepository.readOne(id)

            pokemon?.let {
                _uiState.value = DetailUiState(
                    name = it.name,
                    artworkId = it.artworkId
                )
            }
        }
    }
}