package com.example.data.ui.feature.goals

import com.example.data.ui.feature.goals.datasource.GoalsApiService
import com.example.data.ui.feature.goals.dto.GoalsDto.Companion.toGoal
import com.example.data.ui.feature.goals.dto.request.CreateGoalsRequest
import com.example.data.ui.feature.goals.dto.request.GoalsContributeRequest
import com.example.domain.ui.feature.goals.model.Goal
import com.example.domain.ui.feature.goals.repository.GoalsRepository
import javax.inject.Inject

class GoalsRepositoryImpl @Inject constructor(
    private val apiService: GoalsApiService
) : GoalsRepository {

    override suspend fun list(): Result<List<Goal>> = runCatching {
        val response = apiService.getGoals()
        if (!response.success) error(response.message)
        response.data.map { it.toGoal() }
    }

    override suspend fun create(
        name: String?,
        targetAmount: Long?,
        icon: String?,
        currentAmount: Long?,
        deadline: String?
    ): Result<Goal> = runCatching {
        val response = apiService.postGoals(
            CreateGoalsRequest(
                name = name,
                targetAmount = targetAmount,
                icon = icon,
                currentAmount = currentAmount,
                deadline = deadline
            )
        )
        if (!response.success) error(response.message)
        response.data.toGoal()
    }

    override suspend fun update(
        id: Long,
        name: String?,
        targetAmount: Long?,
        icon: String?,
        currentAmount: Long?,
        deadline: String?
    ): Result<Goal> = runCatching {
        apiService.putGoals(
            id.toInt(),
            CreateGoalsRequest(
                name = name,
                targetAmount = targetAmount,
                icon = icon,
                currentAmount = currentAmount,
                deadline = deadline
            )
        )
        // putGoals has no return type — re-fetch via GET
        val list = apiService.getGoals()
        if (!list.success) error(list.message)
        list.data.firstOrNull { it.id.toLong() == id }?.toGoal()
            ?: error("Updated goal $id not found")
    }

    override suspend fun delete(id: Long): Result<Any?> = runCatching {
        val response = apiService.deleteGoals(id.toInt())
        if (!response.success) error(response.message)
        response.data
    }

    override suspend fun contribute(id: Long, amount: Long): Result<Goal> = runCatching {
        val response = apiService.postGoalsContribute(
            id.toInt(),
            GoalsContributeRequest(amount)
        )
        if (!response.success) error(response.message)
        response.data.toGoal()
    }
}
