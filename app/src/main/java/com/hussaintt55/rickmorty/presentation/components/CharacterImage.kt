package com.hussaintt55.rickmorty.presentation.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.hussaintt55.rickmorty.ui.theme.AppColors

@Composable
fun CharacterImage(
    url: String,
    contentDescription: String?,
    modifier: Modifier = Modifier
) {
    val fallback = ColorPainter(AppColors.SurfaceVariant)
    AsyncImage(
        model = ImageRequest.Builder(LocalContext.current)
            .data(url)
            .crossfade(true)
            .build(),
        contentDescription = contentDescription,
        contentScale = ContentScale.Crop,
        placeholder = fallback,
        error = fallback,
        modifier = modifier
    )
}
