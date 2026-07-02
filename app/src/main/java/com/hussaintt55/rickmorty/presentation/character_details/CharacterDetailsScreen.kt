package com.hussaintt55.rickmorty.presentation.character_details

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.hussaintt55.rickmorty.ui.theme.RickMortyTheme

@Composable
fun CharacterDetailsScreen(navController: NavController){
    Column() {
        Text("Welcome to basic characters Details Screen")
        Button(onClick = {navController.popBackStack()}) { }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun CharacterDetailsScreenPreview() {
    RickMortyTheme {
        CharacterDetailsScreen(navController = rememberNavController())
    }
}