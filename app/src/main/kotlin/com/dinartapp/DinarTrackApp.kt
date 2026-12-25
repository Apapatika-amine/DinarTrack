package com.dinartapp

import android.app.Application
import com.dinartapp.data.AppDatabase

/**
 * Application entry point. Holds the single Room database instance so every
 * ViewModel can obtain the DAOs through [AppDatabase.getInstance].
 */
class DinarTrackApp : Application() {
    val database: AppDatabase by lazy { AppDatabase.getInstance(this) }
}
