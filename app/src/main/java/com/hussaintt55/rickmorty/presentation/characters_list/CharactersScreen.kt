package com.hussaintt55.rickmorty.presentation.characters_list

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.paging.compose.itemKey
import com.hussaintt55.rickmorty.presentation.components.CharacterCard
import com.hussaintt55.rickmorty.presentation.components.CharactersBottomBar
import com.hussaintt55.rickmorty.presentation.components.StatusFilterChip
import com.hussaintt55.rickmorty.ui.theme.AppColors

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharactersScreen(
    navController: NavController,
    charactersViewModel: CharactersViewModel = hiltViewModel()
) {
    val characters = charactersViewModel.charactersPagingFlow.collectAsLazyPagingItems()
    val refresh = characters.loadState.refresh
    val selectedFilter by charactersViewModel.selectedFilter.collectAsState()
    var isManualRefresh by remember { mutableStateOf(false) }

    LaunchedEffect(refresh) {
        if (refresh !is LoadState.Loading) {
            isManualRefresh = false
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.Background)
    ) {
        Text(
            text = "Characters",
            color = AppColors.TextPrimary,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(start = 20.dp, end = 20.dp, top = 12.dp, bottom = 10.dp)
        )

        StatusFilterRow(
            selected = selectedFilter,
            onSelected = { charactersViewModel.setFilter(it) }
        )

        PullToRefreshBox(
            isRefreshing = false,
            onRefresh = {
                isManualRefresh = true
                characters.refresh()
            },
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            when {
                refresh is LoadState.Loading && (characters.itemCount == 0 || isManualRefresh) -> {
                    CircularProgressIndicator(
                        color = AppColors.Primary,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                refresh is LoadState.Error && characters.itemCount == 0 -> {
                    Column(
                        modifier = Modifier
                            .align(Alignment.Center)
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = refresh.error.message ?: "Something went wrong",
                            color = AppColors.TextSecondary
                        )
                        Spacer(Modifier.size(12.dp))
                        Button(
                            onClick = { characters.retry() },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = AppColors.Primary,
                                contentColor = Color.Black
                            )
                        ) {
                            Text("Retry")
                        }
                    }
                }

                refresh is LoadState.NotLoading && characters.itemCount == 0 -> {
                    Text(
                        text = "No characters found",
                        color = AppColors.TextSecondary,
                        fontSize = 16.sp,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(
                            count = characters.itemCount,
                            key = characters.itemKey { it.id }
                        ) { index ->
                            characters[index]?.let { character ->
                                CharacterCard(
                                    character = character,
                                    onClick = {
                                        navController.navigate("characters_details/${character.id}")
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }

        CharactersBottomBar()
    }
}

@Composable
private fun StatusFilterRow(
    selected: StatusFilter,
    onSelected: (StatusFilter) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            modifier = Modifier
                .weight(1f)
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            StatusFilterChip(
                label = "All",
                selected = selected == StatusFilter.All,
                onClick = { onSelected(StatusFilter.All) },
            )
            StatusFilterChip(
                label = "Alive",
                selected = selected == StatusFilter.Alive,
                onClick = { onSelected(StatusFilter.Alive) },
                dotColor = AppColors.Alive
            )
            StatusFilterChip(
                label = "Dead",
                selected = selected == StatusFilter.Dead,
                onClick = { onSelected(StatusFilter.Dead) },
                dotColor = AppColors.Dead
            )
            StatusFilterChip(
                label = "Unknown",
                selected = selected == StatusFilter.Unknown,
                onClick = { onSelected(StatusFilter.Unknown) },
                dotColor = AppColors.Unknown
            )
        }
        Spacer(Modifier.width(8.dp))
    }
}


