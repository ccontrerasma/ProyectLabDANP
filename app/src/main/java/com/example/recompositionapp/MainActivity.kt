package com.example.recompositionapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.recompositionapp.navigation.AppNavigation
import com.example.recompositionapp.screens.HomeScreen
import com.example.recompositionapp.ui.theme.RecompositionAppTheme


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            RecompositionAppTheme {
                AppNavigation()
            }
        }
    }
}