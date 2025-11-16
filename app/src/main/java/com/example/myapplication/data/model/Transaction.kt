package com.example.myapplication.data.model

data class Transaction(
    val id: String,
    val amount: Double,
    val category: Category,
    val type: TransactionType,
    val note: String = "",
    val date: Long,
    val createdAt: Long = System.currentTimeMillis()
)
