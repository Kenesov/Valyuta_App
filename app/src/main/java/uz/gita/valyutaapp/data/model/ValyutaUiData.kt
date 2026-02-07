package uz.gita.valyutaapp.data.model

data class ValyutaUiData(
    val id: Int,
    val ccy: String,
    val ccyNmUz: String,
    val rate: String,
    val diff: String,
    val date: String,
    val nominal: String,
    val flagUrl: String
)
