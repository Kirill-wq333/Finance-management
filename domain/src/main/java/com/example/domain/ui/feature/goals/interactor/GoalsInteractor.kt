package com.example.domain.ui.feature.goals.interactor

import com.example.domain.ui.feature.goals.model.Goal
import com.example.domain.ui.feature.goals.repository.GoalsRepository
import javax.inject.Inject

class GoalsInteractor @Inject constructor(
    private val goalsRepository: GoalsRepository
) {
    suspend fun list(): Result<List<Goal>> = goalsRepository.list()

    suspend fun create(
        name: String?,
        targetAmount: Long?,
        icon: String?,
        currentAmount: Long?,
        deadline: String?
    ): Result<Goal> =
        goalsRepository.create(name, targetAmount, icon, currentAmount, deadline)

    suspend fun update(
        id: Long,
        name: String?,
        targetAmount: Long?,
        icon: String?,
        currentAmount: Long?,
        deadline: String?
    ): Result<Goal> =
        goalsRepository.update(id, name, targetAmount, icon, currentAmount, deadline)

    suspend fun delete(id: Long): Result<Any?> = goalsRepository.delete(id)

    suspend fun contribute(id: Long, amount: Long): Result<Goal> =
        goalsRepository.contribute(id, amount)
}
