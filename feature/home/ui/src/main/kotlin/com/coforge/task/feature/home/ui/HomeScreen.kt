package com.coforge.task.feature.home.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.coforge.task.core.ui.ErrorContent
import com.coforge.task.core.ui.LoadingContent
import com.coforge.task.core.ui.ScreenScaffold
import com.coforge.task.core.ui.asMessage
import com.coforge.task.core.ui.format
import com.coforge.task.feature.customer.domain.Customer
import com.coforge.task.feature.home.domain.Account
import com.coforge.task.feature.home.domain.AccountType

object HomeTestTags {
    const val Welcome = "home_welcome"
    const val AccountList = "home_account_list"
    fun account(id: String) = "home_account_$id"
}

@Composable
internal fun accountTypeLabel(type: AccountType): String = stringResource(
    when (type) {
        AccountType.Current -> R.string.account_type_current
        AccountType.Savings -> R.string.account_type_savings
        AccountType.CreditCard -> R.string.account_type_card
    },
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    state: HomeState,
    onIntent: (HomeIntent) -> Unit,
    modifier: Modifier = Modifier,
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val refreshMessage = state.refreshError?.asMessage()

    LaunchedEffect(refreshMessage) {
        if (refreshMessage != null) {
            snackbarHostState.showSnackbar(refreshMessage)
            onIntent(HomeIntent.RefreshErrorShown)
        }
    }

    ScreenScaffold(
        title = stringResource(R.string.home_title),
        modifier = modifier,
        snackbarHost = { SnackbarHost(snackbarHostState) },
    ) { padding ->
        val customer = state.customer
        val error = state.error
        when {
            state.isLoading -> LoadingContent(Modifier.padding(padding))
            error != null -> ErrorContent(
                message = error.asMessage(),
                onRetry = { onIntent(HomeIntent.Retry) },
                modifier = Modifier.padding(padding),
            )
            customer != null -> PullToRefreshBox(
                isRefreshing = state.isRefreshing,
                onRefresh = { onIntent(HomeIntent.Refresh) },
                modifier = Modifier.padding(padding),
            ) {
                HomeContent(
                    customer = customer,
                    accounts = state.accounts,
                    onAccountClick = { onIntent(HomeIntent.AccountClicked(it)) },
                )
            }
            else -> Unit
        }
    }
}

@Composable
private fun HomeContent(
    customer: Customer,
    accounts: List<Account>,
    onAccountClick: (String) -> Unit,
) {
    LazyColumn(
        modifier = Modifier.testTag(HomeTestTags.AccountList),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item(key = "welcome") {
            Column(Modifier.testTag(HomeTestTags.Welcome)) {
                Text(
                    text = stringResource(R.string.home_welcome, customer.name),
                    style = MaterialTheme.typography.headlineSmall,
                )
                Text(
                    text = stringResource(R.string.home_signed_in_as, customer.username, customer.email),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        item(key = "header") {
            Text(
                text = stringResource(R.string.home_accounts_header),
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.semantics { heading() },
            )
        }
        items(accounts, key = { it.id }) { account ->
            AccountCard(account = account, onClick = { onAccountClick(account.id) })
        }
    }
}

@Composable
private fun AccountCard(account: Account, onClick: () -> Unit) {
    val typeLabel = accountTypeLabel(account.type)
    val balance = account.balance.format()
    val description = stringResource(
        R.string.account_content_description,
        typeLabel,
        account.lastFour,
        balance,
    )
    Card(
        onClick = onClick,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
        modifier = Modifier
            .fillMaxWidth()
            .testTag(HomeTestTags.account(account.id))
            .semantics(mergeDescendants = true) { contentDescription = description },
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(text = typeLabel, style = MaterialTheme.typography.titleMedium)
            Text(text = account.maskedNumber, style = MaterialTheme.typography.bodyMedium)
            Text(
                text = balance,
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(top = 8.dp),
            )
        }
    }
}
