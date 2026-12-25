package com.dinartapp.domain.usecases

import com.dinartapp.domain.TransactionModel
import java.util.Date

interface IncomeUseCase {
    fun calculateTotalIncome(transactions: List<TransactionModel>): Long
    
    fun calculateMonthlyIncome(transactions: List<TransactionModel>, 
                              month: Int, year: Int): Long
    
    fun calculateYearlyIncome(transactions: List<TransactionModel>, 
                             year: Int): Long
}
