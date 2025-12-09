package com.example.clashcards.ui.navigation

sealed class Screen(val route: String) {
    data object Loading : Screen("loading")
    data object Cards : Screen("cards")
    data object CardDetails : Screen("card_details/{cardId}") {
        fun createRoute(cardId: Int) = "card_details/$cardId"
    }
    data object Favorites : Screen("favorites")
}
