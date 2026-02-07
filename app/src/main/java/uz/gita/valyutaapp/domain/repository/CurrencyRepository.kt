package uz.gita.valyutaapp.domain.repository

import uz.gita.valyutaapp.data.model.ValyutaUiData

interface CurrencyRepository {
    suspend fun getCurrencies(): Result<List<ValyutaUiData>>
}
