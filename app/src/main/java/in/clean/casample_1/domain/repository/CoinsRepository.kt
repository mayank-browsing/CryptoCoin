package `in`.clean.casample_1.domain.repository

import `in`.clean.casample_1.domain.model.Coin
import `in`.clean.casample_1.domain.model.CoinDetails

interface CoinsRepository {

    suspend fun getCoins(): List<Coin>

    suspend fun getCoinDetails(coinId: String): CoinDetails

}