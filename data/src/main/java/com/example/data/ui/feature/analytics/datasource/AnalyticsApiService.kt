package com.example.data.ui.feature.analytics.datasource

import com.example.data.ui.network.annotation.WithAuthorization
import retrofit2.http.GET
import retrofit2.http.Query

interface AnalyticsApiService {

    @WithAuthorization
    @GET("analytics/summary")
    fun getSummary(
        @Query("period") period: String? = null,
        @Query("referenceDate") referenceDate: String? = null
    )

    @WithAuthorization
    @GET("analytics/weekly-chart")


    @WithAuthorization
    @GET("analytics/by-category")


    @WithAuthorization
    @GET("analytics/daily")


    @WithAuthorization
    @GET("analytics/weekly")


    @WithAuthorization
    @GET("analytics/monthly")


    @WithAuthorization
    @GET("analytics/yearly")

}