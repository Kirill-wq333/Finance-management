package com.example.domain.ui.feature.goals.repository

import com.example.domain.ui.feature.goals.model.Goal

interface GoalsRepository {
    suspend fun list(): Result<List<Goal>>
    suspend fun create(
        name: String?,
        targetAmount: Long?,
        icon: String?,
        currentAmount: Long?,
        deadline: String?
    ): Result<Goal>
    suspend fun update(
        id: Long,
        name: String?,
        targetAmount: Long?,
        icon: String?,
        currentAmount: Long?,
        deadline: String?
    ): Result<Goal>
    suspend fun delete(id: Long): Result<Any?>
    suspend fun contribute(id: Long, amount: Long): Result<Goal>
}
