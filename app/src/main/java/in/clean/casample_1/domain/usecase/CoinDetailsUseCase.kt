package `in`.clean.casample_1.domain.usecase

import `in`.clean.casample_1.commons.Resource
import `in`.clean.casample_1.data.repository.HandledApiException
import `in`.clean.casample_1.domain.model.CoinDetails
import `in`.clean.casample_1.domain.repository.CoinsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class CoinDetailsUseCase @Inject constructor(
    val repository: CoinsRepository
) {

    operator fun invoke(coinId: String): Flow<Resource<CoinDetails>> = flow {
        try {
            emit(Resource.Loading())
            val result = repository.getCoinDetails(coinId)
            emit(Resource.Success(result))
        } catch (e: HandledApiException) {
            emit(Resource.Error(e.message.orEmpty()))
        }
    }

}