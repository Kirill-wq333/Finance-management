package com.example.financemanagement.ui.presentation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.financemanagement.ui.presentation.approutes.AppRoutes
import com.example.financemanagement.ui.presentation.navigation.NavigationBuilder
import com.example.financemanagement.ui.presentation.navigation.bottomBar.BottomBar

@Composable
fun NavigationHost(
    modifier: Modifier = Modifier,
    navController: NavHostController
) {
    val routes = listOf(
        AppRoutes.HOME,
        AppRoutes.PROFILE,
        AppRoutes.TRANSACTIONS,
        AppRoutes.ANALYSIS,
        AppRoutes.CATEGORIES
    )

    val current = navController
        .currentBackStackEntryAsState()
        .value
        ?.destination
        ?.route

    val visibleBottomBar = current in routes

    Scaffold(
        modifier = modifier.fillMaxSize(),
        bottomBar = {
            if (visibleBottomBar) {
                BottomBar(
                    navController = navController
                )
            }
        }
    ) { paddingValues ->
        NavigationBuilder(
            modifier = Modifier.padding(paddingValues),
            navController = navController
        )
    }
}