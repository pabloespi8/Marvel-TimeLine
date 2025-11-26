package com.example.marveltimeline.data.local.dao

import androidx.room.*
import com.example.marveltimeline.data.local.entities.CharacterEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CharacterDao {
    @Query("SELECT * FROM characters ORDER BY name ASC")
    fun getAllCharactersFlow(): Flow<List<CharacterEntity>>
    @Query("SELECT * FROM characters WHERE id = :characterId")
    suspend fun getCharacterById(characterId: Int): CharacterEntity?
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCharacter(character: CharacterEntity): Long
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCharacters(characters: List<CharacterEntity>)
    @Delete
    suspend fun deleteCharacter(character: CharacterEntity)
// --Commented out by Inspection START (05/11/2025 12:17):
//    @Query("DELETE FROM characters")
//    suspend fun deleteAllCharacters()
// --Commented out by Inspection STOP (05/11/2025 12:17)
}
