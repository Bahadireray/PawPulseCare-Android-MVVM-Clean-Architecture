package com.example.pawpulsecare.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.pawpulsecare.app.navigation.PawPulseNavGraph
import com.example.pawpulsecare.core.ui.theme.PawPulseCareTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PawPulseCareTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    PawPulseNavGraph()
                }
            }
        }
    }
}
