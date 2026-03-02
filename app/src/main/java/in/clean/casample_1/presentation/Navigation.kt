package `in`.clean.casample_1.presentation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHost
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import `in`.clean.casample_1.presentation.coinDetails.components.CoinDetailsScreen
import `in`.clean.casample_1.presentation.coinsScreen.components.CoinListingScreen


@Composable
fun Navigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.CoinsListingScreen
    ) {
        composable<Screen.CoinsListingScreen>() {
            CoinListingScreen(navController)
        }
        composable<Screen.CoinDetailsScreen>() {
            CoinDetailsScreen()
        }
    }

}