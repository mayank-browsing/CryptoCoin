package `in`.clean.casample_1.data.remote

import `in`.clean.casample_1.commons.ApiEndPoints
import `in`.clean.casample_1.data.remote.dto.CoinDetailDto
import `in`.clean.casample_1.data.remote.dto.CoinDto
import retrofit2.http.GET
import retrofit2.http.Path

interface PaprikaApiClient {

    @GET(ApiEndPoints.COINS)
    suspend fun getCoins(): List<CoinDto>

    @GET(ApiEndPoints.COIN_DETAILS)
    suspend fun getCoinDetailsForId(@Path("coinId") coinId: String): CoinDetailDto

}