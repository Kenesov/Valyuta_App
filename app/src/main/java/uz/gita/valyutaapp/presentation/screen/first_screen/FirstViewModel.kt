package uz.gita.valyutaapp.presentation.screen.first_screen

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import uz.gita.valyutaapp.data.model.ValyutaUiData
import uz.gita.valyutaapp.domain.usecase.GetCurrenciesUseCase

class FirstViewModel(private val getCurrenciesUseCase: GetCurrenciesUseCase) : ViewModel() {
    private val _currencies = MutableLiveData<List<ValyutaUiData>>()
    val currencies: LiveData<List<ValyutaUiData>> = _currencies
    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    private var allCurrencies: List<ValyutaUiData> = emptyList()

    init {
        loadCurrencies()
    }

    fun loadCurrencies() {
        viewModelScope.launch {
            val result = getCurrenciesUseCase()
            result.onSuccess { list ->
                allCurrencies = list
                _currencies.value = list
            }
            result.onFailure { error ->
                _error.value = error.message ?: "xatolik"
            }
        }
    }


}
