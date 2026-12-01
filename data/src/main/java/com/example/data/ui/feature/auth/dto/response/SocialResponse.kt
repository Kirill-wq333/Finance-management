package com.example.data.ui.feature.auth.dto.response

import com.example.data.ui.feature.auth.dto.UserSocialDto

data class SocialResponse(
    val token: String,
    val user: UserSocialDto
)
