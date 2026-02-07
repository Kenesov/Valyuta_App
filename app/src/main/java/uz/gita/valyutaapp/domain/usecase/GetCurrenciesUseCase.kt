package uz.gita.valyutaapp.domain.usecase

import uz.gita.valyutaapp.data.model.ValyutaUiData
import uz.gita.valyutaapp.domain.repository.CurrencyRepository

class GetCurrenciesUseCase(
    private val repository: CurrencyRepository
) {
    suspend operator fun invoke(): Result<List<ValyutaUiData>> {
        return repository.getCurrencies()
    }
}
