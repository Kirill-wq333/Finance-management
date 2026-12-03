package com.example.data.ui.feature.auth.dto.response

import com.example.data.ui.feature.auth.dto.UserDto
import com.example.data.ui.feature.auth.dto.UserDto.Companion.toUser
import com.example.domain.ui.feature.auth.model.AuthResult

data class AuthResponse(
    val token: String,
    val user: UserDto
) {
    companion object {
        fun AuthResponse.toAuthResult(): AuthResult =
            AuthResult(
                token = token,
                user = user.toUser()
            )
    }
}
