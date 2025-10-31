package com.turingalan.pokemon.ui.list

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

import androidx.hilt.navigation.compose.hiltViewModel
import com.turingalan.pokemon.ui.theme.PokemonTheme



@Composable
fun PokemonListScreen(
    //el onclick hay que sacarlo
    onPokemonClick: (Long) -> Unit,

    modifier: Modifier = Modifier,
    viewModel: PokemonListViewModel = hiltViewModel(),
){
    //esta observando el estado del viewModel
    val uiState by viewModel.uiState.collectAsState()

    LazyColumn (modifier = modifier){

        //acceder a la lista desde uiState
        items(
            items = uiState.list,
            key = { it.id }
        ) { pokemon ->
            //LLama a pokemonListItemCard con los datos y el evento de click(que luego ira al detalle de cada pokemon)
            PokemonListItemCard(
                id = pokemon.id,
                name = pokemon.name,
                spriteId = pokemon.spriteId,
                onPokemonClick = onPokemonClick
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun pokemonListScreenPreview() {
    PokemonTheme {
        PokemonListScreen(onPokemonClick = {})
    }
}
