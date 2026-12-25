package com.dinartapp.util

import java.text.SimpleDateFormat

object Constants {
    // App Info
    const val APP_NAME = "DinarTrack"
    const val VERSION_CODE = 1
    const val VERSION_NAME = "1.0.0"

    // Currency
    const val DEFAULT_CURRENCY = "DZD"
    const val CURRENCY_SYMBOL = "DA"

    // Database names
    const val DB_NAME = "dinartrack.db"
    const val DATASTORE_NAME = "user_settings"
    const val DATASTORE_FILE = "user_settings.json"

    // Backup filenames
    const val EXPORT_FILE_NAME = "dinartrack_backup_"
    const val DATE_FORMAT = "yyyyMMdd_HHmmss"

    // UI Constants
    const val SPACING_4 = 4
    const val SPACING_8 = 8
    const val SPACING_12 = 12
    const val SPACING_16 = 16
    const val SPACING_24 = 24
    const val SPACING_32 = 32
    const val RADIUS_SMALL = 8f
    const val RADIUS_MEDIUM = 12f
    const val RADIUS_LARGE = 16f
    const val RADIUS_XLARGE = 24f
    const val RADIUS_FULL = 999f

    // Date format constants
    object Formats {
        const val DISPLAY_DATE = "dd/MM/yyyy"
        const val DISPLAY_DATETIME = "dd/MM/yyyy HH:mm"
        const val DATABASE_TIMESTAMP = "yyyy-MM-dd"
        const val EXPORT_TIMESTAMP = "yyyyMMdd_HHmmss"
    }

    // Category types for income and expenses
    object Categories {
        // Income categories
        val INCOME_CATEGORIES = listOf("Salary", "Freelance", "Investments", "Gifts", "Other")

        // Expense categories
        val EXPENSE_CATEGORIES = listOf(
            "Food", "Transportation", "Shopping", "Entertainment",
            "Healthcare", "Utilities", "Education", "Housing", "Other"
        )

        val ALL = INCOME_CATEGORIES + EXPENSE_CATEGORIES
    }
}
