package com.example.domain.ui.feature.accounts.interactor

import com.example.domain.ui.feature.accounts.model.Account
import com.example.domain.ui.feature.accounts.model.AccountSummary
import com.example.domain.ui.feature.accounts.repository.AccountsRepository
import javax.inject.Inject

class AccountsInteractor @Inject constructor(
    private val accountsRepository: AccountsRepository
) {
    suspend fun list(): Result<List<Account>> = accountsRepository.list()

    suspend fun summary(): Result<AccountSummary> = accountsRepository.summary()

    suspend fun create(
        name: String,
        type: String?,
        balance: Double?,
        currency: String?
    ): Result<Account> = accountsRepository.create(name, type, balance, currency)
}
