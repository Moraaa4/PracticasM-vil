package com.example.clashcards.ui.cards

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.clashcards.domain.model.Card
import com.example.clashcards.domain.repository.CardRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CardsViewModel(
    private val repository: CardRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(CardsUiState())
    val uiState: StateFlow<CardsUiState> = _uiState.asStateFlow()
    
    init {
        loadCards()
        observeFavorites()
    }
    
    fun loadCards() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            try {
                val cards = repository.getAllCards()
                _uiState.update { state ->
                    state.copy(
                        isLoading = false,
                        cards = cards,
                        filteredCards = filterCards(cards, state.query)
                    )
                }
            } catch (e: Exception) {
                _uiState.update { 
                    it.copy(
                        isLoading = false, 
                        error = e.message ?: "Error al cargar cartas"
                    ) 
                }
            }
        }
    }
    
    private fun observeFavorites() {
        viewModelScope.launch {
            repository.getFavorites().collect { favorites ->
                _uiState.update { state ->
                    state.copy(favoritesIds = favorites.map { it.id }.toSet())
                }
            }
        }
    }
    
    fun onQueryChange(query: String) {
        _uiState.update { state ->
            state.copy(
                query = query,
                filteredCards = filterCards(state.cards, query)
            )
        }
    }
    
    fun onToggleFavorite(card: Card) {
        viewModelScope.launch {
            repository.toggleFavorite(card)
        }
    }
    
    private fun filterCards(cards: List<Card>, query: String): List<Card> {
        return if (query.isBlank()) {
            cards
        } else {
            cards.filter { it.name.contains(query, ignoreCase = true) }
        }
    }
    
    class Factory(private val repository: CardRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return CardsViewModel(repository) as T
        }
    }
}
