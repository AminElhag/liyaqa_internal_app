package com.liyaqa.liyaqa_internal_app.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.liyaqa.liyaqa_internal_app.features.auth.presentation.login.LoginScreen
import com.liyaqa.liyaqa_internal_app.features.auth.presentation.login.LoginViewModel
import org.koin.compose.viewmodel.koinViewModel

/**
 * Main navigation graph for the app.
 * Follows Jetpack Compose navigation patterns with Material 3.
 */
@Composable
fun NavGraph(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = Screen.Login.route
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        // Auth Flow
        composable(route = Screen.Login.route) {
            val viewModel: LoginViewModel = koinViewModel()
            LoginScreen(
                viewModel = viewModel,
                onLoginSuccess = {
                    navController.navigate(Screen.Home.route) {
                        // Clear back stack when navigating to home
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }

        // Home Screen (placeholder)
        composable(route = Screen.Home.route) {
            // TODO: Create HomeScreen
            // HomeScreen(navController)
        }

        // Add more screens here following the same pattern
    }
}
