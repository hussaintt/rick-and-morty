package com.hussaintt55.rickmorty.presentation.characters_list

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.hussaintt55.rickmorty.ui.theme.RickMortyTheme

@Composable
fun CharactersScreen(navController: NavController){
    Column() {
        Text("Welcome to basic characters List Screen")
        Button(onClick = {navController.navigate("characters_details")}) { }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun CharactersScreenPreview() {
    RickMortyTheme {
        CharactersScreen(navController = rememberNavController())
    }
}