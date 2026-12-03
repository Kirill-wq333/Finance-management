package com.example.data.ui.feature.analytics.dto

import com.example.domain.ui.feature.analytics.model.WeekItem
import kotlinx.serialization.Serializable

@Serializable
data class WeeksDto(
    val label: String,
    val income: Double,
    val expense: Double,
    val net: Double
) {
    companion object {
        fun WeeksDto.toWeekItem(): WeekItem =
            WeekItem(
                label = label,
                income = income,
                expense = expense,
                net = net
            )
    }
}
