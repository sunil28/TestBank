package com.coforge.task.feature.payments.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.coforge.task.core.ui.PlaceholderContent
import com.coforge.task.core.ui.ScreenScaffold
import kotlinx.serialization.Serializable

@Serializable
data object PaymentsDestination

fun NavGraphBuilder.paymentsScreen() {
    composable<PaymentsDestination> {
        PaymentsScreen()
    }
}

@Composable
fun PaymentsScreen(modifier: Modifier = Modifier) {
    ScreenScaffold(title = stringResource(R.string.payments_title), modifier = modifier) { padding ->
        PlaceholderContent(
            message = stringResource(R.string.payments_placeholder),
            modifier = Modifier
                .testTag("payments_placeholder")
                .padding(padding),
        )
    }
}
