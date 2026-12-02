package com.example.data.ui.feature.analytics.dto

import kotlinx.serialization.Serializable

@Serializable
data class ByCategoryDto(
    val id: Long,
    val name: String,
    val icon: String,
    val color: String,
    val count: Long,
    val total: Long,
    val percent: Long
)
