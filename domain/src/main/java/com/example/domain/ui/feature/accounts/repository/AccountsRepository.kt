package com.example.domain.ui.feature.accounts.repository

import com.example.domain.ui.feature.accounts.model.Account
import com.example.domain.ui.feature.accounts.model.AccountSummary

interface AccountsRepository {
    suspend fun list(): Result<List<Account>>
    suspend fun summary(): Result<AccountSummary>
    suspend fun create(
        name: String,
        type: String?,
        balance: Double?,
        currency: String?
    ): Result<Account>
}
