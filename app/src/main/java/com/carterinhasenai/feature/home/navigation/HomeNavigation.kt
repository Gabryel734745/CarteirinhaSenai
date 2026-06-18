package com.carterinhasenai.feature.home.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.carterinhasenai.app.navigation.Routes
import com.carterinhasenai.feature.home.presentation.screen.HomeScreen

fun NavGraphBuilder.homeScreen(
    onNavigateToCarteirinha: () -> Unit,
    onNavigateToComponentes: () -> Unit
) {
    composable(Routes.Home) {
        HomeScreen(
            onCarteirinhaClick = onNavigateToCarteirinha,
            onComponentesClick = onNavigateToComponentes
        )
    }
}
