package com.example.data.ui.feature.profile.dto.request

import kotlinx.serialization.SerialName

data class ProfilePutRequest(
    val name: String?,
    val username: String?,
    val phone: String?,
    val email: String?,
    @SerialName("avatar_url") val avatarUrl: String?,
    val currency: String?,
    @SerialName("monthly_budget") val monthlyBudget: Int?,
    @SerialName("date_of_birth") val dateOfBirth: String?
)
