
package com.example.sporthub.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import org.koin.androidx.compose.koinViewModel

import com.example.sporthub.ui.screens.AthleteDetailScreen
import com.example.sporthub.ui.screens.AthletesScreen
import com.example.sporthub.ui.screens.FavoritesScreen
import com.example.sporthub.ui.screens.WorkoutTimerScreen
import com.example.sporthub.ui.screens.RegisterScreen
import com.example.sporthub.ui.screens.LoginScreen

import com.example.sporthub.viewmodel.AthletesViewModel
import com.example.sporthub.viewmodel.AuthViewModel

@Composable
fun SportHubNavigation() {

    val navController = rememberNavController()

    val athletesViewModel: AthletesViewModel = koinViewModel()
    val authViewModel: AuthViewModel = koinViewModel()

    val uiState by athletesViewModel.uiState.collectAsStateWithLifecycle()

    val startDestination = if (authViewModel.isLoggedIn) {
        "athletes"
    } else {
        "login"
    }

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {

        composable("login") {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate("athletes") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                onRegisterClick = {
                    navController.navigate("register")
                }
            )
        }

        composable("register") {
            RegisterScreen(
                onRegistrationSuccess = {
                    navController.navigate("athletes") {
                        popUpTo("register") { inclusive = true }
                    }
                },
                onLoginClick = {
                    navController.popBackStack()
                }
            )
        }

        composable("athletes") {
            AthletesScreen(
                uiState = uiState,
                onAthleteClick = { athleteId ->
                    navController.navigate("details/$athleteId")
                },
                onFavoritesClick = {
                    navController.navigate("favorites")
                },
                onWorkoutTimerClick = {
                    navController.navigate("workout_timer")
                },
                onSearchChange = athletesViewModel::onSearchChange,
                onSportSelected = athletesViewModel::onSportSelected,
                onFavoriteClick = athletesViewModel::onFavoriteClick,
                onRetry = athletesViewModel::onRetry,
                onLogoutClick = {
                    authViewModel.logout()

                    navController.navigate("login") {
                        popUpTo("athletes") {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable(
            route = "details/{athleteId}",
            arguments = listOf(
                navArgument("athleteId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            val athleteId = requireNotNull(
                backStackEntry.arguments?.getInt("athleteId")
            )

            AthleteDetailScreen(
                athleteId = athleteId,
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable("favorites") {
            FavoritesScreen(
                athletes = uiState.athletes,
                favoriteAthleteIds = uiState.favoriteAthleteIds,
                onAthleteClick = { athleteId ->
                    navController.navigate("details/$athleteId")
                },
                onFavoriteClick = athletesViewModel::onFavoriteClick,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable("workout_timer") {
            WorkoutTimerScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
