package com.example.marveltimeline.presentation.navigation

import kotlinx.serialization.Serializable
sealed interface Screen {
    @Serializable
    data object Splash : Screen
    @Serializable
    data object Menu : Screen
    @Serializable
    data object Timeline : Screen
    @Serializable
    data class Details(val movieId: Int) : Screen
    @Serializable
    data object About : Screen

    @Serializable
    data object Guide : Screen
}
