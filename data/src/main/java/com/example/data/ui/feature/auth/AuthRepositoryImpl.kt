package com.example.data.ui.feature.auth

import android.content.SharedPreferences
import com.example.data.ui.feature.auth.datasource.AuthApiServices
import com.example.data.ui.feature.auth.dto.UserMeDto.Companion.toUserMe
import com.example.data.ui.feature.auth.dto.request.FingerprintSetupRequest
import com.example.data.ui.feature.auth.dto.request.FingerprintVerifyRequest
import com.example.data.ui.feature.auth.dto.request.ForgotPasswordRequest
import com.example.data.ui.feature.auth.dto.request.LoginRequest
import com.example.data.ui.feature.auth.dto.request.RegisterRequest
import com.example.data.ui.feature.auth.dto.request.ResetPasswordRequest
import com.example.data.ui.feature.auth.dto.request.SetPinRequest
import com.example.data.ui.feature.auth.dto.request.SocialRequest
import com.example.data.ui.feature.auth.dto.request.UpdatePinRequest
import com.example.data.ui.feature.auth.dto.request.VerifyPinRequest
import com.example.data.ui.feature.auth.dto.response.AuthResponse.Companion.toAuthResult
import com.example.data.ui.feature.auth.dto.response.FingerprintSetupResponse.Companion.toFingerprintSetup
import com.example.data.ui.feature.auth.dto.response.FingerprintVerifyResponse.Companion.toFingerprintVerifyResult
import com.example.data.ui.feature.auth.dto.response.ForgotPasswordResponse.Companion.toForgotPassword
import com.example.data.ui.feature.auth.dto.response.SocialResponse.Companion.toSocialResult
import com.example.data.ui.feature.auth.dto.response.VerifyPinResponse.Companion.toVerifyPin
import com.example.data.ui.storage.preferences.AppPreferencesImpl
import com.example.data.ui.storage.tokenprovider.TokenProvider
import com.example.domain.ui.feature.auth.model.FingerprintSetup
import com.example.domain.ui.feature.auth.model.ForgotPassword
import com.example.domain.ui.feature.auth.model.User
import com.example.domain.ui.feature.auth.model.UserFingerprintVerify
import com.example.domain.ui.feature.auth.model.UserMe
import com.example.domain.ui.feature.auth.model.UserSocial
import com.example.domain.ui.feature.auth.model.VerifyPin
import com.example.domain.ui.feature.auth.repository.AuthRepository
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val apiServices: AuthApiServices,
    private val tokenProvider: TokenProvider,
    private val appPreferences: AppPreferencesImpl,
    private val sharedPreferences: SharedPreferences
) : AuthRepository {

    override suspend fun register(
        name: String,
        email: String,
        password: String,
        confirmPassword: String,
        dateOfBirth: String,
        username: String
    ): Result<User> = runCatching {
        val response = apiServices.postRegister(
            RegisterRequest(
                name = name,
                email = email,
                password = password,
                confirmPassword = confirmPassword,
                dateOfBirth = dateOfBirth,
                username = username
            )
        )
        if (!response.success) error(response.message)
        val result = response.data.toAuthResult()
        tokenProvider.saveToken(result.token)
        result.user
    }

    override suspend fun login(email: String, password: String): Result<User> = runCatching {
        val response = apiServices.postLogin(LoginRequest(email, password))
        if (!response.success) error(response.message)
        val result = response.data.toAuthResult()
        tokenProvider.saveToken(result.token)
        result.user
    }

    override suspend fun social(
        provider: String,
        providerId: String,
        name: String,
        email: String
    ): Result<UserSocial> = runCatching {
        val response = apiServices.postSocial(
            SocialRequest(
                provider = provider,
                providerId = providerId,
                name = name,
                email = email
            )
        )
        if (!response.success) error(response.message)
        val result = response.data.toSocialResult()
        tokenProvider.saveToken(result.token)
        result.user
    }

    override suspend fun verifyPin(email: String, pin: String): Result<VerifyPin> = runCatching {
        val response = apiServices.postVerifyPin(VerifyPinRequest(email, pin))
        if (!response.success) error(response.message)
        response.data.toVerifyPin()
    }

    override suspend fun setPin(pin: String, confirmPin: String): Result<Any?> = runCatching {
        val response = apiServices.postSetPin(SetPinRequest(pin, confirmPin))
        if (!response.success) error(response.message)
        response.data
    }

    override suspend fun updatePin(
        currentPin: String,
        newPin: String,
        confirmPin: String
    ): Result<Any> = runCatching {
        val response = apiServices.putUpdatePin(
            UpdatePinRequest(currentPin, newPin, confirmPin)
        )
        if (!response.success) error(response.message)
        response.data ?: (Unit as Any)
    }

    override suspend fun fingerprintSetup(enabled: Boolean): Result<FingerprintSetup> = runCatching {
        val response = apiServices.postFingerprintSetup(FingerprintSetupRequest(enabled))
        response.toFingerprintSetup()
    }

    override suspend fun fingerprintVerify(email: String): Result<UserFingerprintVerify> = runCatching {
        val response = apiServices.postFingerprintVerify(FingerprintVerifyRequest(email))
        if (!response.success) error(response.message)
        val result = response.data.toFingerprintVerifyResult()
        tokenProvider.saveToken(result.token)
        result.user
    }

    override suspend fun forgotPassword(email: String): Result<ForgotPassword?> = runCatching {
        val response = apiServices.postForgotPassword(ForgotPasswordRequest(email))
        if (!response.success) error(response.message)
        response.data?.toForgotPassword()
    }

    override suspend fun resetPassword(
        token: String,
        newPassword: String,
        confirmNewPassword: String
    ): Result<Any?> = runCatching {
        val response = apiServices.postResetPassword(
            ResetPasswordRequest(token, newPassword, confirmNewPassword)
        )
        if (!response.success) error(response.message)
        response.data
    }

    override suspend fun me(): Result<UserMe> = runCatching {
        val response = apiServices.getMe()
        if (!response.success) error(response.message)
        response.data.toUserMe()
    }
}
