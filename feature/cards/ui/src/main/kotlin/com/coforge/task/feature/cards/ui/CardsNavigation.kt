package com.coforge.task.feature.cards.ui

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
data object CardsDestination

fun NavGraphBuilder.cardsScreen() {
    composable<CardsDestination> {
        CardsScreen()
    }
}

@Composable
fun CardsScreen(modifier: Modifier = Modifier) {
    ScreenScaffold(title = stringResource(R.string.cards_title), modifier = modifier) { padding ->
        PlaceholderContent(
            message = stringResource(R.string.cards_placeholder),
            modifier = Modifier
                .testTag("cards_placeholder")
                .padding(padding),
        )
    }
}
