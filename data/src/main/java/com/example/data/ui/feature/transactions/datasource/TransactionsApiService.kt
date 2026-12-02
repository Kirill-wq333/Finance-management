package com.example.data.ui.feature.transactions.datasource

import com.example.data.ui.feature.categories.TypeCategories
import com.example.data.ui.feature.transactions.dto.TransactionsDto
import com.example.data.ui.feature.transactions.dto.request.CreateTransactionsRequest
import com.example.data.ui.feature.transactions.dto.request.UpdatedTransactionsRequest
import com.example.data.ui.feature.transactions.dto.response.TransactionsResponse
import com.example.data.ui.network.annotation.WithAuthorization
import com.example.domain.ui.utils.PagedResponse
import com.example.domain.ui.utils.PagedResponseNull
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.DELETE
import retrofit2.http.Path
import retrofit2.http.Query

interface TransactionsApiService {

    @WithAuthorization
    @GET("transactions")
    fun getTransactions(
        @Query("type") type: TypeCategories? = null,
        @Query("category_id") categoryId: Long? = null,
        @Query("from") from: String? = null,
        @Query("to") to: String? = null,
        @Query("search") search: String? = null,
        @Query("period") period: String? = null,
        @Query("referenceDate") referenceDate: String? = null,
        @Query("page") page: Long? = null,
        @Query("limit") limit: Long? = null
    ): PagedResponse<TransactionsResponse>

    @WithAuthorization
    @POST("transactions")
    fun postTransactions(@Body request: CreateTransactionsRequest): PagedResponse<TransactionsDto>

    @WithAuthorization
    @GET("transactions/{id}")
    fun getTransaction(@Path("id") id: Int): PagedResponse<TransactionsDto>

    @WithAuthorization
    @PUT("transactions/{id}")
    fun putTransactions(@Path("id") id: Int, @Body request: UpdatedTransactionsRequest): PagedResponse<TransactionsDto>

    @WithAuthorization
    @DELETE("transactions/{id}")
    fun deleteTransactions(@Path("id") id: Int): PagedResponseNull<Nothing?>
}