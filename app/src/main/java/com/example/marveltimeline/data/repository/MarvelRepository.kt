package com.example.marveltimeline.data.repository

import com.example.marveltimeline.data.local.dao.CharacterDao
import com.example.marveltimeline.data.local.dao.MovieDao
import com.example.marveltimeline.data.local.entities.CharacterEntity
import com.example.marveltimeline.data.local.entities.MovieCharacterCrossRef
import com.example.marveltimeline.data.local.entities.MovieEntity
import com.example.marveltimeline.domain.model.Movie
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton


@Singleton
class MarvelRepository @Inject constructor(
    private val movieDao: MovieDao,
    private val characterDao: CharacterDao
) {
    fun getAllMovies(): Flow<List<Movie>> =
        movieDao.getAllMoviesFlow().map { entities ->
            entities.map { entity ->
                entity.toDomainModel()
            }
        }

    suspend fun getMovieById(movieId: Int): Movie? {
        val entity = movieDao.getMovieById(movieId) ?: return null
        val characters = movieDao.getCharactersForMovie(movieId)
        return entity.toDomainModel().copy(
            characters = characters.map { it.toDomainModel() }
        )
    }

    fun searchMovies(query: String): Flow<List<Movie>> {
        return if (query.isBlank()) {
            getAllMovies()
        } else {
            movieDao.searchMovies(query).map { entities ->
                entities.map { entity ->
                    entity.toDomainModel()
                }
            }
        }
    }

    fun searchMoviesByCharacter(characterName: String): Flow<List<Movie>> =
        movieDao.searchMoviesByCharacter(characterName).map { entities ->
            entities.map { entity ->
                entity.toDomainModel()
            }
        }

    suspend fun insertMovie(movie: MovieEntity) {
        movieDao.insertMovie(movie)
    }

    suspend fun insertMovies(movies: List<MovieEntity>) {
        movieDao.insertMovies(movies)
    }

    suspend fun insertCharacters(characters: List<CharacterEntity>) {
        characterDao.insertCharacters(characters)
    }

    suspend fun insertMovieCharacterCrossRef(movieId: Int, characterId: Int) {
        val crossRef = MovieCharacterCrossRef(movieId, characterId)
        movieDao.insertMovieCharacterCrossRef(crossRef)
    }
}
