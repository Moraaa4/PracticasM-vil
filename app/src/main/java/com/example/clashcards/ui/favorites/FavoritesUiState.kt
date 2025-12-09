package com.example.clashcards.ui.favorites

import com.example.clashcards.domain.model.Card

data class FavoritesUiState(
    val isLoading: Boolean = false,
    val favorites: List<Card> = emptyList()
)
