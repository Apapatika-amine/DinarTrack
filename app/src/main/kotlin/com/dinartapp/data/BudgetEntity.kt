package com.dinartapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "budgets")
data class BudgetEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val category: String,
    val amount: Long,
    val month: Int, // 1-12
    val year: Int,
    val createdAt: Long = System.currentTimeMillis()
)
