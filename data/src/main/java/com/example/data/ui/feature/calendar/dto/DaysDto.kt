package com.example.data.ui.feature.calendar.dto

import com.example.domain.ui.feature.calendar.model.DayItem
import kotlinx.serialization.Serializable

@Serializable
data class DaysDto(
    val date: String,
    val income: Long,
    val expense: Long,
    val net: Long,
    val count: Long
) {
    companion object {
        fun DaysDto.toDayItem(): DayItem =
            DayItem(
                date = date,
                income = income,
                expense = expense,
                net = net,
                count = count
            )
    }
}
