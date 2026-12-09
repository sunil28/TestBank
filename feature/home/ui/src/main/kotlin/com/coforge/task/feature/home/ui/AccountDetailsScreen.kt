package com.coforge.task.feature.home.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.coforge.task.core.common.AppError
import com.coforge.task.core.ui.ErrorContent
import com.coforge.task.core.ui.LoadingContent
import com.coforge.task.core.ui.ScreenScaffold
import com.coforge.task.core.ui.asMessage
import com.coforge.task.core.ui.format
import com.coforge.task.feature.home.domain.Account

object AccountDetailsTestTags {
    const val Content = "account_details_content"
}

@Composable
fun AccountDetailsScreen(
    state: AccountDetailsState,
    onIntent: (AccountDetailsIntent) -> Unit,
    modifier: Modifier = Modifier,
) {
    ScreenScaffold(
        title = stringResource(R.string.account_details_title),
        onBack = { onIntent(AccountDetailsIntent.BackClicked) },
        modifier = modifier,
    ) { padding ->
        val account = state.account
        when {
            state.isLoading -> LoadingContent(Modifier.padding(padding))
            account == null -> ErrorContent(
                message = AppError.NotFound.asMessage(),
                modifier = Modifier.padding(padding),
            )
            else -> AccountDetailsContent(account, Modifier.padding(padding))
        }
    }
}

@Composable
private fun AccountDetailsContent(account: Account, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp)
            .testTag(AccountDetailsTestTags.Content),
    ) {
        DetailRow(stringResource(R.string.account_details_type), accountTypeLabel(account.type))
        DetailRow(stringResource(R.string.account_details_number), account.maskedNumber)
        DetailRow(stringResource(R.string.account_details_balance), account.balance.format())
    }
}

@Composable
private fun DetailRow(label: String, value: String) {
    Column(Modifier.padding(vertical = 8.dp)) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Text(text = value, style = MaterialTheme.typography.titleLarge)
    }
}
