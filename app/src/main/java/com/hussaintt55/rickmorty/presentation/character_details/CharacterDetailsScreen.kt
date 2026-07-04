package com.hussaintt55.rickmorty.presentation.character_details

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.hussaintt55.rickmorty.presentation.character_details.state.CharacterDetailsIntent
import com.hussaintt55.rickmorty.presentation.character_details.state.CharacterDetailsUiState
import com.hussaintt55.rickmorty.presentation.components.CharacterImage
import com.hussaintt55.rickmorty.ui.theme.RickMortyTheme

@Composable
fun CharacterDetailsScreen(navController: NavController, characterId: Int = 0, viewModel: CharacterDetailsViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(characterId) {
        viewModel.onIntent(CharacterDetailsIntent.Load(characterId))
    }

    Column(modifier = Modifier.padding(16.dp)) {
        when (val currentState = state) {
            is CharacterDetailsUiState.Loading -> {
                CircularProgressIndicator()
                Text("Loading details...")
            }

            is CharacterDetailsUiState.Error -> {
                Text("Error: ${currentState.message}")
                Button(onClick = { viewModel.onIntent(CharacterDetailsIntent.Retry(characterId)) }) {
                    Text("Retry")
                }
            }

            is CharacterDetailsUiState.Success -> {
                val character = currentState.characterDetails
                val location = character.current_location
                CharacterImage(
                    url = character.image,
                    contentDescription = character.name,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp)
                        .clip(RoundedCornerShape(16.dp))
                )
                Spacer(Modifier.height(16.dp))
                Text("Name: ${character.name}")
                Text("Status: ${character.status}")
                Text("Species: ${character.species}")
                Text("Location: ${location.name}")
                Text("Location Type: ${location.type}")
            }
        }

        Button(onClick = { navController.popBackStack() }) {
            Text("Back")
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun CharacterDetailsScreenPreview() {
    RickMortyTheme {
        CharacterDetailsScreen(navController = rememberNavController())
    }
}
