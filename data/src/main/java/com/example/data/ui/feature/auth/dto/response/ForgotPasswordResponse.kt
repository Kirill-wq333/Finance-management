package com.example.data.ui.feature.auth.dto.response

data class ForgotPasswordResponse(
    val resetToken: String,
    val message: String
)