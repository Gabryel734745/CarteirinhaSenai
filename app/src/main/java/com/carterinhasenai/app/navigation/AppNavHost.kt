package com.carterinhasenai.app.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.carterinhasenai.feature.auth.navigation.loginScreen
import com.carterinhasenai.feature.carteirinha.navigation.carteirinhaScreen
import com.carterinhasenai.feature.componentes.navigation.componentesScreen
import com.carterinhasenai.feature.home.navigation.homeScreen

/**
 * Grafo de navegação principal do app.
 */
@Composable
fun AppNavHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.Login
    ) {
        loginScreen(
            onNavigateToHome = {
                navController.navigate(Routes.Home) {
                    popUpTo(Routes.Login) { inclusive = true }
                }
            }
        )
        homeScreen(
            onNavigateToCarteirinha = {
                navController.navigate(Routes.Carteirinha)
            },
            onNavigateToComponentes = {
                navController.navigate(Routes.Componentes)
            }
        )
        carteirinhaScreen()
        componentesScreen()
    }
}
