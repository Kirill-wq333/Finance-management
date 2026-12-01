package com.example.data.ui.feature.auth.dto

import com.example.domain.ui.feature.auth.model.User
import com.example.domain.ui.feature.auth.model.UserFingerprintVerify
import com.example.domain.ui.feature.auth.model.UserMe
import com.example.domain.ui.feature.auth.model.UserSocial
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserDto(
    val id: Int,
    @SerialName("public_id")val publicId: String,
    val name: String,
    val username: String,
    val email: String,
    val phone: String,
    @SerialName("avatar_url") val avatarUrl: String,
    val currency: String,
    @SerialName("fingerprint_enabled") val fingerprintEnabled: Boolean,
    @SerialName("date_of_birth") val dateOfBirth: String,
    val createdAt: String
) {
    companion object {
        fun UserDto.toUser(): User =
            User(
                id = id,
                publicId = publicId,
                name = name,
                username = username,
                email = email,
                phone = phone,
                avatarUrl = avatarUrl,
                currency = currency,
                fingerprintEnabled = fingerprintEnabled,
                dateOfBirth = dateOfBirth,
                createdAt = createdAt
            )
    }
}

@Serializable
data class UserMeDto(
    val id: Int,
    @SerialName("public_id")val publicId: String,
    val name: String,
    val username: String,
    val email: String,
    val phone: String,
    @SerialName("avatar_url") val avatarUrl: String,
    @SerialName("monthly_budget")val monthlyBudget: Int,
    val currency: String,
    @SerialName("fingerprint_enabled") val fingerprintEnabled: Boolean,
    @SerialName("date_of_birth") val dateOfBirth: String,
    @SerialName("has_pin")val hasPin: Boolean,
    @SerialName("created_at")val createdAt: String,
    @SerialName("updated_at") val updatedAt: String
){
    companion object{
        fun UserMeDto.toUserMe(): UserMe =
            UserMe(
                id = id,
                publicId = publicId,
                name = name,
                username = username,
                email = email,
                phone = phone,
                avatarUrl = avatarUrl,
                monthlyBudget = monthlyBudget,
                currency = currency,
                fingerprintEnabled = fingerprintEnabled,
                dateOfBirth = dateOfBirth,
                hasPin = hasPin,
                createdAt = createdAt,
                updatedAt = updatedAt
            )
    }
}

@Serializable
data class UserSocialDto(
    val id: Int,
    val name: String,
    val email: String,
    @SerialName("avatar_url") val avatarUrl: String,
    @SerialName("fingerprint_enabled") val fingerprintEnabled: Boolean,
){
    companion object{
        fun UserSocialDto.toUserSocial(): UserSocial =
            UserSocial(
                id = id,
                name = name,
                email = email,
                avatarUrl = avatarUrl,
                fingerprintEnabled = fingerprintEnabled
            )
    }
}

@Serializable
data class UserFingerprintVerifyDto(
    val id: Int,
    val name: String,
    val email: String
){
    companion object{
        fun UserFingerprintVerifyDto.toUserFingerprintVerify(): UserFingerprintVerify =
            UserFingerprintVerify(
                id = id,
                name = name,
                email = email
            )
    }
}
