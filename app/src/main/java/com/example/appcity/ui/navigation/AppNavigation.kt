package com.example.appcity.ui.navigation

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.appcity.ui.components.AppCityBottomAppBar
import com.example.appcity.ui.components.AppCityNavigationRail
import com.example.appcity.ui.components.AppCityTopAppBar
import com.example.appcity.ui.utils.CitiesContentType
import com.example.appcity.ui.utils.CitiesNavigationType

@Composable
fun AppNavigation(
    windowSize: WindowWidthSizeClass,
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
) {
    // Obter entrada atual da pilha de navegação para saber em qual tela estamos
    val backStackEntry by navController.currentBackStackEntryAsState()
    // Identificar a tela atual baseada na rota
    val currentRoute = backStackEntry?.destination?.route ?: "cities_root"

    val navigationState = remember(currentRoute) {
        object {
            val isTopLevel = currentRoute in listOf(
                AppNavigationScreen.Cities.name,
                AppNavigationScreen.Favorites.name,
                AppNavigationScreen.Profile.name
            )
            val screen = when {
                currentRoute.startsWith(AppNavigationScreen.Recommendations.name) -> AppNavigationScreen.Recommendations
                currentRoute.startsWith(AppNavigationScreen.RecommendationDetails.name) -> AppNavigationScreen.RecommendationDetails
                currentRoute == AppNavigationScreen.Profile.name -> AppNavigationScreen.Profile
                currentRoute == AppNavigationScreen.Favorites.name -> AppNavigationScreen.Favorites
                else -> AppNavigationScreen.Cities
            }
        }
    }

    val navigationType: CitiesNavigationType = when (windowSize) {
        WindowWidthSizeClass.Compact -> CitiesNavigationType.BOTTOM_NAVIGATION
        else -> CitiesNavigationType.NAVIGATION_RAIL
    }

    Row(modifier = Modifier.fillMaxSize()) {
        val showRail = (navigationType == CitiesNavigationType.NAVIGATION_RAIL &&
                (navigationState.isTopLevel || windowSize == WindowWidthSizeClass.Expanded))

        if (showRail) {
            AppCityNavigationRail(
                currentRoute,
                onTabSelected = { navItem ->
                    navController.navigate(navItem.route) {
                        if (navItem.route != currentRoute) {
                            // Evita empilhar a mesma tela várias vezes
                            popUpTo(navController.graph.startDestinationId) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        } else {
                            navController.popBackStack(navItem.route, inclusive = false)
                        }
                    }
                }
            )
        }

        Scaffold(
            topBar = {
                AppCityTopAppBar(
                    currentScreenTitle = navigationState.screen.title,
                    canNavigateBack = navController.previousBackStackEntry != null && !navigationState.isTopLevel,
                    navigateUp = { navController.navigateUp() }
                )
            },
            bottomBar = {
                if (navigationType == CitiesNavigationType.BOTTOM_NAVIGATION && navigationState.isTopLevel) {
                    AppCityBottomAppBar(
                        currentRoute,
                        onTabSelected = { navItem ->
                            if (navItem.route != currentRoute) {
                                navController.navigate(navItem.route) {
                                    popUpTo(navController.graph.startDestinationId) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            } else {
                                navController.popBackStack(navItem.route, inclusive = false)
                            }
                        }
                    )
                }
            }
        ) { innerPadding ->
            val contentType = if (windowSize == WindowWidthSizeClass.Expanded)
                CitiesContentType.LIST_AND_RECOMMENDATIONS else CitiesContentType.LIST_ONLY
            AppNavHost(
                navController,
                windowSize,
                contentType,
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}
