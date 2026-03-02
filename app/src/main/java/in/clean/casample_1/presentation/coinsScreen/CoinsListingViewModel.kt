package `in`.clean.casample_1.presentation.coinsScreen

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import `in`.clean.casample_1.commons.Resource
import `in`.clean.casample_1.domain.usecase.CoinsListUseCase
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

@HiltViewModel
class CoinsListingViewModel @Inject constructor(
    val coinsListUseCase: CoinsListUseCase
): ViewModel() {

    private val _state = mutableStateOf(CoinsListingState())
    val state: State<CoinsListingState> = _state

    init {
        getCoins()
    }

    fun getCoins() {
        coinsListUseCase().onEach { result ->
            when(result) {
                is Resource.Loading -> {
                    _state.value = CoinsListingState(isLoading = true)
                }
                is Resource.Error -> {
                    _state.value = CoinsListingState(error = result.message)
                }
                is Resource.Success -> {
                    _state.value = CoinsListingState(data = result.data)
                }
            }
        }.launchIn(viewModelScope)
    }
}