package com.example.domain.ui.feature.auth.interactor

import com.example.domain.ui.feature.auth.model.FingerprintSetup
import com.example.domain.ui.feature.auth.model.ForgotPassword
import com.example.domain.ui.feature.auth.model.User
import com.example.domain.ui.feature.auth.model.UserFingerprintVerify
import com.example.domain.ui.feature.auth.model.UserMe
import com.example.domain.ui.feature.auth.model.UserSocial
import com.example.domain.ui.feature.auth.model.VerifyPin
import com.example.domain.ui.feature.auth.repository.AuthRepository
import javax.inject.Inject

class AuthInteractor @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend fun register(
        name: String,
        email: String,
        password: String,
        confirmPassword: String,
        dateOfBirth: String,
        username: String
    ): Result<User> =
        authRepository.register(name, email, password, confirmPassword, dateOfBirth, username)

    suspend fun login(email: String, password: String): Result<User> =
        authRepository.login(email, password)

    suspend fun social(
        provider: String,
        providerId: String,
        name: String,
        email: String
    ): Result<UserSocial> =
        authRepository.social(provider, providerId, name, email)

    suspend fun verifyPin(email: String, pin: String): Result<VerifyPin> =
        authRepository.verifyPin(email, pin)

    suspend fun setPin(pin: String, confirmPin: String): Result<Any?> =
        authRepository.setPin(pin, confirmPin)

    suspend fun updatePin(
        currentPin: String,
        newPin: String,
        confirmPin: String
    ): Result<Any> = authRepository.updatePin(currentPin, newPin, confirmPin)

    suspend fun fingerprintSetup(enabled: Boolean): Result<FingerprintSetup> =
        authRepository.fingerprintSetup(enabled)

    suspend fun fingerprintVerify(email: String): Result<UserFingerprintVerify> =
        authRepository.fingerprintVerify(email)

    suspend fun forgotPassword(email: String): Result<ForgotPassword?> =
        authRepository.forgotPassword(email)

    suspend fun resetPassword(
        token: String,
        newPassword: String,
        confirmNewPassword: String
    ): Result<Any?> = authRepository.resetPassword(token, newPassword, confirmNewPassword)

    suspend fun me(): Result<UserMe> = authRepository.me()
}
