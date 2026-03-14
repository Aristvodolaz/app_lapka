package com.lapka.app

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.lapka.core.ui.theme.LapkaTheme
import dagger.hilt.android.AndroidEntryPoint
import java.io.PrintWriter
import java.io.StringWriter

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        try {
            super.onCreate(savedInstanceState)
            enableEdgeToEdge()
            setContent {
                LapkaTheme {
                    val navController = rememberNavController()
                    LapkaNavHost(navController = navController)
                }
            }
        } catch (e: Throwable) {
            val sw = StringWriter()
            e.printStackTrace(PrintWriter(sw))
            Log.e("LapkaNPE", "MainActivity.onCreate crash: ${e.javaClass.simpleName} - ${e.message}", e)
            Log.e("LapkaNPE", "Full stack:\n${sw}")
            throw e
        }
    }
}
