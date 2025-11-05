package com.example.marveltimeline.domain.usecase

import com.example.marveltimeline.data.repository.MarvelRepository
import com.example.marveltimeline.domain.model.Movie
import javax.inject.Inject

class GetMovieDetailsUseCase @Inject constructor(
    private val repository: MarvelRepository
) {
    suspend operator fun invoke(movieId: Int): Movie? {
        return repository.getMovieById(movieId)
    }
}