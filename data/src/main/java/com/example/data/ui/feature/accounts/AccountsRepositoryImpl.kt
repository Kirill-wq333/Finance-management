package com.example.data.ui.feature.accounts

import com.example.data.ui.feature.accounts.datasource.AccountsApiSource
import com.example.data.ui.feature.accounts.dto.AccountsDto.Companion.toAccount
import com.example.data.ui.feature.accounts.dto.request.AccountsRequest
import com.example.data.ui.feature.accounts.dto.response.AccountsSummaryResponse.Companion.toAccountSummary
import com.example.domain.ui.feature.accounts.model.Account
import com.example.domain.ui.feature.accounts.model.AccountSummary
import com.example.domain.ui.feature.accounts.repository.AccountsRepository
import javax.inject.Inject

class AccountsRepositoryImpl @Inject constructor(
    private val apiService: AccountsApiSource
) : AccountsRepository {

    override suspend fun list(): Result<List<Account>> = runCatching {
        val response = apiService.getAccounts()
        if (!response.success) error(response.message)
        response.data.map { it.toAccount() }
    }

    override suspend fun summary(): Result<AccountSummary> = runCatching {
        val response = apiService.getAccountsSummary()
        if (!response.success) error(response.message)
        response.data.toAccountSummary()
    }

    override suspend fun create(
        name: String,
        type: String?,
        balance: Double?,
        currency: String?
    ): Result<Account> = runCatching {
        val response = apiService.postAccounts(
            AccountsRequest(name, type, balance, currency)
        )
        if (!response.success) error(response.message)
        response.data.toAccount()
    }
}
