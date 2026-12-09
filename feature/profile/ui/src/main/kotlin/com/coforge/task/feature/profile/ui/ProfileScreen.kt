package com.coforge.task.feature.profile.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.coforge.task.core.ui.ErrorContent
import com.coforge.task.core.ui.LoadingContent
import com.coforge.task.core.ui.ScreenScaffold
import com.coforge.task.core.ui.asMessage
import com.coforge.task.feature.customer.domain.Customer

object ProfileTestTags {
    const val Info = "profile_info"
    const val Logout = "profile_logout"
}

@Composable
fun ProfileScreen(
    state: ProfileState,
    onIntent: (ProfileIntent) -> Unit,
    modifier: Modifier = Modifier,
) {
    ScreenScaffold(title = stringResource(R.string.profile_title), modifier = modifier) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
        ) {
            val customer = state.customer
            val error = state.error
            Column(Modifier.weight(1f)) {
                when {
                    state.isLoading -> LoadingContent()
                    error != null -> ErrorContent(
                        message = error.asMessage(),
                        onRetry = { onIntent(ProfileIntent.Retry) },
                    )
                    customer != null -> CustomerInfo(customer)
                    else -> Unit
                }
            }
            OutlinedButton(
                onClick = { onIntent(ProfileIntent.LogoutClicked) },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag(ProfileTestTags.Logout),
            ) {
                Text(stringResource(R.string.profile_logout))
            }
        }
    }
}

@Composable
private fun CustomerInfo(customer: Customer) {
    Column(Modifier.testTag(ProfileTestTags.Info)) {
        InfoRow(stringResource(R.string.profile_name), customer.name)
        InfoRow(stringResource(R.string.profile_username), customer.username)
        InfoRow(stringResource(R.string.profile_email), customer.email)
    }
}

@Composable
private fun InfoRow(label: String, value: String) {
    Column(Modifier.padding(vertical = 8.dp)) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Text(text = value, style = MaterialTheme.typography.titleLarge)
    }
}
