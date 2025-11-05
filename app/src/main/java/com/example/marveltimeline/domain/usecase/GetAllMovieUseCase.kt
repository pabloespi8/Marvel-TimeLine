package com.example.marveltimeline.domain.usecase

import com.example.marveltimeline.data.repository.MarvelRepository
import com.example.marveltimeline.domain.model.Movie
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetAllMoviesUseCase @Inject constructor(
    private val repository: MarvelRepository
) {
    operator fun invoke(): Flow<List<Movie>>
    {
        return repository.getAllMovies()
    }
}