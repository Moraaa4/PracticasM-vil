package com.example.clashcards.ui.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.clashcards.domain.repository.CardRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CardDetailsViewModel(
    private val repository: CardRepository,
    private val cardId: Int
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(CardDetailsUiState())
    val uiState: StateFlow<CardDetailsUiState> = _uiState.asStateFlow()
    
    init {
        loadCard()
    }
    
    fun loadCard(id: Int) {
        if (_uiState.value.card != null && _uiState.value.card?.id == id) return
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            try {
                val card = repository.getCardById(id)
                val isFavorite = repository.isFavorite(id)
                _uiState.update { 
                    it.copy(
                        isLoading = false,
                        card = card,
                        isFavorite = isFavorite
                    ) 
                }
            } catch (e: Exception) {
                _uiState.update { 
                    it.copy(
                        isLoading = false, 
                        error = e.message ?: "Error al cargar carta"
                    ) 
                }
            }
        }
    }
    
    private fun loadCard() {
        loadCard(cardId)
    }
    
    fun toggleFavorite(card: com.example.clashcards.domain.model.Card) {
        viewModelScope.launch {
            repository.toggleFavorite(card)
            val isFavorite = repository.isFavorite(card.id)
            _uiState.update { it.copy(isFavorite = isFavorite) }
        }
    }
    
    class Factory(
        private val repository: CardRepository,
        private val cardId: Int = 0
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return CardDetailsViewModel(repository, cardId) as T
        }
    }
}
