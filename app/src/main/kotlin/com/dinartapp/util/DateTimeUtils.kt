package com.dinartapp.util

import java.text.SimpleDateFormat
import java.util.*

object DateTimeUtils {
    private val dfDate = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
    private val dfDateTime = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())

    fun getCurrentDate(): Date = Date()

    fun getCurrentTimestamp(): Long = System.currentTimeMillis()

    fun dateToTimestamp(date: Date): Long = date.time

    fun timestampToDate(timestamp: Long): Date = Date(timestamp)

    fun dateToString(date: Date, format: String = Constants.Formats.DISPLAY_DATE): String {
        val sdf = SimpleDateFormat(format, Locale.getDefault())
        return sdf.format(date)
    }

    fun stringToDate(str: String, format: String = Constants.Formats.DATABASE_TIMESTAMP): Date? {
        return try {
            SimpleDateFormat(format, Locale.getDefault()).parse(str)
        } catch (e: Exception) {
            null
        }
    }

    fun getCurrentMonth(): Int = Calendar.getInstance().get(Calendar.MONTH) + 1

    fun getCurrentYear(): Int = Calendar.getInstance().get(Calendar.YEAR)

    fun getMonthName(month: Int): String {
        val calendar = Calendar.getInstance()
        calendar.set(Calendar.MONTH, month - 1)
        return SimpleDateFormat("MMMM", Locale.getDefault()).format(calendar.time)
    }

    fun isSameDay(date1: Date?, date2: Date?): Boolean {
        if (date1 == null || date2 == null) return false
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        return sdf.format(date1) == sdf.format(date2)
    }
}
