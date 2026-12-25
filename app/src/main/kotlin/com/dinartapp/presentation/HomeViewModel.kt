package com.dinartapp.presentation

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.dinartapp.data.AppDatabase
import com.dinartapp.data.BudgetEntity
import com.dinartapp.data.TransactionEntity
import com.dinartapp.domain.usecases.impl.ExpenseUseCaseImpl
import com.dinartapp.domain.usecases.impl.IncomeUseCaseImpl
import com.dinartapp.domain.usecases.impl.StatisticsUseCaseImpl
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.Calendar

data class HomeUiState(
    val loading: Boolean = true,
    val error: String? = null,
    val totalBalance: Long = 0,
    val totalIncome: Long = 0,
    val totalExpenses: Long = 0,
    val monthlyIncome: Long = 0,
    val monthlyExpenses: Long = 0,
    val transactionsCount: Int = 0,
    val budgets: List<BudgetEntity> = emptyList(),
    val recentTransactions: List<TransactionEntity> = emptyList()
)

class HomeViewModel(application: Application) : AndroidViewModel(application) {

    private val db = AppDatabase.getInstance(application)
    private val transactionDao = db.transactionDao()
    private val budgetDao = db.budgetDao()

    private val incomeUseCase = IncomeUseCaseImpl()
    private val expenseUseCase = ExpenseUseCaseImpl()
    private val statisticsUseCase = StatisticsUseCaseImpl()

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        refreshData()
    }

    fun refreshData() {
        viewModelScope.launch {
            _uiState.update { it.copy(loading = true, error = null) }
            try {
                val transactions = transactionDao.getAllTransactions().first()
                val budgets = budgetDao.getAllBudgets().first()
                val models = transactions.map { it.toDomain() }

                val calendar = Calendar.getInstance()
                val month = calendar.get(Calendar.MONTH) + 1
                val year = calendar.get(Calendar.YEAR)

                val totalIncome = incomeUseCase.calculateTotalIncome(models)
                val totalExpenses = expenseUseCase.calculateTotalExpenses(models)

                _uiState.value = HomeUiState(
                    loading = false,
                    totalBalance = statisticsUseCase.calculateBalance(totalIncome, totalExpenses),
                    totalIncome = totalIncome,
                    totalExpenses = totalExpenses,
                    monthlyIncome = incomeUseCase.calculateMonthlyIncome(models, month, year),
                    monthlyExpenses = expenseUseCase.calculateMonthlyExpenses(models, month, year),
                    transactionsCount = transactions.size,
                    budgets = budgets,
                    recentTransactions = transactions.take(5)
                )
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(loading = false, error = e.message ?: "Failed to load data")
                }
            }
        }
    }
}
