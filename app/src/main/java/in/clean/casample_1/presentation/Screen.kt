package `in`.clean.casample_1.presentation

import kotlinx.serialization.Serializable

@Serializable
sealed class Screen {

    @Serializable
    object CoinsListingScreen: Screen()

    @Serializable
    data class CoinDetailsScreen(val coinId: String): Screen()

}