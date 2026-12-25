package com.dinartapp.presentation.data

import java.util.Date

data class TransactionUiModel(
    val id: Long,
    val amount: Long,
    val description: String,
    val category: String,
    val type: Type,
    val date: Date,
    val createdAt: Date = Date()
) {
    enum class Type(val label: Int) {
        INCOME(1),
        EXPENSE(2)
    }
}
