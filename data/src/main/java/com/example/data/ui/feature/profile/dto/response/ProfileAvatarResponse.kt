package com.example.data.ui.feature.profile.dto.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ProfileAvatarResponse(
    @SerialName("avatar_url") val avatarUrl: String
){
    companion object{

    }
}
