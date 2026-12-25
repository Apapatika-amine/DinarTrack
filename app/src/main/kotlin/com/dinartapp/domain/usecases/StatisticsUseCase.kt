package com.dinartapp.domain.usecases

import com.dinartapp.domain.TransactionModel

interface StatisticsUseCase {
    fun calculateBalance(totalIncome: Long, totalExpenses: Long): Long

    fun calculatePercentageOfExpenses(income: Long, expenses: Long): Double?

    fun getCategoryStatistics(
        transactions: List<TransactionModel>,
        month: Int,
        year: Int
    ): Map<String, Long>
}
