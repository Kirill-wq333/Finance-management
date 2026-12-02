package com.example.data.ui.feature.notifications.datasource

import com.example.data.ui.feature.notifications.dto.response.NotificationResponse
import com.example.data.ui.network.annotation.WithAuthorization
import com.example.domain.ui.utils.PagedResponse
import com.example.domain.ui.utils.PagedResponseNull
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface NotificationApiService {

    @WithAuthorization
    @GET("")
    fun getNotification(@Query("unread") unread: Boolean?): PagedResponse<NotificationResponse>

    @WithAuthorization
    @POST("notifications/{id}/read")
    fun postNotification(@Path("id") id: Int): PagedResponseNull<Nothing?>

    @WithAuthorization
    @POST("notifications/read-all")
    fun postNotifications(): PagedResponseNull<Nothing?>

    @WithAuthorization
    @DELETE("notifications/{id}/")
    fun deleteNotification(@Path("id") id: Int): PagedResponseNull<Nothing?>
}