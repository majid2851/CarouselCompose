package com.majid.carouselcompose.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.majid.carouselcompose.ui.screens.CarouselDetailScreen
import com.majid.carouselcompose.ui.screens.HomeScreen

private const val HOME_ROUTE = "home"

@Composable
fun CarouselNavHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = HOME_ROUTE,
        enterTransition = {
            slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.Start, tween(300))
        },
        exitTransition = {
            slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.Start, tween(300))
        },
        popEnterTransition = {
            slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.End, tween(300))
        },
        popExitTransition = {
            slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.End, tween(300))
        },
    ) {
        composable(HOME_ROUTE) {
            HomeScreen(onSelect = { destination -> navController.navigate(destination.route) })
        }

        CarouselDestination.entries.forEach { destination ->
            composable(destination.route) {
                CarouselDetailScreen(
                    destination = destination,
                    onBack = { navController.popBackStack() },
                )
            }
        }
    }
}
