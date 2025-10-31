import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.turingalan.pokemon.ui.detail.PokemonDetailViewModel
import androidx.hilt.navigation.compose.hiltViewModel
import com.turingalan.pokemon.R
import com.turingalan.pokemon.ui.theme.PokemonTheme

@Composable
fun PokemonDetailScreen(
    pokemonId: Long,
    modifier: Modifier = Modifier,
    viewModel: PokemonDetailViewModel = hiltViewModel(),

) {
    val uiState by viewModel.uiState.collectAsState()

    Column (
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        uiState.artworkId?.let { artworkId ->
            Image(
                painter = painterResource(artworkId),
                contentDescription = uiState.name,
                contentScale = ContentScale.Fit,
                modifier = Modifier.fillMaxSize()
            )
        }

        if (uiState.name.isNotEmpty()) {
            Text(text = "Nombre: ${uiState.name}")
        }
    }
}

@Preview
@Composable
fun PokemonDetailScreenPreview() {
    PokemonTheme {
        // En el preview, pasamos datos estáticos para poder ver el diseño.
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(R.drawable.artwork_133), // Asegúrate de tener este recurso
                contentDescription = "Eeve",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Text(text = "Nombre: Eeve")
        }
    }
}
