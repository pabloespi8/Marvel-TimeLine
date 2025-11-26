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
    val characters: List<Character>,
    val saga: Saga = Saga.INFINITY_SAGA,
    val marathon: Marathon = Marathon.NONE,
    val infinityGems: List<InfinityGem> = emptyList(),
    val isOneShot: Boolean = false,
    val isSpecial: Boolean = false,
    val alternateUniverse: Boolean = false,
    val hasExternalConnections: Boolean = false,
    val externalConnections: Map<String, List<String>> = emptyMap()
)