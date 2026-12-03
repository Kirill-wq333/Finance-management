package com.example.data.ui.feature.settings.dto.response

import com.example.domain.ui.feature.settings.model.DeleteRequestResult

data class DeleteRequestResponse(
    val requestId: Int,
    val message: String,
    val warnings: List<String>
) {
    companion object {
        fun DeleteRequestResponse.toDeleteRequestResult(): DeleteRequestResult =
            DeleteRequestResult(
                requestId = requestId.toLong(),
                message = message,
                warnings = warnings
            )
    }
}
