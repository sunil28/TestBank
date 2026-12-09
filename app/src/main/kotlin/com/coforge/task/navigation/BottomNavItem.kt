package com.coforge.task.navigation

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.graphics.vector.ImageVector
import com.coforge.task.R
import com.coforge.task.feature.cards.ui.CardsDestination
import com.coforge.task.feature.home.ui.HomeDestination
import com.coforge.task.feature.payments.ui.PaymentsDestination
import com.coforge.task.feature.profile.ui.ProfileDestination

enum class BottomNavItem(
    val route: Any,
    @StringRes val label: Int,
    val icon: ImageVector,
) {
    Home(HomeDestination, R.string.nav_home, Icons.Filled.Home),
    Payments(PaymentsDestination, R.string.nav_payments, Icons.Filled.AccountBalanceWallet),
    Cards(CardsDestination, R.string.nav_cards, Icons.Filled.CreditCard),
    Profile(ProfileDestination, R.string.nav_profile, Icons.Filled.Person),
}
