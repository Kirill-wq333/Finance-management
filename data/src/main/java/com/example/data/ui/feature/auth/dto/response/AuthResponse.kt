package com.example.data.ui.feature.auth.dto.response

import com.example.data.ui.feature.auth.dto.UserDto

data class AuthResponse(
    val token: String,
    val user: UserDto
)