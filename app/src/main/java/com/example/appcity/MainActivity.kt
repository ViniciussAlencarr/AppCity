package com.example.appcity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import com.example.appcity.ui.navigation.AppNavigation
import com.example.appcity.ui.theme.AppCityTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppCityTheme {
                // Removido o Scaffold daqui para ser gerenciado dentro do AppNavigation
                val windowSize = calculateWindowSizeClass(this)
                AppNavigation(
                    windowSize = windowSize.widthSizeClass
                )
            }
        }
    }
}
