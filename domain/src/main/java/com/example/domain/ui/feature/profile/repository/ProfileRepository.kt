package com.example.domain.ui.feature.profile.repository

import com.example.domain.ui.feature.auth.model.UserMe
import com.example.domain.ui.feature.profile.model.ProfileAvatarResult

interface ProfileRepository {
    suspend fun get(): Result<UserMe>
    suspend fun update(
        name: String?,
        username: String?,
        phone: String?,
        email: String?,
        avatarUrl: String?,
        currency: String?,
        monthlyBudget: Long?,
        dateOfBirth: String?
    ): Result<UserMe>
    suspend fun changePassword(
        currentPassword: String,
        newPassword: String,
        confirmNewPassword: String?
    ): Result<Any?>
    suspend fun uploadAvatar(avatarUrl: String): Result<ProfileAvatarResult>
}
