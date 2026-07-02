package com.hussaintt55.rickmorty.presentation.character_details

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavController

@Composable
fun CharacterDetailsScreen(navController: NavController){
    Column() {
        Text("Welcome to basic characters Details Screen")
        Button(onClick = {navController.popBackStack()}) { }
    }
}