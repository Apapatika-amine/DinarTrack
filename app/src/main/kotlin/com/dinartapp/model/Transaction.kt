package com.dinartapp.model

import java.text.SimpleDateFormat
import java.util.*

data class Transaction(
    val id: Long,
    val amount: Long,
    val description: String,
    val category: String,
    val type: Type,
    val date: Date
) {
    enum class Type {
        INCOME,
        EXPENSE
    }
    
    fun getFormattedAmount(): String {
        val df = SimpleDateFormat("₪#,##0.00", Locale.getDefault())
        return df.format(amount.toDouble() / 100) // Assuming amount is stored as minor units (cents)
    }
    
    fun getFormattedDate(): String {
        val df = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        return df.format(date)
    }
}
