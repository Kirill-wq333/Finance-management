package com.example.domain.ui.feature.goals.model

data class Goal(
    val id: Long,
    val userId: Long,
    val name: String,
    val icon: String,
    val targetAmount: Long,
    val currentAmount: Long,
    val deadline: String,
    val createdAt: String,
    val percent: Long
)
