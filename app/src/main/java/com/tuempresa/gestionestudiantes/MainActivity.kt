package com.tuempresa.gestionestudiantes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.tuempresa.gestionestudiantes.navigation.AppNavigation
import com.tuempresa.gestionestudiantes.ui.theme.GestionEstudiantesTheme
import com.tuempresa.gestionestudiantes.viewmodel.EstudianteViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GestionEstudiantesTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val viewModel = EstudianteViewModel()
                    AppNavigation(viewModel = viewModel)
                }
            }
        }
    }
}