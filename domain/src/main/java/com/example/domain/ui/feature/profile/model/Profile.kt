package com.example.domain.ui.feature.profile.model

import com.example.domain.ui.feature.auth.model.UserMe

data class ProfileAvatarResult(
    val avatarUrl: String
)

typealias Profile = UserMe
