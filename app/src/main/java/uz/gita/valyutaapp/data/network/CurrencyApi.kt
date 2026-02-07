package uz.gita.valyutaapp.data.network

import retrofit2.Response
import retrofit2.http.GET
import uz.gita.valyutaapp.data.model.CurrencyResponse

interface CurrencyApi {
    @GET("uz/arkhiv-kursov-valyut/json/")
    suspend fun getCurrencies(): Response<List<CurrencyResponse>>
}
