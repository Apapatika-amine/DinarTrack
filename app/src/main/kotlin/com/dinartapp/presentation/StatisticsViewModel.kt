package com.dinartapp.presentation

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.dinartapp.data.AppDatabase
import com.dinartapp.domain.TransactionModel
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

data class CategoryStat(
    val category: String,
    val amount: Long,
    val percent: Float
)

data class StatisticsUiState(
    val loading: Boolean = true,
    val error: String? = null,
    val month: Int = 0,
    val year: Int = 0,
    val income: Long = 0,
    val expenses: Long = 0,
    val balance: Long = 0,
    val incomeByCategory: List<CategoryStat> = emptyList(),
    val expenseByCategory: List<CategoryStat> = emptyList()
)

class StatisticsViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = AppDatabase.getInstance(application).transactionDao()

    private val incomeUseCase = IncomeUseCaseImpl()
    private val expenseUseCase = ExpenseUseCaseImpl()
    private val statisticsUseCase = StatisticsUseCaseImpl()

    private val _uiState = MutableStateFlow(StatisticsUiState())
    val uiState: StateFlow<StatisticsUiState> = _uiState.asStateFlow()

    init {
        refreshData()
    }

    fun refreshData() {
        viewModelScope.launch {
            _uiState.update { it.copy(loading = true, error = null) }
            try {
                val transactions = dao.getAllTransactions().first()
                val models = transactions.map { it.toDomain() }

                val calendar = Calendar.getInstance()
                val month = calendar.get(Calendar.MONTH) + 1
                val year = calendar.get(Calendar.YEAR)

                val income = incomeUseCase.calculateMonthlyIncome(models, month, year)
                val expenses = expenseUseCase.calculateMonthlyExpenses(models, month, year)
                val balance = statisticsUseCase.calculateBalance(income, expenses)

                _uiState.value = StatisticsUiState(
                    loading = false,
                    month = month,
                    year = year,
                    income = income,
                    expenses = expenses,
                    balance = balance,
                    incomeByCategory = categoryStats(models, month, year, TransactionModel.Type.INCOME),
                    expenseByCategory = categoryStats(models, month, year, TransactionModel.Type.EXPENSE)
                )
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(loading = false, error = e.message ?: "Failed to load statistics")
                }
            }
        }
    }

    private fun categoryStats(
        transactions: List<TransactionModel>,
        month: Int,
        year: Int,
        type: TransactionModel.Type
    ): List<CategoryStat> {
        val filtered = transactions.filter { t ->
            t.type == type && isInMonth(t.date.time, month, year)
        }
        val byCategory = filtered.groupBy { it.category }
            .mapValues { (_, items) -> items.sumOf { it.amount } }
        val total = byCategory.values.sum()
        return byCategory
            .map { (category, amount) ->
                CategoryStat(
                    category = category,
                    amount = amount,
                    percent = if (total > 0) (amount * 100f / total) else 0f
                )
            }
            .sortedByDescending { it.amount }
    }
}
