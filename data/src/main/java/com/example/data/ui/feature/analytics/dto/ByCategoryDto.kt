package com.example.data.ui.feature.analytics.dto

import com.example.domain.ui.feature.analytics.model.CategoryStat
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
) {
    companion object {
        fun ByCategoryDto.toCategoryStat(): CategoryStat =
            CategoryStat(
                id = id,
                name = name,
                icon = icon,
                color = color,
                count = count,
                total = total,
                percent = percent
            )
    }
}
