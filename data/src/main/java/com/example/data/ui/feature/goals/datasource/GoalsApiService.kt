package com.example.data.ui.feature.goals.datasource

import com.example.data.ui.feature.goals.dto.GoalsDto
import com.example.data.ui.feature.goals.dto.request.CreateGoalsRequest
import com.example.data.ui.feature.goals.dto.request.GoalsContributeRequest
import com.example.data.ui.network.annotation.WithAuthorization
import com.example.domain.ui.utils.PagedResponse
import com.example.domain.ui.utils.PagedResponseNull
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface GoalsApiService {

    @WithAuthorization
    @GET("goals")
    fun getGoals(): PagedResponse<List<GoalsDto>>

    @WithAuthorization
    @POST("goals")
    fun postGoals(@Body request: CreateGoalsRequest): PagedResponse<GoalsDto>

    @WithAuthorization
    @PUT("goals/{id}")
    fun putGoals(
        @Path("id") id: Int,
        @Body request: CreateGoalsRequest
    )

    @WithAuthorization
    @DELETE("goals/{id}")
    fun deleteGoals(@Path("id") id: Int): PagedResponseNull<Nothing?>

    @WithAuthorization
    @POST("goals/{id}/contribute")
    fun postGoalsContribute(
        @Path("id") id: Int,
        @Body request: GoalsContributeRequest
    ): PagedResponse<GoalsDto>

}