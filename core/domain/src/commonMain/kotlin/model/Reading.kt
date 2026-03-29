package model

data class Reading(
    val id: Int,
    val type: MeterType,
    val value: Double,
    val date: String,
    val note: String = ""
)