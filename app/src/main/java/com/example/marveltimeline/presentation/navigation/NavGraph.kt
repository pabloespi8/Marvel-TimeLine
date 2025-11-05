package com.example.marveltimeline.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.example.marveltimeline.presentation.screens.about.AboutScreen
import com.example.marveltimeline.presentation.screens.details.DetailsScreen
import com.example.marveltimeline.presentation.screens.guide.GuideScreen
import com.example.marveltimeline.presentation.screens.menu.MenuScreen
import com.example.marveltimeline.presentation.screens.splash.SplashScreen
import com.example.marveltimeline.presentation.screens.timeline.TimelineScreen

@Composable
fun NavGraph(
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Splash
    ) {
        composable<Screen.Splash> {
            SplashScreen(
                onNavigateToMenu = {
                    navController.navigate(Screen.Menu) {
                        popUpTo(Screen.Splash) { inclusive = true }
                    }
                }
            )
        }

        composable<Screen.Menu> {
            MenuScreen(
                onNavigateToGuide = {
                    navController.navigate(Screen.Guide)
                },
                onNavigateToTimeline = {
                    navController.navigate(Screen.Timeline)
                },
                onNavigateToAbout = {
                    navController.navigate(Screen.About)
                }
            )
        }

        composable<Screen.Timeline> {
            TimelineScreen(
                onNavigateToDetails = { movieId ->
                    navController.navigate(Screen.Details(movieId))
                },
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable<Screen.Details> { backStackEntry ->
            val details: Screen.Details = backStackEntry.toRoute()
            DetailsScreen(
                movieId = details.movieId,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable<Screen.About> {
            AboutScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable<Screen.Guide> {
            GuideScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}

