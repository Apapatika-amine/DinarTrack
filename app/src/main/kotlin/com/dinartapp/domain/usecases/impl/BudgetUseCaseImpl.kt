package com.dinartapp.domain.usecases.impl

import com.dinartapp.domain.BudgetModel
import com.dinartapp.domain.TransactionModel
import com.dinartapp.domain.usecases.BudgetUseCase
import java.util.Calendar

class BudgetUseCaseImpl : BudgetUseCase {

    override fun calculateMonthlyBudget(month: Int, year: Int): BudgetModel {
        return BudgetModel(
            id = 0,
            category = "Default",
            amount = 1000 * 100L,
            month = month,
            year = year
        )
    }

    override fun getBudgetByCategory(category: String, month: Int, year: Int): Long? {
        return null
    }

    override fun calculateCategorySpent(
        transactions: List<TransactionModel>,
        category: String,
        month: Int,
        year: Int
    ): Long {
        val start = Calendar.getInstance().apply {
            set(year, month - 1, 1, 0, 0, 0)
            set(Calendar.MILLISECOND, 0)
        }.timeInMillis
        val end = Calendar.getInstance().apply {
            set(year, month - 1, 1, 0, 0, 0)
            set(Calendar.MILLISECOND, 0)
            add(Calendar.MONTH, 1)
        }.timeInMillis

        return transactions
            .filter {
                it.category == category &&
                    it.type == TransactionModel.Type.EXPENSE &&
                    it.date.time in start until end
            }
            .sumOf { it.amount }
    }

    override fun isWithinBudget(amountSpent: Long, budgetAmount: Long?): Boolean {
        if (budgetAmount == null) return true
        return amountSpent <= budgetAmount
    }

    override fun getCategoryWiseStatistics(
        transactions: List<TransactionModel>,
        month: Int,
        year: Int
    ): Map<String, Double> {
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
            .filter { it.type == TransactionModel.Type.EXPENSE && it.date.time in start until end }
            .forEach { transaction ->
                categoryMap[transaction.category] =
                    (categoryMap[transaction.category] ?: 0L) + transaction.amount
            }

        val totalSpent = categoryMap.values.sum()
        return if (totalSpent > 0) {
            categoryMap.mapValues { (_, amount) -> (amount * 100.0) / totalSpent }
        } else {
            emptyMap()
        }
    }
}
