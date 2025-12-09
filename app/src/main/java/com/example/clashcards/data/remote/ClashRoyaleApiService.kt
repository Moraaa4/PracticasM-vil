package com.example.clashcards.data.remote

import com.example.clashcards.data.remote.dto.CardsResponseDto
import retrofit2.http.GET

interface ClashRoyaleApiService {

    @GET("v1/cards")
    suspend fun getCards(): CardsResponseDto
}
