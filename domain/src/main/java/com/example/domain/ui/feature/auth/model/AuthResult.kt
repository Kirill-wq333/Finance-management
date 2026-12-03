package com.example.domain.ui.feature.auth.model

data class AuthResult(
    val token: String,
    val user: User
)

data class SocialResult(
    val token: String,
    val user: UserSocial
)

data class FingerprintVerifyResult(
    val token: String,
    val user: UserFingerprintVerify
)
