package com.example.marveltimeline.presentation.screens.details

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.example.marveltimeline.domain.model.Movie
import com.example.marveltimeline.domain.usecase.GetMovieDetailsUseCase
import com.example.marveltimeline.presentation.navigation.Screen
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailsViewModel @Inject constructor(
    private val getMovieDetailsUseCase: GetMovieDetailsUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val movieId: Int = savedStateHandle.toRoute<Screen.Details>().movieId

    private val _uiState = MutableStateFlow<DetailsUiState>(DetailsUiState.Loading)
    val uiState: StateFlow<DetailsUiState> = _uiState.asStateFlow()

    init {
        loadMovieDetails()
    }

    private fun loadMovieDetails() {
        viewModelScope.launch {
            _uiState.value = DetailsUiState.Loading
            try {
                val movie = getMovieDetailsUseCase(movieId)
                _uiState.value = if (movie != null) {
                    DetailsUiState.Success(movie)
                } else {
                    DetailsUiState.Error("Película no encontrada")
                }
            } catch (e: Exception) {
                _uiState.value = DetailsUiState.Error(
                    e.message ?: "Error al cargar detalles"
                )
            }
        }
    }
}

sealed interface DetailsUiState {
    data object Loading : DetailsUiState
    data class Success(val movie: Movie) : DetailsUiState
    data class Error(val message: String) : DetailsUiState
}
