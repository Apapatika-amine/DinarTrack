package com.dinartapp.domain.usecases.impl

import com.dinartapp.domain.TransactionModel
import com.dinartapp.domain.usecases.IncomeUseCase
import java.util.Calendar

class IncomeUseCaseImpl : IncomeUseCase {

    override fun calculateTotalIncome(transactions: List<TransactionModel>): Long {
        return transactions.filter { it.type == TransactionModel.Type.INCOME }
            .sumOf { it.amount }
    }

    override fun calculateMonthlyIncome(
        transactions: List<TransactionModel>,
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
            .filter { it.type == TransactionModel.Type.INCOME && it.date.time in start until end }
            .sumOf { it.amount }
    }

    override fun calculateYearlyIncome(transactions: List<TransactionModel>, year: Int): Long {
        val start = Calendar.getInstance().apply {
            set(year, 0, 1, 0, 0, 0)
            set(Calendar.MILLISECOND, 0)
        }.timeInMillis
        val end = Calendar.getInstance().apply {
            set(year + 1, 0, 1, 0, 0, 0)
            set(Calendar.MILLISECOND, 0)
        }.timeInMillis

        return transactions
            .filter { it.type == TransactionModel.Type.INCOME && it.date.time in start until end }
            .sumOf { it.amount }
    }
}
