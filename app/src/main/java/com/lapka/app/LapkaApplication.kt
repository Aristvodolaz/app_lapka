package com.lapka.app

import android.app.Application
import android.util.Log
import dagger.hilt.android.HiltAndroidApp
import java.io.PrintWriter
import java.io.StringWriter

@HiltAndroidApp
class LapkaApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        @Suppress("DEPRECATION")
        val defaultHandler = Thread.getDefaultUncaughtExceptionHandler()
        Thread.setDefaultUncaughtExceptionHandler { thread, throwable ->
            val sw = StringWriter()
            throwable.printStackTrace(PrintWriter(sw))
            defaultHandler?.uncaughtException(thread, throwable)
        }
    }
}
