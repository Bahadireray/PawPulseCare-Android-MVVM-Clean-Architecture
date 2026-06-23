package com.example.pawpulsecare.core.error

import com.google.gson.JsonParseException
import retrofit2.HttpException
import java.io.IOException

object ErrorMapper {
    fun map(throwable: Throwable): AppError = when (throwable) {
        is NoConnectionException, is IOException -> AppError.Network()
        is PetNotFoundException -> AppError.NotFound()
        is PermissionDeniedException -> AppError.Permission()
        is HttpException -> if (throwable.code() == 404) AppError.NotFound() else AppError.Unexpected()
        is JsonParseException -> AppError.Unexpected()
        else -> AppError.Unexpected()
    }
}
