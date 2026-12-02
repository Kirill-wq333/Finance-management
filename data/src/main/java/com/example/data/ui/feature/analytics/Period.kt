package com.example.data.ui.feature.analytics

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
enum class Period {
    @SerialName("daily") DAY,
    @SerialName("weekly") WEEK,
    @SerialName("monthly") MONTH,
    @SerialName("yearly") YEAR
}