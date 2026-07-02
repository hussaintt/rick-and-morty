package com.hussaintt55.rickmorty.presentation.characters_list

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Divider
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.hussaintt55.rickmorty.ui.theme.RickMortyTheme

@Composable
fun CharactersScreen(navController: NavController, charactersViewModel: CharactersViewModel = hiltViewModel()) {
    val characters by charactersViewModel.characters.collectAsState(initial = emptyList())

    Column() {
        Text("Welcome to basic characters List Screen")
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp)
        ) {
            // use a stable key to help Compose with list item identity
            items(items = characters, key = { it.id }) { character ->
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

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun CharactersScreenPreview() {
    RickMortyTheme {
        CharactersScreen(navController = rememberNavController())
    }
}
