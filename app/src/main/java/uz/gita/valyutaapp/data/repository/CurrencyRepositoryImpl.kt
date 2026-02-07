package uz.gita.valyutaapp.data.repository

import uz.gita.valyutaapp.data.model.ValyutaUiData
import uz.gita.valyutaapp.data.network.CurrencyApi
import uz.gita.valyutaapp.domain.repository.CurrencyRepository
import uz.gita.valyutaapp.utils.CurrencyFlagUtil

class CurrencyRepositoryImpl(
    private val api: CurrencyApi
) : CurrencyRepository {

    override suspend fun getCurrencies(): Result<List<ValyutaUiData>> {
        return try {
            val response = api.getCurrencies()
            if (response.isSuccessful && response.body() != null) {
                val list = response.body()!!.map { item ->
                    ValyutaUiData(
                        id = item.id,
                        ccy = item.ccy,
                        ccyNmUz = item.ccyNmUz,
                        rate = item.rate,
                        diff = item.diff,
                        date = item.date,
                        nominal = item.nominal,
                        flagUrl = CurrencyFlagUtil.getFlagUrl(item.ccy, 40)
                    )
                }
                Result.success(list)
            } else {
                Result.failure(Exception("Xatolik: ${response.code()} ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
