package com.hussaintt55.rickmorty.presentation.characters_list

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Divider
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.hussaintt55.rickmorty.presentation.characters_list.state.CharactersIntent
import com.hussaintt55.rickmorty.presentation.characters_list.state.CharactersUiState
import com.hussaintt55.rickmorty.ui.theme.RickMortyTheme

@Composable
fun CharactersScreen(
    navController: NavController,
    charactersViewModel: CharactersViewModel = hiltViewModel()
) {
    val state by charactersViewModel.state.collectAsStateWithLifecycle()

    when (val s = state) {
        is CharactersUiState.Loading -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        is CharactersUiState.Error -> {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Error: ${s.message}")
                Button(onClick = { charactersViewModel.onIntent(CharactersIntent.Retry) }) {
                    Text("Retry")
                }
            }
        }

        is CharactersUiState.Success -> {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp)
            ) {
                // use a stable key to help Compose with list item identity
                items(items = s.characters, key = { it.id }) { character ->
                    ListItem(
                        headlineContent = { Text(character.name) },
                        leadingContent = { Text(character.gender) },
                        modifier = Modifier.clickable {
                            navController.navigate("characters_details/${character.id}")
                        }
                    )
                    Divider()
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun CharactersScreenPreview() {
    RickMortyTheme {
        CharactersScreen(navController = rememberNavController())
    }
}
