package com.dinartapp.domain

import com.dinartapp.util.DateTimeUtils
import java.util.Date

data class TransactionModel(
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
    
    companion object {
        fun fromEntity(entityId: Long, amount: Long, description: String, 
                      category: String, type: Type, timestamp: Long): TransactionModel {
            return TransactionModel(
                id = entityId,
                amount = amount,
                description = description,
                category = category,
                type = type,
                date = DateTimeUtils.timestampToDate(timestamp)
            )
        }
        
        fun fromEntitySimple(entityId: Long, amount: Long, description: String, 
                            category: String, type: Type): TransactionModel {
            return TransactionModel(
                id = entityId,
                amount = amount,
                description = description,
                category = category,
                type = type,
                date = DateTimeUtils.getCurrentDate()
            )
        }
    }
}
