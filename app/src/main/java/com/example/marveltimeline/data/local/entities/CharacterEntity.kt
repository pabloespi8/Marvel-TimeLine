package com.example.marveltimeline.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.marveltimeline.domain.model.Character


@Entity(tableName = "characters")
data class CharacterEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val alias: String? = null,
    val imageUrl: String? = null
) {
    fun toDomainModel(): Character = Character(
        id = id,
        name = name,
        alias = alias,
        imageUrl = imageUrl
    )
}
