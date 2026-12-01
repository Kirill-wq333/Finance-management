package com.example.data.ui.feature.accounts.datasource

import com.example.data.ui.feature.accounts.dto.AccountsDto
import com.example.data.ui.feature.accounts.dto.request.AccountsRequest
import com.example.data.ui.feature.accounts.dto.response.AccountsSummaryResponse
import com.example.data.ui.network.annotation.WithAuthorization
import com.example.domain.ui.utils.PagedResponse
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET

interface AccountsApiSource {

    @WithAuthorization
    @GET("accounts/summary")
    fun getAccountsSummary(): Call<PagedResponse<AccountsSummaryResponse>>

    @WithAuthorization
    @GET("accounts")
    fun getAccounts(): Call<PagedResponse<List<AccountsDto>>>

    @WithAuthorization
    @GET("accounts")
    fun postAccounts(@Body request: AccountsRequest): Call<PagedResponse<AccountsDto>>
}