package com.example.data.ui.feature.profile.datasource

import com.example.data.ui.feature.auth.dto.UserMeDto
import com.example.data.ui.feature.profile.dto.request.ChangePasswordRequest
import com.example.data.ui.feature.profile.dto.request.ProfileAvatarRequest
import com.example.data.ui.feature.profile.dto.request.ProfilePutRequest
import com.example.data.ui.feature.profile.dto.response.ProfileAvatarResponse
import com.example.data.ui.network.annotation.WithAuthorization
import com.example.domain.ui.utils.PagedResponse
import com.example.domain.ui.utils.PagedResponseNull
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT

interface ProfileApiService {

    @WithAuthorization
    @GET("profile")
    fun getProfile(): PagedResponse<UserMeDto>

    @WithAuthorization
    @PUT("profile")
    fun putProfile(@Body request: ProfilePutRequest)

    @WithAuthorization
    @POST("profile/change-password")
    fun postProfile(@Body request: ChangePasswordRequest): PagedResponseNull<Nothing?>

    @WithAuthorization
    @POST("profile/avatar")
    fun postProfileAvatar(@Body request: ProfileAvatarRequest): PagedResponse<ProfileAvatarResponse>
}