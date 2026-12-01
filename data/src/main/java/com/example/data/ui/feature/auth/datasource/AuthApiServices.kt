package com.example.data.ui.feature.auth.datasource

import com.example.data.ui.feature.auth.dto.UserMeDto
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
import com.example.data.ui.feature.auth.dto.response.AuthResponse
import com.example.data.ui.feature.auth.dto.response.FingerprintSetupResponse
import com.example.data.ui.feature.auth.dto.response.FingerprintVerifyResponse
import com.example.data.ui.feature.auth.dto.response.ForgotPasswordResponse
import com.example.data.ui.feature.auth.dto.response.SocialResponse
import com.example.data.ui.feature.auth.dto.response.VerifyPinResponse
import com.example.data.ui.network.annotation.WithAuthorization
import com.example.domain.ui.utils.PagedResponse
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT

interface AuthApiServices {

    @POST("auth/register")
    suspend fun postRegister(@Body request: RegisterRequest): Call<PagedResponse<AuthResponse>>

    @POST("auth/login")
    suspend fun postLogin(@Body request: LoginRequest): Call<PagedResponse<AuthResponse>>

    @POST("auth/social")
    suspend fun postSocial(@Body request: SocialRequest): Call<PagedResponse<SocialResponse>>

    @POST("auth/verify-pin")
    suspend fun postVerifyPin(@Body request: VerifyPinRequest): Call<PagedResponse<VerifyPinResponse>>

    @POST("auth/fingerprint/verify")
    suspend fun postFingerprintVerify(@Body request: FingerprintVerifyRequest): Call<PagedResponse<FingerprintVerifyResponse>>

    @POST("auth/forgot-password")
    suspend fun postForgotPassword(@Body request: ForgotPasswordRequest): Call<PagedResponse<ForgotPasswordResponse>>

    @POST("auth/reset-password")
    suspend fun postResetPassword(@Body request: ResetPasswordRequest): Call<PagedResponse<Nothing?>>

    @WithAuthorization
    @POST("auth/set-pin")
    suspend fun postSetPin(@Body request: SetPinRequest): Call<PagedResponse<Nothing?>>

    @WithAuthorization
    @PUT("auth/update-pin")
    suspend fun putUpdatePin(@Body request: UpdatePinRequest): Call<PagedResponse<Nothing?>>

    @WithAuthorization
    @POST("auth/fingerprint/setup")
    suspend fun postFingerprintSetup(@Body request: FingerprintSetupRequest): FingerprintSetupResponse

    @WithAuthorization
    @GET("auth/me")
    suspend fun getMe(): Call<PagedResponse<UserMeDto>>

}