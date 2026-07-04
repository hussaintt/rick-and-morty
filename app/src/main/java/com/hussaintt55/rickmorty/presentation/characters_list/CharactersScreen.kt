package com.hussaintt55.rickmorty.presentation.characters_list

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Divider
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.paging.compose.itemKey

@Composable
fun CharactersScreen(
    navController: NavController,
    charactersViewModel: CharactersViewModel = hiltViewModel()
) {
    val characters = charactersViewModel.charactersPagingFlow.collectAsLazyPagingItems()
    val refreshState = characters.loadState.refresh

    when {
        // first load, nothing cached yet
        refreshState is LoadState.Loading && characters.itemCount == 0 -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        // first load failed and there is no cached data to show
        refreshState is LoadState.Error && characters.itemCount == 0 -> {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Error: ${refreshState.error.message}")
                Button(onClick = { characters.retry() }) {
                    Text("Retry")
                }
            }
        }

        // cached and/or fresh data available
        else -> {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp)
            ) {
                items(
                    count = characters.itemCount,
                    key = characters.itemKey { it.id }
                ) { index ->
                    val character = characters[index]
                    if (character != null) {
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

                // bottom indicator while the next page loads
                item {
                    if (characters.loadState.append is LoadState.Loading) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator()
                        }
                    }
                }
            }
        }
    }
}
