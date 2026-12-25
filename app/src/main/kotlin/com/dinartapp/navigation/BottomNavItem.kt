package com.dinartapp.navigation

import com.dinartapp.R

sealed class BottomNavItem(val route: String, val titleRes: Int) {
    object Home : BottomNavItem("home", R.string.nav_home)
    object Transactions : BottomNavItem("transactions", R.string.nav_transactions)
    object Statistics : BottomNavItem("statistics", R.string.nav_statistics)
    object Budgets : BottomNavItem("budgets", R.string.nav_budgets)
    object Settings : BottomNavItem("settings", R.string.nav_settings)
}
