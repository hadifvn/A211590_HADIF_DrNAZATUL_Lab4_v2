package com.example.a211590_hadif_drnazatul_lab4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.a211590_hadif_drnazatul_lab4.screen.AppNavigation
import com.example.a211590_hadif_drnazatul_lab4.screen.Lab4ViewModel
import com.example.a211590_hadif_drnazatul_lab4.ui.theme.Lab4Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab4Theme {
                val viewModel: Lab4ViewModel = viewModel()
                AppNavigation(viewModel)
            }
        }
    }
}