package com.example.domain.ui.feature.auth.model

import kotlinx.serialization.InternalSerializationApi
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


data class User(
    val id: Int,
    val publicId: String,
    val name: String,
    val username: String,
    val email: String,
    val phone: String,
    val avatarUrl: String,
    val currency: String,
    val fingerprintEnabled: Boolean,
    val dateOfBirth: String,
    val createdAt: String
)

data class UserMe(
    val id: Int,
    val publicId: String,
    val name: String,
    val username: String,
    val email: String,
    val phone: String,
    val avatarUrl: String,
    val monthlyBudget: Int,
    val currency: String,
    val fingerprintEnabled: Boolean,
    val dateOfBirth: String,
    val hasPin: Boolean,
    val createdAt: String,
    val updatedAt: String
)

data class UserSocial(
    val id: Int,
    val name: String,
    val email: String,
    val avatarUrl: String,
    val fingerprintEnabled: Boolean,
)

data class UserFingerprintVerify(
    val id: Int,
    val name: String,
    val email: String
)

data class VerifyPin(
    val token: String
)

data class FingerprintSetup(
    val fingerprintEnabled: Boolean
)

data class ForgotPassword(
    val resetToken: String,
    val message: String
)