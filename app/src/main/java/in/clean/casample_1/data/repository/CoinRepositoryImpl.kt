package `in`.clean.casample_1.data.repository

import android.util.Log
import com.google.gson.JsonParseException
import `in`.clean.casample_1.commons.Constants.TAG
import `in`.clean.casample_1.data.remote.PaprikaApiClient
import `in`.clean.casample_1.data.remote.dto.toCoin
import `in`.clean.casample_1.data.remote.dto.toCoinDetail
import `in`.clean.casample_1.domain.model.Coin
import `in`.clean.casample_1.domain.model.CoinDetails
import `in`.clean.casample_1.domain.repository.CoinsRepository
import java.io.IOException
import javax.inject.Inject

class CoinRepositoryImpl @Inject constructor(
    val apiClient: PaprikaApiClient
): CoinsRepository {

    override suspend fun getCoins(): List<Coin> {
        return safeApiRequest { apiClient.getCoins().map { it.toCoin() } }
    }

    override suspend fun getCoinDetails(coinId: String): CoinDetails {
        return safeApiRequest { apiClient.getCoinDetailsForId(coinId).toCoinDetail() }
    }
}

suspend inline fun <T> safeApiRequest(crossinline block: suspend () -> T): T {
    return try {
        block()
    } catch (e: JsonParseException) {
        Log.d(TAG, "safeApiRequest: errorParsing:: ${e.message}")
        throw HandledApiException("We are unable to process the request at this time. Please try again")
    } catch (e: IOException) {
        Log.d(TAG, "safeApiRequest: ioException:: ${e.message}")
        throw HandledApiException("Unable to process your request as this time. Please check your internet connection.")
    }
}

class HandledApiException(val msg: String?): Exception(msg)