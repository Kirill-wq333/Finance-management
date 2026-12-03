package com.example.data.ui.feature.profile

import com.example.data.ui.feature.auth.dto.UserMeDto.Companion.toUserMe
import com.example.data.ui.feature.profile.datasource.ProfileApiService
import com.example.data.ui.feature.profile.dto.request.ChangePasswordRequest
import com.example.data.ui.feature.profile.dto.request.ProfileAvatarRequest
import com.example.data.ui.feature.profile.dto.request.ProfilePutRequest
import com.example.data.ui.feature.profile.dto.response.ProfileAvatarResponse.Companion.toProfileAvatarResult
import com.example.domain.ui.feature.auth.model.UserMe
import com.example.domain.ui.feature.profile.model.ProfileAvatarResult
import com.example.domain.ui.feature.profile.repository.ProfileRepository
import javax.inject.Inject

class ProfileRepositoryImpl @Inject constructor(
    private val apiService: ProfileApiService
) : ProfileRepository {

    override suspend fun get(): Result<UserMe> = runCatching {
        val response = apiService.getProfile()
        if (!response.success) error(response.message)
        response.data.toUserMe()
    }

    override suspend fun update(
        name: String?,
        username: String?,
        phone: String?,
        email: String?,
        avatarUrl: String?,
        currency: String?,
        monthlyBudget: Long?,
        dateOfBirth: String?
    ): Result<UserMe> = runCatching {
        apiService.putProfile(
            ProfilePutRequest(
                name = name,
                username = username,
                phone = phone,
                email = email,
                avatarUrl = avatarUrl,
                currency = currency,
                monthlyBudget = monthlyBudget,
                dateOfBirth = dateOfBirth
            )
        )
        // putProfile has no return type — re-fetch via GET
        val response = apiService.getProfile()
        if (!response.success) error(response.message)
        response.data.toUserMe()
    }

    override suspend fun changePassword(
        currentPassword: String,
        newPassword: String,
        confirmNewPassword: String?
    ): Result<Any?> = runCatching {
        val response = apiService.postProfile(
            ChangePasswordRequest(currentPassword, newPassword, confirmNewPassword)
        )
        if (!response.success) error(response.message)
        response.data
    }

    override suspend fun uploadAvatar(avatarUrl: String): Result<ProfileAvatarResult> = runCatching {
        val response = apiService.postProfileAvatar(ProfileAvatarRequest(avatarUrl))
        if (!response.success) error(response.message)
        response.data.toProfileAvatarResult()
    }
}
