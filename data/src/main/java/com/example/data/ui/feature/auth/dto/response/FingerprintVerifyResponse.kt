package com.example.data.ui.feature.auth.dto.response

import com.example.data.ui.feature.auth.dto.UserFingerprintVerifyDto
import com.example.data.ui.feature.auth.dto.UserFingerprintVerifyDto.Companion.toUserFingerprintVerify
import com.example.domain.ui.feature.auth.model.FingerprintVerifyResult

data class FingerprintVerifyResponse(
    val token: String,
    val user: UserFingerprintVerifyDto
) {
    companion object {
        fun FingerprintVerifyResponse.toFingerprintVerifyResult(): FingerprintVerifyResult =
            FingerprintVerifyResult(
                token = token,
                user = user.toUserFingerprintVerify()
            )
    }
}
