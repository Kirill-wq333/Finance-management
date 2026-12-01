package com.example.data.ui.feature.auth.dto.response

import com.example.data.ui.feature.auth.dto.UserFingerprintVerifyDto


data class FingerprintVerifyResponse(
    val token: String,
    val user: UserFingerprintVerifyDto
)
