package com.example.clashcards.domain.repository

import com.example.clashcards.domain.model.Card
import kotlinx.coroutines.flow.Flow

interface CardRepository {
    suspend fun getAllCards(): List<Card>
    fun getFavorites(): Flow<List<Card>>
    suspend fun toggleFavorite(card: Card)
    suspend fun isFavorite(id: Int): Boolean
    suspend fun clearFavorites()
    suspend fun getCardById(id: Int): Card?
}
