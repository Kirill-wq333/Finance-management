package com.example.data.ui.feature.auth.dto.response

import com.example.data.ui.feature.auth.dto.UserSocialDto
import com.example.data.ui.feature.auth.dto.UserSocialDto.Companion.toUserSocial
import com.example.domain.ui.feature.auth.model.SocialResult

data class SocialResponse(
    val token: String,
    val user: UserSocialDto
) {
    companion object {
        fun SocialResponse.toSocialResult(): SocialResult =
            SocialResult(
                token = token,
                user = user.toUserSocial()
            )
    }
}
