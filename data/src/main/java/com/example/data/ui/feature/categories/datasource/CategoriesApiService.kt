package com.example.data.ui.feature.categories.datasource

import com.example.data.ui.feature.categories.TypeCategories
import com.example.data.ui.feature.categories.dto.request.CreateCategoriesRequest
import com.example.data.ui.feature.categories.dto.CategoriesDto
import com.example.data.ui.feature.categories.dto.response.CategoriesTransactionsResponse
import com.example.data.ui.network.annotation.WithAuthorization
import com.example.domain.ui.utils.PagedResponse
import com.example.domain.ui.utils.PagedResponseNull
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface CategoriesApiService {

    @WithAuthorization
    @GET("categories")
    fun getCategories(@Query("type") type: TypeCategories?): PagedResponse<List<CategoriesDto>>

    @WithAuthorization
    @POST("categories")
    fun postCategories(@Body request: CreateCategoriesRequest): PagedResponse<CategoriesDto>

    @WithAuthorization
    @PUT("categories/{id}")
    fun putCategories(@Body request: CreateCategoriesRequest, @Path("id") id: Int)

    @WithAuthorization
    @DELETE("categories/{id}")
    fun deleteCategories(@Path("id") id: Int): PagedResponseNull<Nothing?>

    @WithAuthorization
    @GET("categories/{id}/transactions")
    fun getCategoriesTransactions(@Path("id") id: Int): PagedResponse<CategoriesTransactionsResponse>

}