package uz.gita.valyutaapp.utils

object CurrencyFlagUtil {

    fun getFlagUrl(ccy: String, size: Int = 40): String {
        val code = when (ccy.uppercase()) {
            "EUR" -> "eu"
            "XDR" -> "un"
            else -> ccy.take(2).lowercase()
        }
        return "https://flagcdn.com/w$size/$code.png"
    }
}