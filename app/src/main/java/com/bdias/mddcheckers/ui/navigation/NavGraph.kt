package com.bdias.mddcheckers.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.bdias.mddcheckers.ui.about.AboutScreen
import com.bdias.mddcheckers.ui.home.HomeScreen

@Composable
fun MddCheckersNavHost() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = HomeRoute) {
        composable<HomeRoute> {
            HomeScreen(
                onPlayClick = { navController.navigate(GameSetupRoute) },
                onFamiliesClick = { navController.navigate(CatalogRoute) },
                onSettingsClick = { navController.navigate(SettingsRoute) },
                onAboutClick = { navController.navigate(AboutRoute) }
            )
        }
        composable<OnboardingRoute> {
            // TODO: Story 2.1
        }
        composable<SettingsRoute> {
            // TODO: Story 2.3
        }
        composable<CatalogRoute> {
            // TODO: Story 3.2
        }
        composable<GameSetupRoute> {
            // TODO: Story 4.1
        }
        composable<GameRoute> {
            // TODO: Story 5.1
        }
        composable<AboutRoute> {
            AboutScreen(onBackClick = { navController.popBackStack() })
        }
    }
}
