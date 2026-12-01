package com.example.data.ui.feature.categories.datasource

import com.example.data.ui.feature.categories.TypeCategories
import com.example.data.ui.feature.categories.dto.request.CreateCategoriesRequest
import com.example.data.ui.feature.categories.dto.CategoriesDto
import com.example.data.ui.feature.categories.dto.response.CategoriesTransactionsResponse
import com.example.domain.ui.utils.PagedResponse
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface CategoriesApiService {

    @GET("categories")
    fun getCategories(@Query("type") type: TypeCategories?): Call<PagedResponse<List<CategoriesDto>>>

    @POST("categories")
    fun postCategories(@Body request: CreateCategoriesRequest): Call<PagedResponse<CategoriesDto>>

    @PUT("categories/:id")
    fun putCategories(@Body request: CreateCategoriesRequest, @Path("id") id: Int)

    @DELETE("categories/:id")
    fun deleteCategories(@Path("id") id: Int): Call<PagedResponse<Nothing?>>

    @GET("categories/:id/transactions")
    fun getCategoriesTransactions(@Path("id") id: Int): Call<PagedResponse<CategoriesTransactionsResponse>>

}