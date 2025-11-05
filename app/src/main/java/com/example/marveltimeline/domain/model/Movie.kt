package com.example.marveltimeline.domain.model

data class Movie(
    val id: Int,
    val title: String,
    val year: Int,
    val releaseOrder: Int,
    val chronologicalOrder: Int,
    val mediaType: MediaType,
    val description: String,
    val imageUrl: String?,
    val duration: Int?,
    val rating: Float?,
    val characters: List<Character>
)
