package com.hussaintt55.rickmorty.presentation.characters_list

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavController

@Composable
fun CharactersScreen(navController: NavController){
    Column() {
        Text("Welcome to basic characters List Screen")
        Button(onClick = {navController.navigate("characters_details")}) { }
    }
}