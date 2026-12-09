package com.coforge.task.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.coforge.task.feature.login.ui.LoginDestination
import com.coforge.task.feature.login.ui.loginScreen
import kotlinx.serialization.Serializable

@Serializable
data object MainDestination

@Composable
fun AppNavHost(startLoggedIn: Boolean) {
    val navController = rememberNavController()
    val start: Any = if (startLoggedIn) MainDestination else LoginDestination

    NavHost(navController = navController, startDestination = start) {
        loginScreen(
            onLoginSuccess = {
                navController.navigate(MainDestination) {
                    popUpTo(LoginDestination) { inclusive = true }
                }
            },
        )
        composable<MainDestination> {
            MainScreen(
                onLoggedOut = {
                    navController.navigate(LoginDestination) {
                        popUpTo(MainDestination) { inclusive = true }
                    }
                },
            )
        }
    }
}
