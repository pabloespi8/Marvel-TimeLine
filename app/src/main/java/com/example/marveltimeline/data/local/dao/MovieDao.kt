package com.example.marveltimeline.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.marveltimeline.data.local.entities.CharacterEntity
import com.example.marveltimeline.data.local.entities.MovieCharacterCrossRef
import com.example.marveltimeline.data.local.entities.MovieEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MovieDao {
    @Query("SELECT * FROM movies ORDER BY chronologicalOrder ASC")
    fun getAllMoviesFlow(): Flow<List<MovieEntity>>

    @Query("SELECT * FROM movies WHERE id = :movieId")
    suspend fun getMovieById(movieId: Int): MovieEntity?

    @Query("""
        SELECT * FROM movies 
        WHERE LOWER(title) LIKE '%' || LOWER(:query) || '%' 
        ORDER BY chronologicalOrder ASC
    """)
    fun searchMovies(query: String): Flow<List<MovieEntity>>

    @Query("""
        SELECT m.* FROM movies m
        INNER JOIN movie_character_cross_ref mc ON m.id = mc.movieId
        INNER JOIN characters c ON mc.characterId = c.id
        WHERE LOWER(c.name) LIKE '%' || LOWER(:characterName) || '%'
        OR LOWER(c.alias) LIKE '%' || LOWER(:characterName) || '%'
        ORDER BY m.chronologicalOrder ASC
    """)
    fun searchMoviesByCharacter(characterName: String): Flow<List<MovieEntity>>

    @Query("""
        SELECT c.* FROM characters c
        INNER JOIN movie_character_cross_ref mc ON c.id = mc.characterId
        WHERE mc.movieId = :movieId
    """)
    suspend fun getCharactersForMovie(movieId: Int): List<CharacterEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMovie(movie: MovieEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMovies(movies: List<MovieEntity>)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertMovieCharacterCrossRef(crossRef: MovieCharacterCrossRef)

    @Delete
    suspend fun deleteMovie(movie: MovieEntity)

    @Query("DELETE FROM movies")
    suspend fun deleteAllMovies()
}
