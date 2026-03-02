package `in`.clean.casample_1.domain.usecase

import `in`.clean.casample_1.commons.Resource
import `in`.clean.casample_1.data.repository.HandledApiException
import `in`.clean.casample_1.domain.model.Coin
import `in`.clean.casample_1.domain.repository.CoinsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class CoinsListUseCase @Inject constructor(
    val repository: CoinsRepository
) {

    operator fun invoke(): Flow<Resource<List<Coin>>> = flow {
        try {
            emit(Resource.Loading())
            val result = repository.getCoins()
            emit(Resource.Success(data = result))
        } catch (e: HandledApiException) {
            emit(Resource.Error(message = e.message.orEmpty()))
        }
    }

}