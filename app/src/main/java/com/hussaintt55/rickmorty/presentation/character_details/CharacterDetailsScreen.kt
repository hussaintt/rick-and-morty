package com.hussaintt55.rickmorty.presentation.character_details

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.hussaintt55.rickmorty.domain.model.Character
import com.hussaintt55.rickmorty.domain.model.Episode
import com.hussaintt55.rickmorty.presentation.character_details.state.CharacterDetailsIntent
import com.hussaintt55.rickmorty.presentation.character_details.state.CharacterDetailsUiState
import com.hussaintt55.rickmorty.presentation.components.CharacterImage
import com.hussaintt55.rickmorty.presentation.components.EpisodeItem
import com.hussaintt55.rickmorty.presentation.components.InfoItem
import com.hussaintt55.rickmorty.presentation.components.StatusBadge
import com.hussaintt55.rickmorty.presentation.components.statusColor
import com.hussaintt55.rickmorty.ui.theme.AppColors

@Composable
fun CharacterDetailsScreen(
    navController: NavController,
    characterId: Int = 0,
    viewModel: CharacterDetailsViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(characterId) {
        viewModel.onIntent(CharacterDetailsIntent.Load(characterId))
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.Background)
    ) {
        when (val currentState = state) {
            is CharacterDetailsUiState.Loading -> {
                CircularProgressIndicator(
                    color = AppColors.Primary,
                    modifier = Modifier.align(Alignment.Center)
                )
            }

            is CharacterDetailsUiState.Error -> {
                Column(
                    modifier = Modifier
                        .align(Alignment.Center)
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = currentState.message,
                        color = AppColors.TextSecondary
                    )
                    Spacer(Modifier.height(12.dp))
                    Button(
                        onClick = { viewModel.onIntent(CharacterDetailsIntent.Retry(characterId)) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = AppColors.Primary,
                            contentColor = Color.Black
                        )
                    ) {
                        Text("Retry")
                    }
                }
            }

            is CharacterDetailsUiState.Success -> {
                CharacterDetailsContent(currentState)
            }
        }

        IconButton(
            onClick = { navController.popBackStack() },
            modifier = Modifier
                .padding(start = 8.dp, top = 8.dp)
                .align(Alignment.TopStart)
        ) {
            Icon(
                Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back",
                tint = AppColors.TextPrimary
            )
        }
    }
}

@Composable
private fun CharacterDetailsContent(state: CharacterDetailsUiState.Success) {
    val character = state.characterDetails
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        CharacterImage(
            url = character.image,
            contentDescription = character.name,
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
        )

        Column(modifier = Modifier.padding(horizontal = 20.dp)) {
            Spacer(Modifier.height(16.dp))

            Text(
                text = character.name,
                color = AppColors.TextPrimary,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(8.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                StatusBadge(character.status)
                Text(
                    text = "  •  ${character.species}  •  ${character.gender}",
                    color = AppColors.TextSecondary,
                    fontSize = 14.sp
                )
            }

            Spacer(Modifier.height(20.dp))

            InfoGrid(character)

            Spacer(Modifier.height(24.dp))

            EpisodesSection(
                episodes = state.episodes,
                isLoading = state.isEpisodesLoading,
                error = state.episodesError
            )

            Spacer(Modifier.height(24.dp))
        }
    }
}

@Composable
private fun EpisodesSection(
    episodes: List<Episode>,
    isLoading: Boolean,
    error: String?
) {
    Text(
        text = "Episodes",
        color = AppColors.TextPrimary,
        fontSize = 20.sp,
        fontWeight = FontWeight.Bold
    )

    Spacer(Modifier.height(12.dp))

    when {
        isLoading -> {
            Box(modifier = Modifier.fillMaxWidth()) {
                CircularProgressIndicator(
                    color = AppColors.Primary,
                    modifier = Modifier
                        .align(Alignment.Center)
                        .size(28.dp)
                )
            }
        }

        error != null -> {
            Text(
                text = "Couldn't load episodes",
                color = AppColors.TextSecondary,
                fontSize = 14.sp
            )
        }

        else -> {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                episodes.forEach { episode ->
                    EpisodeItem(episode = episode)
                }
            }
        }
    }
}

@Composable
private fun InfoGrid(character: Character) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(AppColors.Surface)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            InfoItem(
                icon = Icons.Default.FavoriteBorder,
                label = "Species",
                value = character.species,
                modifier = Modifier.weight(1f)
            )
            InfoItem(
                icon = Icons.Default.FavoriteBorder,
                label = "Status",
                value = character.status,
                modifier = Modifier.weight(1f)
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            InfoItem(
                icon = Icons.Default.Person,
                label = "Gender",
                value = character.gender,
                modifier = Modifier.weight(1f)
            )
            InfoItem(
                icon = Icons.Default.LocationOn,
                label = "Last Known Location",
                value = character.current_location.name,
                modifier = Modifier.weight(1f)
            )
        }

        InfoItem(
            icon = Icons.Default.LocationOn,
            label = "Origin",
            value = character.origin.name
        )
    }
}
