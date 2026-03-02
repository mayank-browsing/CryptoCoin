package `in`.clean.casample_1.presentation.coinsScreen

import `in`.clean.casample_1.domain.model.Coin

data class CoinsListingState(
    val isLoading: Boolean = false,
    val data: List<Coin> = emptyList(),
    val error: String = ""
)