package com.dinartapp.domain.usecases

import com.dinartapp.domain.TransactionModel
import java.util.Date

interface ExpenseUseCase {
    fun calculateTotalExpenses(transactions: List<TransactionModel>): Long
    
    fun calculateMonthlyExpenses(transactions: List<TransactionModel>, 
                                month: Int, year: Int): Long
    
    fun calculateYearlyExpenses(transactions: List<TransactionModel>, 
                               year: Int): Long
}
