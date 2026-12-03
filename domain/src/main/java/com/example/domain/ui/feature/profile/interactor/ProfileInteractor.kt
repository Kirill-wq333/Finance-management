package com.example.domain.ui.feature.profile.interactor

import com.example.domain.ui.feature.auth.model.UserMe
import com.example.domain.ui.feature.profile.model.ProfileAvatarResult
import com.example.domain.ui.feature.profile.repository.ProfileRepository
import javax.inject.Inject

class ProfileInteractor @Inject constructor(
    private val profileRepository: ProfileRepository
) {
    suspend fun get(): Result<UserMe> = profileRepository.get()

    suspend fun update(
        name: String?,
        username: String?,
        phone: String?,
        email: String?,
        avatarUrl: String?,
        currency: String?,
        monthlyBudget: Long?,
        dateOfBirth: String?
    ): Result<UserMe> =
        profileRepository.update(
            name, username, phone, email, avatarUrl, currency, monthlyBudget, dateOfBirth
        )

    suspend fun changePassword(
        currentPassword: String,
        newPassword: String,
        confirmNewPassword: String?
    ): Result<Any?> =
        profileRepository.changePassword(currentPassword, newPassword, confirmNewPassword)

    suspend fun uploadAvatar(avatarUrl: String): Result<ProfileAvatarResult> =
        profileRepository.uploadAvatar(avatarUrl)
}
