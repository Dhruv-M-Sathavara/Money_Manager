package com.example.moneymanager.VModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.moneymanager.Data.Model.Transaction


class TransactionViewModel : ViewModel() {

    var transactions by mutableStateOf(
        listOf(
            Transaction("Salary", 25000.0, "income"),
            Transaction("Food", 1200.0, "expense"),
            Transaction("Travel", 800.0, "expense")
        )
    )
        private set

    val totalIncome: Double
        get() = transactions
            .filter { it.type == "income" }
            .sumOf { it.amount }

    val totalExpense: Double
        get() = transactions
            .filter { it.type == "expense" }
            .sumOf { it.amount }

    val totalBalance: Double
        get() = totalIncome - totalExpense
}
