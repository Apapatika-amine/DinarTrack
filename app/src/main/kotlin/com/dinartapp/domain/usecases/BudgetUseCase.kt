package com.dinartapp.domain.usecases

import com.dinartapp.domain.TransactionModel
import com.dinartapp.domain.BudgetModel
import java.util.Date

interface BudgetUseCase {
    fun calculateMonthlyBudget(month: Int, year: Int): BudgetModel
    
    fun getBudgetByCategory(category: String, month: Int, year: Int): Long?
    
    fun calculateCategorySpent(transactions: List<TransactionModel>, 
                               category: String, month: Int, year: Int): Long
    
    fun isWithinBudget(amountSpent: Long, budgetAmount: Long?): Boolean
    
    fun getCategoryWiseStatistics(transactions: List<TransactionModel>,
                                 month: Int, year: Int): Map<String, Double>
}
