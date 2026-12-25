package com.dinartapp.presentation

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.dinartapp.data.AppDatabase
import com.dinartapp.data.TransactionEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class TransactionFilter { ALL, INCOME, EXPENSE }

data class TransactionUiState(
    val loading: Boolean = true,
    val error: String? = null,
    val transactions: List<TransactionEntity> = emptyList(),
    val filter: TransactionFilter = TransactionFilter.ALL
)

class TransactionViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = AppDatabase.getInstance(application).transactionDao()

    private val _uiState = MutableStateFlow(TransactionUiState())
    val uiState: StateFlow<TransactionUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            try {
                dao.getAllTransactions().collect { list ->
                    _uiState.update { it.copy(loading = false, transactions = list, error = null) }
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(loading = false, error = e.message ?: "Failed to load transactions")
                }
            }
        }
    }

    fun setFilter(filter: TransactionFilter) {
        _uiState.update { it.copy(filter = filter) }
    }

    fun addTransaction(
        amount: Long,
        description: String,
        category: String,
        isIncome: Boolean
    ) {
        viewModelScope.launch {
            try {
                dao.insert(
                    TransactionEntity(
                        amount = amount,
                        description = description.ifBlank { category },
                        category = category,
                        type = if (isIncome) 0 else 1,
                        date = System.currentTimeMillis()
                    )
                )
            } catch (e: Exception) {
                _uiState.update { it.copy(error = e.message ?: "Failed to add transaction") }
            }
        }
    }

    fun deleteTransaction(id: Long) {
        viewModelScope.launch {
            try {
                dao.delete(id)
            } catch (e: Exception) {
                _uiState.update { it.copy(error = e.message ?: "Failed to delete transaction") }
            }
        }
    }

    fun refreshData() {
        // The list is backed by a Room Flow and updates automatically.
    }
}
