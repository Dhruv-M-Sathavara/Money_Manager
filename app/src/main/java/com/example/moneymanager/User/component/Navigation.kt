package com.example.moneymanager.User.component

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.moneymanager.ui.screens.HomeScreen
import com.example.moneymanager.User.component.AddTransactionScreen
import com.example.moneymanager.VModel.TransactionViewModel

@Composable
fun AppNav(viewModel: TransactionViewModel) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("home") {
            HomeScreen(
                viewModel = viewModel,
                onAddClick = {
                    navController.navigate("add")
                }
            )
        }

        composable("add") {
            AddTransactionScreen(
                onBack = { navController.popBackStack() }
            )
        }
    }
}
