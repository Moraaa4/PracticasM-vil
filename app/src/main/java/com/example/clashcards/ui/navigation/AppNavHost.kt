package com.example.clashcards.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.clashcards.domain.repository.CardRepository
import com.example.clashcards.ui.cards.CardsScreen
import com.example.clashcards.ui.cards.CardsViewModel
import com.example.clashcards.ui.details.CardDetailsScreen
import com.example.clashcards.ui.details.CardDetailsViewModel
import com.example.clashcards.ui.favorites.FavoritesScreen
import com.example.clashcards.ui.favorites.FavoritesViewModel
import com.example.clashcards.ui.loading.LoadingScreen

@Composable
fun AppNavHost(
    navController: NavHostController,
    repository: CardRepository
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Loading.route
    ) {
        composable(Screen.Loading.route) {
            LoadingScreen(
                repository = repository,
                onFinished = {
                    navController.navigate(Screen.Cards.route) {
                        popUpTo(Screen.Loading.route) { inclusive = true }
                    }
                }
            )
        }
        
        composable(Screen.Cards.route) {
            val viewModel: CardsViewModel = viewModel(factory = CardsViewModel.Factory(repository))
            CardsScreen(
                viewModel = viewModel,
                onCardClick = { cardId ->
                    navController.navigate(Screen.CardDetails.createRoute(cardId))
                },
                onFavoritesClick = {
                    navController.navigate(Screen.Favorites.route)
                }
            )
        }
        
        composable(
            route = Screen.CardDetails.route,
            arguments = listOf(
                navArgument("cardId") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val cardId = backStackEntry.arguments?.getInt("cardId") ?: return@composable
            val viewModel: CardDetailsViewModel = viewModel(
                factory = CardDetailsViewModel.Factory(repository, cardId)
            )
            CardDetailsScreen(
                navController = navController,
                cardId = cardId,
                viewModel = viewModel
            )
        }
        
        composable(Screen.Favorites.route) {
            val viewModel: FavoritesViewModel = viewModel(
                factory = FavoritesViewModel.Factory(repository)
            )
            FavoritesScreen(
                viewModel = viewModel,
                onCardClick = { cardId ->
                    navController.navigate(Screen.CardDetails.createRoute(cardId))
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}
