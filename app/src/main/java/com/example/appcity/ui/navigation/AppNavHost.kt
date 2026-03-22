package com.example.appcity.ui.navigation

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.navigation
import com.example.appcity.R
import com.example.appcity.domain.model.Recommendation
import com.example.appcity.ui.screens.cities_screen.CitiesScreen
import com.example.appcity.ui.screens.favorites_screen.FavoritesScreen
import com.example.appcity.ui.screens.profile_screen.ProfileScreen
import com.example.appcity.ui.screens.recommendation_details_screen.RecommendationDetailsRoute
import com.example.appcity.ui.screens.recommendation_details_screen.RecommendationDetailsScreen
import com.example.appcity.ui.screens.recommendations_screen.RecommendationsRoute
import com.example.appcity.ui.utils.CitiesContentType

enum class AppNavigationScreen(@StringRes val title: Int, val icon: ImageVector? = null) {
    Cities(title = R.string.cities_screen_name),
    Recommendations(title = R.string.city_recommendations_screen_name),
    RecommendationDetails(title = R.string.recommendation_details_screen_name),
    Favorites(title = R.string.favorite_screen, Icons.Default.Star),
    Profile(title = R.string.profile_screen, Icons.Default.Person)
}

// Isso representa apenas o que CLICA na barra
enum class NavigationItem(
    val route: String,
    val icon: ImageVector,
    @StringRes val label: Int
) {
    Cities("cities_root", Icons.Default.LocationOn, R.string.cities_screen_name),
    Favorites("favorites_root", Icons.Default.Star, R.string.favorite_screen),
    Profile(AppNavigationScreen.Profile.name, Icons.Default.Person, R.string.profile_screen)
}

@Composable
fun AppNavHost(
    navController: NavHostController,
    windowSize: WindowWidthSizeClass,
    contentType: CitiesContentType,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = "cities_root",
        modifier = modifier
    ) {
        navigation(startDestination = AppNavigationScreen.Cities.name, route = "cities_root") {
            composable(route = AppNavigationScreen.Cities.name) {
                CitiesScreen(
                    contentType = contentType,
                    onCityClicked = { city ->
                        navController.navigate("${AppNavigationScreen.Recommendations.name}/${city.id}")
                    },
                    onRecommendationClicked = { recommendation ->
                        navController.navigate("${AppNavigationScreen.RecommendationDetails.name}/${recommendation.id}")
                    }
                )
            }
            composable(
                route = "${AppNavigationScreen.Recommendations.name}/{cityId}",
                arguments = listOf(navArgument("cityId") { type = NavType.StringType })
            ) {
                RecommendationsRoute(
                    windowSize = windowSize,
                    onRecommendationClicked = { recommendation ->
                        navController.navigate("${AppNavigationScreen.RecommendationDetails.name}/${recommendation.id}")
                    }
                )
            }
            composable(
                route = "${AppNavigationScreen.RecommendationDetails.name}/{recommendationId}",
                arguments = listOf(navArgument("recommendationId") { type = NavType.StringType })
            ) {
                RecommendationDetailsRoute(
                    windowSize = windowSize
                )
            }
        }

        navigation(
            startDestination = AppNavigationScreen.Favorites.name,
            route = "favorites_root"
        ) {
            composable(route = AppNavigationScreen.Favorites.name) {
                FavoritesScreen(
                    windowSize = windowSize,
                    onRecommendationClicked = { recommendation ->
                        navController.navigate("${AppNavigationScreen.RecommendationDetails.name}/${recommendation.id}")
                    }
                )
            }
            composable(
                route = "${AppNavigationScreen.RecommendationDetails.name}/{recommendationId}",
                arguments = listOf(navArgument("recommendationId") { type = NavType.StringType })
            ) {
                RecommendationDetailsRoute(
                    windowSize = windowSize
                )
            }
        }


        composable(route = AppNavigationScreen.Profile.name) {
            ProfileScreen()
        }
    }
}
