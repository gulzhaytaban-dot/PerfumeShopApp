package com.example.perfumeshop.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.perfumeshop.ui.components.PerfumeCard
import com.example.perfumeshop.ui.state.PerfumeUiState

@Composable
fun FavoritesScreen(
    perfumeState: PerfumeUiState,
    favoriteIds: Set<Int>,
    onPerfumeClick: (Int) -> Unit,
    onToggleFavorite: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    when (perfumeState) {
        is PerfumeUiState.Loading -> CenteredBox(modifier) { CircularProgressIndicator() }

        is PerfumeUiState.Error -> CenteredBox(modifier) {
            Text(
                text = "Could not load perfumes. Open the Home tab and tap Retry.",
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(24.dp)
            )
        }

        is PerfumeUiState.Empty -> CenteredBox(modifier) { Text("No perfumes found") }

        is PerfumeUiState.Success -> {
            val favorites = perfumeState.perfumes.filter { it.id in favoriteIds }

            if (favorites.isEmpty()) {
                CenteredBox(modifier) {
                    Text(
                        text = "No favourites yet.\nTap the heart on a perfume to save it here.",
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(24.dp)
                    )
                }
            } else {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = modifier.fillMaxSize(),
                    contentPadding = PaddingValues(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item(span = { GridItemSpan(maxLineSpan) }) {
                        Text(
                            text = "Favourites",
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    items(favorites, key = { it.id }) { perfume ->
                        PerfumeCard(
                            perfume = perfume,
                            onClick = { onPerfumeClick(perfume.id) },
                            isFavorite = true,
                            onFavoriteClick = { onToggleFavorite(perfume.id) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CenteredBox(
    modifier: Modifier,
    content: @Composable () -> Unit
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        content()
    }
}