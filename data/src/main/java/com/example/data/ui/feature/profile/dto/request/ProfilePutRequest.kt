package com.example.data.ui.feature.profile.dto.request

import kotlinx.serialization.SerialName

data class ProfilePutRequest(
    val name: String? = null,
    val username: String? = null,
    val phone: String? = null,
    val email: String? = null,
    @SerialName("avatar_url") val avatarUrl: String? = null,
    val currency: String? = null,
    @SerialName("monthly_budget") val monthlyBudget: Long? = null,
    @SerialName("date_of_birth") val dateOfBirth: String? = null
)
