package com.coforge.task.feature.home.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable

@Serializable
data object HomeDestination

@Serializable
data class AccountDetailsDestination(val accountId: String)

fun NavGraphBuilder.homeScreen(onAccountSelected: (String) -> Unit) {
    composable<HomeDestination> {
        HomeRoute(onAccountSelected = onAccountSelected)
    }
}

fun NavGraphBuilder.accountDetailsScreen(onBack: () -> Unit) {
    composable<AccountDetailsDestination> {
        AccountDetailsRoute(onBack = onBack)
    }
}

fun NavController.navigateToAccountDetails(accountId: String) {
    navigate(AccountDetailsDestination(accountId))
}

@Composable
internal fun HomeRoute(
    onAccountSelected: (String) -> Unit,
    viewModel: HomeViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val latestOnSelected by rememberUpdatedState(onAccountSelected)

    LaunchedEffect(viewModel) {
        viewModel.effects.collect { effect ->
            when (effect) {
                is HomeEffect.OpenAccount -> latestOnSelected(effect.accountId)
            }
        }
    }

    HomeScreen(state = state, onIntent = viewModel::onIntent)
}

@Composable
internal fun AccountDetailsRoute(
    onBack: () -> Unit,
    viewModel: AccountDetailsViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val latestOnBack by rememberUpdatedState(onBack)

    LaunchedEffect(viewModel) {
        viewModel.effects.collect { effect ->
            when (effect) {
                AccountDetailsEffect.NavigateBack -> latestOnBack()
            }
        }
    }

    AccountDetailsScreen(state = state, onIntent = viewModel::onIntent)
}
