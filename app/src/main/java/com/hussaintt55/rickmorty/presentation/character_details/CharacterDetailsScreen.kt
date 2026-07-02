package com.hussaintt55.rickmorty.presentation.character_details

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.hussaintt55.rickmorty.domain.model.Location
import com.hussaintt55.rickmorty.ui.theme.RickMortyTheme

@Composable
fun CharacterDetailsScreen(navController: NavController, characterId: Int = 0, viewModel: CharacterDetailsViewModel = hiltViewModel()) {
    val location by viewModel.location.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()

    LaunchedEffect(characterId) {
        if (characterId > 0) {
            viewModel.fetchLocation(characterId)
        }
    }

    Column(modifier = Modifier.padding(16.dp)) {
        if (isLoading) {
            CircularProgressIndicator()
            Text("Loading location...")
        } else if (error != null) {
            Text("Error: $error")
        } else {
            Text("Character Location Details")
            Text("Name: ${location.name}")
            Text("Type: ${location.type}")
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