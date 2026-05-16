package com.mahila.shakti

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.mahila.shakti.ui.navigation.MahilaNavHost
import com.mahila.shakti.ui.theme.MahilaShaktiTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MahilaShaktiTheme {
                MahilaNavHost()
            }
        }
    }
}
