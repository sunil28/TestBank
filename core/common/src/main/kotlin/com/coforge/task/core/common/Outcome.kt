package com.coforge.task.core.common

sealed interface Outcome<out T> {
    data class Success<out T>(val data: T) : Outcome<T>
    data class Failure(val error: AppError) : Outcome<Nothing>
}
