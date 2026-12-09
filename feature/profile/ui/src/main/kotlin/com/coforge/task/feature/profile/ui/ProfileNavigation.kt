package com.coforge.task.feature.profile.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable

@Serializable
data object ProfileDestination

fun NavGraphBuilder.profileScreen(onLoggedOut: () -> Unit) {
    composable<ProfileDestination> {
        ProfileRoute(onLoggedOut = onLoggedOut)
    }
}

@Composable
internal fun ProfileRoute(
    onLoggedOut: () -> Unit,
    viewModel: ProfileViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val latestOnLoggedOut by rememberUpdatedState(onLoggedOut)

    LaunchedEffect(viewModel) {
        viewModel.effects.collect { effect ->
            when (effect) {
                ProfileEffect.LoggedOut -> latestOnLoggedOut()
            }
        }
    }

    ProfileScreen(state = state, onIntent = viewModel::onIntent)
}
