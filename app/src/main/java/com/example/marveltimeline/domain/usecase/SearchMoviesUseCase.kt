package com.example.marveltimeline.domain.usecase

import com.example.marveltimeline.data.repository.MarvelRepository
import com.example.marveltimeline.domain.model.Movie
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import kotlinx.coroutines.flow.combine

class SearchMoviesUseCase @Inject constructor(
    private val repository: MarvelRepository
) {
    operator fun invoke(query: String):  Flow<List<Movie>> {
        if (query.isBlank()) {
            return repository.getAllMovies()
        }
// Combinar búsquedas por título/año y por personaje
        return combine(
            repository.searchMovies(query),
            repository.searchMoviesByCharacter(query)
        ) { moviesByTitle, moviesByCharacter ->
            (moviesByTitle + moviesByCharacter)
                .distinctBy { it.id }
                .sortedBy { it.chronologicalOrder }
        }
    }
}
