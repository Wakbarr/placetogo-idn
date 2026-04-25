package com.example.placetogo_idn.domain.model

data class Review(
    val id: String,
    val placeId: String,
    val userName: String,
    val userAvatar: String,
    val rating: Float,
    val comment: String,
    val date: String
)
