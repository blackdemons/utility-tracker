package model

enum class MeterType (val displayName: String){
    WATER("Вода"),
    GAS("Газ"),
    ELECTRICITY("Электричество"),
    INTERNET_MOBILE("Интернет (мобильный)"),
    INTERNET_CABLE("Интернет (кабельный)");

    companion object {
        fun fromInput(input: String): MeterType? = when (input.lowercase().trim()) {
            "вода", "water", "1"                      -> WATER
            "газ", "gas", "2"                         -> GAS
            "электричество", "electricity", "свет", "3" -> ELECTRICITY
            "интернет мобильный", "internet_mobile", "4" -> INTERNET_MOBILE
            "интернет кабельный", "internet_cable", "5"  -> INTERNET_CABLE
            else -> null
        }
    }
}