package com.coforge.task.core.common

sealed interface AppError {
    data object Network : AppError
    data class Server(val code: Int) : AppError
    data object NotFound : AppError
    data object Unknown : AppError
}
