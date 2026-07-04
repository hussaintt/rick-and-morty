package com.hussaintt55.rickmorty

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.hussaintt55.rickmorty.domain.use_case.GetCharactersUseCase
import com.hussaintt55.rickmorty.domain.use_case.GetLocationUseCase
import com.hussaintt55.rickmorty.presentation.NavigationScreen
import com.hussaintt55.rickmorty.ui.theme.AppColors
import com.hussaintt55.rickmorty.ui.theme.RickMortyTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RickMortyTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = AppColors.Background
                ) { innerPadding ->
                    NavigationScreen(Modifier.padding(innerPadding))
                }
            }
        }
    }
}

