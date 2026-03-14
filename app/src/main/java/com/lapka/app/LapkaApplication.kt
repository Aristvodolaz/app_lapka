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
        // Log full stack trace for any uncaught exception (e.g. NPE) so you can copy from Logcat
        @Suppress("DEPRECATION")
        val defaultHandler = Thread.getDefaultUncaughtExceptionHandler()
        Thread.setDefaultUncaughtExceptionHandler { thread, throwable ->
            val sw = StringWriter()
            throwable.printStackTrace(PrintWriter(sw))
            Log.e("LapkaNPE", "Uncaught on ${thread.name}: ${throwable.message}", throwable)
            Log.e("LapkaNPE", "Full trace:\n${sw}")
            defaultHandler?.uncaughtException(thread, throwable)
        }
    }
}
