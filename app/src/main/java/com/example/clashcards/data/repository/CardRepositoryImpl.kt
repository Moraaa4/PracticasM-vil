package com.example.clashcards.data.repository

import com.example.clashcards.data.local.FavoriteCardDao
import com.example.clashcards.data.local.FavoriteCardEntity
import com.example.clashcards.data.remote.ClashRoyaleApiService
import com.example.clashcards.data.remote.dto.CardDto
import com.example.clashcards.domain.model.Card
import com.example.clashcards.domain.repository.CardRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class CardRepositoryImpl(
    private val api: ClashRoyaleApiService,
    private val dao: FavoriteCardDao
) : CardRepository {

    private var cachedCards: List<Card> = emptyList()

    override suspend fun getAllCards(): List<Card> {
        if (cachedCards.isNotEmpty()) {
            return cachedCards
        }
        return try {
            val response = api.getCards()
            val cards = response.items.map { it.toDomain() }
            cachedCards = cards
            cards
        } catch (e: Exception) {
            emptyList()
        }
    }

    override suspend fun getCardById(id: Int): Card? {
        val cached = cachedCards.find { it.id == id }
        if (cached != null) return cached

        return try {
            val response = api.getCards()
            val cards = response.items.map { it.toDomain() }
            cachedCards = cards
            cards.find { it.id == id }
        } catch (e: Exception) {
            null
        }
    }

    override fun getFavorites(): Flow<List<Card>> {
        return dao.getFavoriteCards().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun isFavorite(id: Int): Boolean {
        return dao.isCardFavorite(id)
    }

    override suspend fun toggleFavorite(card: Card) {
        val isFav = dao.isCardFavorite(card.id)
        if (isFav) {
            dao.deleteFavoriteById(card.id)
        } else {
            dao.insertFavorite(card.toEntity())
        }
    }

    override suspend fun clearFavorites() {
        dao.clearAllFavorites()
    }

    private fun CardDto.toDomain(): Card {
        return Card(
            id = id,
            name = name,
            maxLevel = maxLevel,
            iconUrl = iconUrls.medium
        )
    }

    private fun FavoriteCardEntity.toDomain(): Card {
        return Card(
            id = id,
            name = name,
            maxLevel = maxLevel,
            iconUrl = iconUrl
        )
    }

    private fun Card.toEntity(): FavoriteCardEntity {
        return FavoriteCardEntity(
            id = id,
            name = name,
            maxLevel = maxLevel,
            iconUrl = iconUrl
        )
    }
}
