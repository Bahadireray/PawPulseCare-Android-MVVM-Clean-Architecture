package com.example.pawpulsecare.core.error

import com.example.pawpulsecare.R
import com.example.pawpulsecare.core.ui.UiText

sealed class AppError(open val message: UiText) {
    data class Network(override val message: UiText = UiText.Resource(R.string.error_network)) :
        AppError(message)

    data class NotFound(override val message: UiText = UiText.Resource(R.string.error_not_found)) :
        AppError(message)

    data class Permission(override val message: UiText = UiText.Resource(R.string.error_permission)) :
        AppError(message)

    data class Unexpected(override val message: UiText = UiText.Resource(R.string.error_unexpected)) :
        AppError(message)
}

class NoConnectionException : RuntimeException()
class PetNotFoundException : RuntimeException()
class PermissionDeniedException : RuntimeException()
