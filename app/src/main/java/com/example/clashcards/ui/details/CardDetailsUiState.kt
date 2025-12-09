package com.example.clashcards.ui.details

import com.example.clashcards.domain.model.Card

data class CardDetailsUiState(
    val isLoading: Boolean = false,
    val card: Card? = null,
    val error: String? = null,
    val isFavorite: Boolean = false
)
