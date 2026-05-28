package com.example.marsphotos.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.marsphotos.network.MarsPhoto

@Suppress("FunctionNaming")
@Composable
fun HomeScreen(marsUiState: MarsUiState, modifier: Modifier = Modifier) {
    when (marsUiState) {
        is MarsUiState.Loading -> Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text("Завантаження...") }
        is MarsUiState.Error -> Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text("Помилка з'єднання") }
        is MarsUiState.Success -> MarsGridScreen(photos = marsUiState.photos, modifier = modifier)
    }
}

@Suppress("FunctionNaming")
@Composable
fun MarsGridScreen(photos: List<MarsPhoto>, modifier: Modifier = Modifier) {
    LazyVerticalGrid(
        columns = GridCells.Adaptive(150.dp),
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(4.dp) // Виправлено тут
    ) {
        items(items = photos, key = { photo -> photo.id }) { photo ->
            MarsPhotoCard(photo = photo)
        }
    }
}

@Suppress("FunctionNaming")
@Composable
fun MarsPhotoCard(photo: MarsPhoto, modifier: Modifier = Modifier) {
    AsyncImage(
        model = ImageRequest.Builder(context = LocalContext.current)
            .data(photo.imgSrc)
            .crossfade(true)
            .build(),
        contentDescription = "Фото Марса",
        contentScale = ContentScale.Crop,
        modifier = modifier
            .fillMaxWidth()
            .padding(4.dp)
    )
}
