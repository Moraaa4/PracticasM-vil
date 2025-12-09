package com.example.clashcards.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorite_cards")
data class FavoriteCardEntity(
    @PrimaryKey val id: Int,
    val name: String,
    val maxLevel: Int,
    val iconUrl: String
)
