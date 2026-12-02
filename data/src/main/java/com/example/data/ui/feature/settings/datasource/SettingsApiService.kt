package com.example.data.ui.feature.settings.datasource

import com.example.data.ui.feature.settings.dto.SettingsDto
import com.example.data.ui.feature.settings.dto.request.ConfirmRequest
import com.example.data.ui.feature.settings.dto.request.DeleteAccountRequest
import com.example.data.ui.feature.settings.dto.request.DeleteRequest
import com.example.data.ui.feature.settings.dto.request.UpdateSettingsRequest
import com.example.data.ui.feature.settings.dto.response.DeleteRequestResponse
import com.example.data.ui.network.annotation.WithAuthorization
import com.example.domain.ui.utils.PagedResponse
import com.example.domain.ui.utils.PagedResponseNull
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT

interface SettingsApiService {

    @WithAuthorization
    @GET("settings")
    fun getSettings(): PagedResponse<SettingsDto>

    @WithAuthorization
    @PUT("settings")
    fun putSettings(@Body request: UpdateSettingsRequest)

    @WithAuthorization
    @DELETE("settings/account")
    fun deleteSettings(@Body request: DeleteAccountRequest): PagedResponseNull<Nothing?>

    @WithAuthorization
    @POST("settings/account/delete-request")
    fun postDeleteRequest(@Body request: DeleteRequest): PagedResponse<DeleteRequestResponse>

    @WithAuthorization
    @POST("settings/account/confirm")
    fun postAccountConfirm(@Body request: ConfirmRequest): PagedResponseNull<Nothing?>


    @WithAuthorization
    @POST("settings/account/cancel")
    fun postAccountCancel(@Body request: ConfirmRequest): PagedResponseNull<Nothing?>

}