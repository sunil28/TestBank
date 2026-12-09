package com.coforge.task.core.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.coforge.task.core.common.AppError

@Composable
fun AppError.asMessage(): String = when (this) {
    AppError.Network -> stringResource(R.string.error_network)
    is AppError.Server -> stringResource(R.string.error_server, code)
    AppError.NotFound -> stringResource(R.string.error_no_data)
    AppError.Unknown -> stringResource(R.string.error_unknown)
}
