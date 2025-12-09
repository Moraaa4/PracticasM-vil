package com.example.clashcards.ui.favorites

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

class FavoritesViewModel(
    private val repository: CardRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(FavoritesUiState())
    val uiState: StateFlow<FavoritesUiState> = _uiState.asStateFlow()
    
    init {
        observeFavorites()
    }
    
    private fun observeFavorites() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            repository.getFavorites().collect { favorites ->
                _uiState.update { 
                    it.copy(
                        isLoading = false,
                        favorites = favorites
                    ) 
                }
            }
        }
    }
    
    fun onToggleFavorite(card: Card) {
        viewModelScope.launch {
            repository.toggleFavorite(card)
        }
    }
    
    fun onClearAll() {
        viewModelScope.launch {
            repository.clearFavorites()
        }
    }
    
    class Factory(private val repository: CardRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return FavoritesViewModel(repository) as T
        }
    }
}
