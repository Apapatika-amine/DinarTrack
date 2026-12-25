package com.dinartapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "transactions")
data class TransactionEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val amount: Long,
    val description: String,
    val category: String,
    val type: Int, // 0 = INCOME, 1 = EXPENSE
    val date: Long,
    val createdAt: Long = System.currentTimeMillis()
)
