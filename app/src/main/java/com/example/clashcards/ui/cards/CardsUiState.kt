package com.example.clashcards.ui.cards

import com.example.clashcards.domain.model.Card

data class CardsUiState(
    val isLoading: Boolean = false,
    val cards: List<Card> = emptyList(),
    val filteredCards: List<Card> = emptyList(),
    val error: String? = null,
    val query: String = "",
    val favoritesIds: Set<Int> = emptySet()
)
