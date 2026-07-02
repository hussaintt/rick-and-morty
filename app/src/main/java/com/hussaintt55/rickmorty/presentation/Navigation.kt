package com.hussaintt55.rickmorty.presentation

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.hussaintt55.rickmorty.presentation.character_details.CharacterDetailsScreen
import com.hussaintt55.rickmorty.presentation.characters_list.CharactersScreen

@Composable
fun NavigationScreen(modifier: Modifier) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "characters_list") {
        composable("characters_list") {
            Column(modifier = modifier) {
                CharactersScreen(navController)
            }
        }

        composable("characters_details/{characterId}") { backStackEntry ->
            val characterId = backStackEntry.arguments?.getString("characterId")?.toIntOrNull() ?: 0
            Column(modifier = modifier) {
                CharacterDetailsScreen(navController, characterId)
            }
        }
    }
}