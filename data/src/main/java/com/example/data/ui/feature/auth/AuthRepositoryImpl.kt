package com.example.data.ui.feature.auth

import android.content.SharedPreferences
import com.example.data.ui.feature.auth.datasource.AuthApiServices
import com.example.data.ui.feature.auth.dto.UserDto.Companion.toUser
import com.example.data.ui.feature.auth.dto.request.FingerprintSetupRequest
import com.example.data.ui.feature.auth.dto.request.LoginRequest
import com.example.data.ui.feature.auth.dto.request.SetPinRequest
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
): AuthRepository {
    override suspend fun setPin(pin: String, confirmPin: String): Result<Any?> = runCatching { 
        val response = apiServices.postSetPin(request = SetPinRequest(pin,confirmPin))
    }.fold(
        onSuccess = ,
        onFailure = 
    )

    override suspend fun fingerprintSetup(enabled: Boolean): Result<FingerprintSetup> = runCatching {
        val response = apiServices.postFingerprintSetup(request = FingerprintSetupRequest(enabled))

    }.fold(
        onSuccess = ,
        onFailure =
    )

    override suspend fun fingerprintVerify(email: String): Result<UserFingerprintVerify> = runCatching {

    }.fold(
        onSuccess = ,
        onFailure =
    )


    override suspend fun forgotPassword(email: String): Result<ForgotPassword?> = runCatching {

    }.fold(
        onSuccess = ,
        onFailure =
    )

    override suspend fun login(email: String, password: String): Result<User> = runCatching {
        val response = apiServices.postLogin(LoginRequest(email,password))
        if (response.success){
            tokenProvider.saveToken(response.data.token)

            Result.success(response.data.user.toUser())
        }
    }.fold(
        onSuccess = {  it },
        onFailure =
    )

    override suspend fun me(): Result<UserMe> = runCatching {

    }.fold(
        onSuccess = ,
        onFailure =
    )

    override suspend fun register(
        name: String,
        email: String,
        password: String,
        confirmPassword: String,
        dateOfBirth: String,
        username: String
    ): Result<User> = runCatching {

    }.fold(
        onSuccess = ,
        onFailure =
    )


    override suspend fun resetPassword(
        token: String,
        newPassword: String,
        confirmNewPassword: String
    ): Result<Any?> = runCatching {

    }.fold(
        onSuccess = ,
        onFailure =
    )

    override suspend fun social(
        provider: String,
        providerId: String,
        name: String,
        email: String
    ): Result<UserSocial> = runCatching {

    }.fold(
        onSuccess = ,
        onFailure =
    )


    override suspend fun updatePin(
        currentPin: String,
        newPin: String,
        confirmPin: String
    ): Result<Any> = runCatching {

    }.fold(
        onSuccess = ,
        onFailure =
    )


    override suspend fun verifyPin(email: String, pin: String): Result<VerifyPin> = runCatching {

    }.fold(
        onSuccess = ,
        onFailure =
    )
}