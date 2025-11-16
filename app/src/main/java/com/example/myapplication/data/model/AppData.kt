package com.example.myapplication.data.model

data class AppData(
    val transactions: List<Transaction> = emptyList(),
    val categories: List<Category> = emptyList(),
    val lastModified: Long = System.currentTimeMillis()
)
