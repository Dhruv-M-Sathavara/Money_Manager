package com.example.moneymanager.data.model

data class Transaction(
    val id: String = "",
    val type: String = "",
    val amount: Double = 0.0,
    val category: String = "",
    val account: String = "",
    val note: String = "",
    val date: Long = System.currentTimeMillis()
)
