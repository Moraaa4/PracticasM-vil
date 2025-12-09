package com.example.clashcards.data.remote.dto

data class CardsResponseDto(
    val items: List<CardDto>
)

data class CardDto(
    val id: Int,
    val name: String,
    val maxLevel: Int,
    val iconUrls: CardIconUrlsDto
)

data class CardIconUrlsDto(
    val medium: String
)
