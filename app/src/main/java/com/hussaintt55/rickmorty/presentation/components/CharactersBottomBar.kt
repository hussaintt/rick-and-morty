package com.hussaintt55.rickmorty.presentation.components

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.hussaintt55.rickmorty.ui.theme.AppColors

@Composable
fun CharactersBottomBar() {
    NavigationBar(
        containerColor = AppColors.Surface,
        windowInsets = WindowInsets(0, 0, 0, 0)
    ) {
        val colors = NavigationBarItemDefaults.colors(
            selectedIconColor = AppColors.Primary,
            selectedTextColor = AppColors.Primary,
            unselectedIconColor = AppColors.TextSecondary,
            unselectedTextColor = AppColors.TextSecondary,
            indicatorColor = Color.Transparent
        )
        NavigationBarItem(
            selected = true,
            onClick = {},
            icon = { Icon(Icons.Filled.Home, contentDescription = "Characters") },
            label = { Text("Characters") },
            colors = colors
        )

    }
}
