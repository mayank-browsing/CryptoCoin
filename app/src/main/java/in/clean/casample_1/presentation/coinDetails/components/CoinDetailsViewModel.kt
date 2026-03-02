package `in`.clean.casample_1.presentation.coinDetails.components

import android.util.Log
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import `in`.clean.casample_1.commons.Constants
import `in`.clean.casample_1.commons.Constants.TAG
import `in`.clean.casample_1.data.repository.HandledApiException
import `in`.clean.casample_1.domain.model.CoinDetails
import `in`.clean.casample_1.domain.repository.CoinsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CoinDetailsViewModel @Inject constructor(
    val repository: CoinsRepository,
    savedStateHandle: SavedStateHandle
): ViewModel() {

    private val _isLoading = mutableStateOf(false)
    val isLoading: State<Boolean> = _isLoading

    private val _coinDetail = mutableStateOf<CoinDetails?>(null)
    val coinDetails: State<CoinDetails?> = _coinDetail

    private val _error = mutableStateOf("")
    val error: State<String> = _error

    init {
        savedStateHandle.get<String>(Constants.COIN_ID)?.let {
            getCoinDetails(coinId = it)
        }
    }

    fun getCoinDetails(coinId: String) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                Log.d(TAG, "getCoinDetails: api call triggered")
                _isLoading.value = true
                val details = repository.getCoinDetails(coinId)
                Log.d(TAG, "getCoinDetails: response received $details")
                _coinDetail.value = details
                _isLoading.value = false
            } catch (e: HandledApiException) {
                _isLoading.value = false
                _error.value = e.message ?: "Some Error Occurred."
            }
        }
    }

}