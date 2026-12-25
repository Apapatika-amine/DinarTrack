package com.dinartapp.domain

import java.util.Date

data class BudgetModel(
    val id: Long,
    val category: String,
    val amount: Long,
    val month: Int,
    val year: Int,
    val dateCreated: Date = Date()
) {
    companion object {
        fun fromEntity(
            entityId: Long,
            category: String,
            amount: Long,
            month: Int,
            year: Int
        ): BudgetModel {
            return BudgetModel(
                id = entityId,
                category = category,
                amount = amount,
                month = month,
                year = year,
                dateCreated = Date()
            )
        }
    }
}
