package com.example.myapplication.data.repository

import android.content.Context
import com.example.myapplication.data.model.AppData
import com.example.myapplication.data.model.Category
import com.example.myapplication.data.model.Transaction
import com.example.myapplication.data.model.TransactionType
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.util.UUID

class LocalDataRepository(private val context: Context) {
    private val gson: Gson = GsonBuilder().setPrettyPrinting().create()
    private val dataFile = File(context.filesDir, "expense_data.json")
    
    suspend fun loadData(): AppData = withContext(Dispatchers.IO) {
        try {
            if (dataFile.exists()) {
                val jsonString = dataFile.readText()
                gson.fromJson(jsonString, AppData::class.java)
            } else {
                // 返回預設資料，包含預設分類
                val defaultData = AppData(
                    transactions = emptyList(),
                    categories = getDefaultCategories()
                )
                saveData(defaultData)
                defaultData
            }
        } catch (e: Exception) {
            e.printStackTrace()
            AppData(categories = getDefaultCategories())
        }
    }
    
    suspend fun saveData(data: AppData) = withContext(Dispatchers.IO) {
        try {
            val jsonString = gson.toJson(data.copy(lastModified = System.currentTimeMillis()))
            dataFile.writeText(jsonString)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
    
    suspend fun addTransaction(transaction: Transaction) {
        val currentData = loadData()
        val updatedData = currentData.copy(
            transactions = currentData.transactions + transaction
        )
        saveData(updatedData)
    }
    
    suspend fun updateTransaction(transaction: Transaction) {
        val currentData = loadData()
        val updatedTransactions = currentData.transactions.map {
            if (it.id == transaction.id) transaction else it
        }
        saveData(currentData.copy(transactions = updatedTransactions))
    }
    
    suspend fun deleteTransaction(transactionId: String) {
        val currentData = loadData()
        val updatedTransactions = currentData.transactions.filter { it.id != transactionId }
        saveData(currentData.copy(transactions = updatedTransactions))
    }
    
    suspend fun addCategory(category: Category) {
        val currentData = loadData()
        val updatedData = currentData.copy(
            categories = currentData.categories + category
        )
        saveData(updatedData)
    }
    
    suspend fun updateCategory(category: Category) {
        val currentData = loadData()
        val updatedCategories = currentData.categories.map {
            if (it.id == category.id) category else it
        }
        saveData(currentData.copy(categories = updatedCategories))
    }
    
    suspend fun deleteCategory(categoryId: String) {
        val currentData = loadData()
        val updatedCategories = currentData.categories.filter { it.id != categoryId }
        saveData(currentData.copy(categories = updatedCategories))
    }
    
    suspend fun exportToJson(): String = withContext(Dispatchers.IO) {
        dataFile.readText()
    }
    
    suspend fun importFromJson(jsonString: String) = withContext(Dispatchers.IO) {
        try {
            val data = gson.fromJson(jsonString, AppData::class.java)
            saveData(data)
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }
    
    private fun getDefaultCategories(): List<Category> {
        return listOf(
            // 支出分類
            Category(UUID.randomUUID().toString(), "餐飲", "restaurant", "#FF6B6B", TransactionType.EXPENSE),
            Category(UUID.randomUUID().toString(), "交通", "directions_car", "#4ECDC4", TransactionType.EXPENSE),
            Category(UUID.randomUUID().toString(), "購物", "shopping_bag", "#95E1D3", TransactionType.EXPENSE),
            Category(UUID.randomUUID().toString(), "娛樂", "movie", "#F38181", TransactionType.EXPENSE),
            Category(UUID.randomUUID().toString(), "醫療", "local_hospital", "#AA96DA", TransactionType.EXPENSE),
            Category(UUID.randomUUID().toString(), "教育", "school", "#FCBAD3", TransactionType.EXPENSE),
            Category(UUID.randomUUID().toString(), "居家", "home", "#A8D8EA", TransactionType.EXPENSE),
            Category(UUID.randomUUID().toString(), "其他", "more_horiz", "#FFD93D", TransactionType.EXPENSE),
            
            // 收入分類
            Category(UUID.randomUUID().toString(), "薪資", "account_balance_wallet", "#6BCF7F", TransactionType.INCOME),
            Category(UUID.randomUUID().toString(), "獎金", "card_giftcard", "#4D96FF", TransactionType.INCOME),
            Category(UUID.randomUUID().toString(), "投資", "trending_up", "#FFB84D", TransactionType.INCOME),
            Category(UUID.randomUUID().toString(), "其他收入", "attach_money", "#A0E7E5", TransactionType.INCOME)
        )
    }
}
