package com.example.myapplication.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object AddTransaction : Screen("add_transaction")
    object EditTransaction : Screen("edit_transaction/{transactionId}") {
        fun createRoute(transactionId: String) = "edit_transaction/$transactionId"
    }
    object Statistics : Screen("statistics")
    object Categories : Screen("categories")
    object Settings : Screen("settings")
}
