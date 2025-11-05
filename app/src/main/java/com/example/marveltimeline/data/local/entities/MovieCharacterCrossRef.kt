package com.example.marveltimeline.data.local.entities

import androidx.room.Entity

@Entity(
    tableName = "movie_character_cross_ref",
    primaryKeys = ["movieId", "characterId"]
)
data class MovieCharacterCrossRef(
    val movieId: Int,
    val characterId: Int
)
