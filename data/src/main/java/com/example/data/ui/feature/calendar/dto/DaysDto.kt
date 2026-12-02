package com.example.data.ui.feature.calendar.dto

import kotlinx.serialization.Serializable

@Serializable
data class DaysDto(
    val date: String,
    val income: Long,
    val expense: Long,
    val net: Long,
    val count: Long
)
