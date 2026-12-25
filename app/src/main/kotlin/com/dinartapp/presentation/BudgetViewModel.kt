package com.dinartapp.presentation

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.dinartapp.data.AppDatabase
import com.dinartapp.data.BudgetEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.Calendar

data class BudgetRow(
    val budget: BudgetEntity,
    val spent: Long
) {
    val progress: Float
        get() = if (budget.amount > 0) {
            (spent.toFloat() / budget.amount).coerceIn(0f, 1f)
        } else {
            0f
        }

    val isOverBudget: Boolean
        get() = budget.amount > 0 && spent > budget.amount
}

data class BudgetUiState(
    val loading: Boolean = true,
    val error: String? = null,
    val budgets: List<BudgetRow> = emptyList()
) {
    val totalAllocated: Long get() = budgets.sumOf { it.budget.amount }
    val totalSpent: Long get() = budgets.sumOf { it.spent }
    val remaining: Long get() = totalAllocated - totalSpent
}

class BudgetViewModel(application: Application) : AndroidViewModel(application) {

    private val db = AppDatabase.getInstance(application)
    private val budgetDao = db.budgetDao()
    private val transactionDao = db.transactionDao()

    private val _uiState = MutableStateFlow(BudgetUiState())
    val uiState: StateFlow<BudgetUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            combine(
                budgetDao.getAllBudgets(),
                transactionDao.getAllTransactions()
            ) { budgets, transactions ->
                val rows = budgets.map { budget ->
                    val spent = transactions
                        .filter { t ->
                            t.type == 1 &&
                                t.category.equals(budget.category, ignoreCase = true) &&
                                isInMonth(t.date, budget.month, budget.year)
                        }
                        .sumOf { it.amount }
                    BudgetRow(budget, spent)
                }
                BudgetUiState(loading = false, budgets = rows)
            }.catch { e ->
                emit(BudgetUiState(loading = false, error = e.message ?: "Failed to load budgets"))
            }.collect { state ->
                _uiState.value = state
            }
        }
    }

    fun addBudget(category: String, amount: Long, month: Int, year: Int) {
        viewModelScope.launch {
            try {
                budgetDao.insert(
                    BudgetEntity(
                        category = category,
                        amount = amount,
                        month = month,
                        year = year
                    )
                )
            } catch (e: Exception) {
                _uiState.update { it.copy(error = e.message ?: "Failed to add budget") }
            }
        }
    }

    fun addBudgetForCurrentMonth(category: String, amount: Long) {
        val cal = Calendar.getInstance()
        addBudget(category, amount, cal.get(Calendar.MONTH) + 1, cal.get(Calendar.YEAR))
    }

    fun deleteBudget(id: Long) {
        viewModelScope.launch {
            try {
                budgetDao.delete(id)
            } catch (e: Exception) {
                _uiState.update { it.copy(error = e.message ?: "Failed to delete budget") }
            }
        }
    }

    fun refreshData() {
        // Backed by Room Flows; nothing to do.
    }
}
