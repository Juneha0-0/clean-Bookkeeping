package com.example.myapplication.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.model.AppData
import com.example.myapplication.data.model.Category
import com.example.myapplication.data.model.Transaction
import com.example.myapplication.data.model.TransactionType
import com.example.myapplication.data.repository.LocalDataRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.Calendar

class ExpenseViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = LocalDataRepository(application)
    
    private val _appData = MutableStateFlow(AppData())
    val appData: StateFlow<AppData> = _appData.asStateFlow()
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    
    init {
        loadData()
    }
    
    fun loadData() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                _appData.value = repository.loadData()
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun addTransaction(transaction: Transaction) {
        viewModelScope.launch {
            repository.addTransaction(transaction)
            loadData()
        }
    }
    
    fun updateTransaction(transaction: Transaction) {
        viewModelScope.launch {
            repository.updateTransaction(transaction)
            loadData()
        }
    }
    
    fun deleteTransaction(transactionId: String) {
        viewModelScope.launch {
            repository.deleteTransaction(transactionId)
            loadData()
        }
    }
    
    fun addCategory(category: Category) {
        viewModelScope.launch {
            repository.addCategory(category)
            loadData()
        }
    }
    
    fun updateCategory(category: Category) {
        viewModelScope.launch {
            repository.updateCategory(category)
            loadData()
        }
    }
    
    fun deleteCategory(categoryId: String) {
        viewModelScope.launch {
            repository.deleteCategory(categoryId)
            loadData()
        }
    }
    
    fun getTransactionsByMonth(year: Int, month: Int): List<Transaction> {
        val calendar = Calendar.getInstance()
        return _appData.value.transactions.filter { transaction ->
            calendar.timeInMillis = transaction.date
            calendar.get(Calendar.YEAR) == year && calendar.get(Calendar.MONTH) == month
        }
    }
    
    fun getTotalIncome(transactions: List<Transaction>): Double {
        return transactions.filter { it.type == TransactionType.INCOME }
            .sumOf { it.amount }
    }
    
    fun getTotalExpense(transactions: List<Transaction>): Double {
        return transactions.filter { it.type == TransactionType.EXPENSE }
            .sumOf { it.amount }
    }
    
    fun getBalance(transactions: List<Transaction>): Double {
        return getTotalIncome(transactions) - getTotalExpense(transactions)
    }
    
    suspend fun exportData(): String {
        return repository.exportToJson()
    }
    
    fun importData(jsonString: String) {
        viewModelScope.launch {
            val success = repository.importFromJson(jsonString)
            if (success) {
                loadData()
            }
        }
    }
}
