package com.example.data.ui.feature.profile.dto.request

data class ChangePasswordRequest(
    val currentPassword: String,
    val newPassword: String,
    val confirmNewPassword: String? = null
)
