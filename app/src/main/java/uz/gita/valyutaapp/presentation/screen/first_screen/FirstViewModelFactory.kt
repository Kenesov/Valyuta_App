package uz.gita.valyutaapp.presentation.screen.first_screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import uz.gita.valyutaapp.data.network.ApiClient
import uz.gita.valyutaapp.data.repository.CurrencyRepositoryImpl
import uz.gita.valyutaapp.domain.usecase.GetCurrenciesUseCase

class FirstViewModelFactory : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val api = ApiClient.currencyApi
        val repository = CurrencyRepositoryImpl(api)
        val useCase = GetCurrenciesUseCase(repository)
        return FirstViewModel(useCase) as T
    }
}
