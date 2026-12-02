package com.example.data.ui.feature.auth.dto.response

import com.example.domain.ui.feature.auth.model.ForgotPassword
import kotlinx.serialization.Serializable

@Serializable
data class ForgotPasswordResponse(
    val resetToken: String,
    val message: String
){
    companion object{
        fun ForgotPasswordResponse.toForgotPassword(): ForgotPassword =
            ForgotPassword(
                resetToken = resetToken,
                message = message
            )
    }
}