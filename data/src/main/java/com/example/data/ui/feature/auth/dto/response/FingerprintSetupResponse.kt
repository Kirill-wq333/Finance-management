package com.example.data.ui.feature.auth.dto.response

import com.example.domain.ui.feature.auth.model.FingerprintSetup
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class FingerprintSetupResponse(
    @SerialName("fingerprint_enabled") val fingerprintEnabled: Boolean
){
    companion object{
        fun FingerprintSetupResponse.toFingerprintSetup(): FingerprintSetup =
            FingerprintSetup(
                fingerprintEnabled = fingerprintEnabled
            )
    }
}
