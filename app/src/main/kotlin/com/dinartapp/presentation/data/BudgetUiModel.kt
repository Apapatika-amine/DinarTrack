package com.dinartapp.presentation.data

import java.util.Date

data class BudgetUiModel(
    val id: Long,
    val amount: Long,
    val category: String,
    val month: Int,
    val year: Int,
    val createdAt: Date = Date()
)
