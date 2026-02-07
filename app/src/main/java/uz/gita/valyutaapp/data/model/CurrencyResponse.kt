package uz.gita.valyutaapp.data.model

import com.google.gson.annotations.SerializedName

data class CurrencyResponse(
    @SerializedName("id")
    val id: Int,
    @SerializedName("Code")
    val code: String,
    @SerializedName("Ccy")
    val ccy: String,
    @SerializedName("CcyNm_RU")
    val ccyNmRu: String,
    @SerializedName("CcyNm_UZ")
    val ccyNmUz: String,
    @SerializedName("CcyNm_UZC")
    val ccyNmUzc: String,
    @SerializedName("CcyNm_EN")
    val ccyNmEn: String,
    @SerializedName("Nominal")
    val nominal: String,
    @SerializedName("Rate")
    val rate: String,
    @SerializedName("Diff")
    val diff: String,
    @SerializedName("Date")
    val date: String
)
