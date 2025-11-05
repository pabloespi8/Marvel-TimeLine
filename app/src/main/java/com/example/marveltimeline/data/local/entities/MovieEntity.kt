package com.example.marveltimeline.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.marveltimeline.domain.model.InfinityGem
import com.example.marveltimeline.domain.model.Marathon
import com.example.marveltimeline.domain.model.MediaType
import com.example.marveltimeline.domain.model.Movie
import com.example.marveltimeline.domain.model.Saga
import kotlin.collections.emptyList


@Entity(tableName = "movies")
data class MovieEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val year: Int,
    val releaseOrder: Int,
    val chronologicalOrder: Int,
    val mediaType: MediaType,
    val description: String,
    val imageUrl: String? = null,
    val duration: Int? = null, // minutos
    val rating: Float? = null,
    val saga: Saga = Saga.INFINITY_SAGA,
    val marathon: Marathon = Marathon.NONE,
    val infinityGems: List<InfinityGem> = emptyList(), // Gemas que aparecen en la película
    val isOneShot: Boolean = false,
    val isSpecial: Boolean = false
) {
    fun toDomainModel(): Movie = Movie(
        id = id,
        title = title,
        year = year,
        releaseOrder = releaseOrder,
        chronologicalOrder = chronologicalOrder,
        mediaType = mediaType,
        description = description,
        imageUrl = imageUrl,
        duration = duration,
        rating = rating,
        characters = emptyList()
    )
}
