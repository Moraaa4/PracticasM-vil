package com.example.clashcards.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoriteCardDao {

    @Query("SELECT * FROM favorite_cards")
    fun getFavoriteCards(): Flow<List<FavoriteCardEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(card: FavoriteCardEntity)

    @Query("DELETE FROM favorite_cards WHERE id = :id")
    suspend fun deleteFavoriteById(id: Int)

    @Query("DELETE FROM favorite_cards")
    suspend fun clearAllFavorites()

    @Query("SELECT EXISTS(SELECT * FROM favorite_cards WHERE id = :id)")
    suspend fun isCardFavorite(id: Int): Boolean
}
