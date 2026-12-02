package com.example.data.ui.feature.auth.dto.response

import com.example.domain.ui.feature.auth.model.VerifyPin
import kotlinx.serialization.Serializable

@Serializable
data class VerifyPinResponse(
    val token: String
){
    companion object{
        fun VerifyPinResponse.toVerifyPin(): VerifyPin =
            VerifyPin(
                token = token
            )
    }
}
