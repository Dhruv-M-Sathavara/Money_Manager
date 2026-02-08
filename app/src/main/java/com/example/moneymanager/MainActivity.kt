package com.example.moneymanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.moneymanager.User.component.AppNav
import com.example.moneymanager.VModel.TransactionViewModel
import com.example.moneymanager.ui.theme.MoneyManagerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MoneyManagerTheme {
                val viewModel: TransactionViewModel = viewModel()
                AppNav(viewModel)
            }
        }
    }
}
