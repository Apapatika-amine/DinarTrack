package com.dinartapp.domain.usecases.impl

import com.dinartapp.domain.TransactionModel
import com.dinartapp.domain.usecases.StatisticsUseCase
import java.util.Calendar

class StatisticsUseCaseImpl : StatisticsUseCase {

    override fun calculateBalance(totalIncome: Long, totalExpenses: Long): Long {
        return totalIncome - totalExpenses
    }

    override fun calculatePercentageOfExpenses(income: Long, expenses: Long): Double? {
        if (income == 0L) return null
        return (expenses * 100.0) / income
    }

    override fun getCategoryStatistics(
        transactions: List<TransactionModel>,
        month: Int,
        year: Int
    ): Map<String, Long> {
        val start = Calendar.getInstance().apply {
            set(year, month - 1, 1, 0, 0, 0)
            set(Calendar.MILLISECOND, 0)
        }.timeInMillis
        val end = Calendar.getInstance().apply {
            set(year, month - 1, 1, 0, 0, 0)
            set(Calendar.MILLISECOND, 0)
            add(Calendar.MONTH, 1)
        }.timeInMillis

        val categoryMap = mutableMapOf<String, Long>()
        transactions
            .filter { it.date.time in start until end }
            .forEach { transaction ->
                categoryMap[transaction.category] =
                    (categoryMap[transaction.category] ?: 0L) + transaction.amount
            }
        return categoryMap
    }
}
