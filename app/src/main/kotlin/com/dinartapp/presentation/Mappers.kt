package com.dinartapp.presentation

import com.dinartapp.data.TransactionEntity
import com.dinartapp.domain.TransactionModel
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

/** Maps a database row to the domain model used by the calculation use cases. */
internal fun TransactionEntity.toDomain(): TransactionModel = TransactionModel(
    id = id,
    amount = amount,
    description = description,
    category = category,
    type = if (type == 0) TransactionModel.Type.INCOME else TransactionModel.Type.EXPENSE,
    date = Date(this.date)
)

/** Formats an amount stored in minor units (cents) as a DZD string. */
internal fun formatMoney(minorUnits: Long): String =
    String.format(Locale.US, "%,.2f DZD", minorUnits / 100.0)

/** Formats a millisecond timestamp for display in lists. */
internal fun formatDate(timestamp: Long): String =
    SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date(timestamp))

/** True when [timestamp] falls inside the given month (1-12) and year. */
internal fun isInMonth(timestamp: Long, month: Int, year: Int): Boolean {
    val cal = Calendar.getInstance().apply { timeInMillis = timestamp }
    return cal.get(Calendar.MONTH) + 1 == month && cal.get(Calendar.YEAR) == year
}
