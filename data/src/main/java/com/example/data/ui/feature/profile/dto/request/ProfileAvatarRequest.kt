package com.example.data.ui.feature.profile.dto.request

import kotlinx.serialization.SerialName

data class ProfileAvatarRequest(
    @SerialName("avatar_url") val avatarUrl: String
)
