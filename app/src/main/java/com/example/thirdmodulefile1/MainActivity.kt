package com.example.thirdmodulefile1

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import com.example.thirdmodulefile1.ui.AdaptiveApp
import com.example.thirdmodulefile1.ui.theme.ThirdModuleFile1Theme

class MainActivity : ComponentActivity() {

    companion object {
        private const val TAG = "MainActivityLifecycle"
    }

    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate() вызван")

        enableEdgeToEdge()
        setContent {
            ThirdModuleFile1Theme {
                val windowSizeClass = calculateWindowSizeClass(this@MainActivity)
                AdaptiveApp(windowWidthSizeClass = windowSizeClass.widthSizeClass)
            }
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart() вызван")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume() вызван")
    }

    override fun onPause() {
        Log.d(TAG, "onPause() вызван")
        super.onPause()
    }

    override fun onStop() {
        Log.d(TAG, "onStop() вызван")
        super.onStop()
    }

    override fun onDestroy() {
        Log.d(TAG, "onDestroy() вызван")
        super.onDestroy()
    }
}
