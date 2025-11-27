package com.tuempresa.gestionestudiantes.ui.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.tuempresa.gestionestudiantes.viewmodel.EstudianteViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditarEstudianteScreen(
    navController: NavController,
    viewModel: EstudianteViewModel,
    estudianteId: Int
) {
    var nombre by remember { mutableStateOf("") }
    var edad by remember { mutableStateOf("") }
    var carrera by remember { mutableStateOf("") }
    var promedio by remember { mutableStateOf("") }

    val estudiantes by viewModel.estudiantes.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val errorMessage by viewModel.errorMessage.collectAsState()

    // Cargar datos del estudiante cuando se inicia la pantalla
    LaunchedEffect(estudiantes) {
        val estudiante = estudiantes.find { it.id == estudianteId }
        estudiante?.let {
            nombre = it.nombre
            edad = it.edad.toString()
            carrera = it.carrera
            promedio = it.promedio.toString()
        }
        viewModel.clearError()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Editar Estudiante") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Regresar")
                    }
                }
            )
        }
    ) { paddingValues ->
        FormularioEstudiante(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            nombre = nombre,
            onNombreChange = { nombre = it },
            edad = edad,
            onEdadChange = { edad = it },
            carrera = carrera,
            onCarreraChange = { carrera = it },
            promedio = promedio,
            onPromedioChange = { promedio = it },
            isLoading = isLoading,
            errorMessage = errorMessage,
            onClearError = { viewModel.clearError() },
            onSubmit = {
                val estudianteRequest = com.tuempresa.gestionestudiantes.model.EstudianteRequest(
                    nombre = nombre,
                    edad = edad.toIntOrNull() ?: 0,
                    carrera = carrera,
                    promedio = promedio.toDoubleOrNull() ?: 0.0
                )
                viewModel.actualizarEstudiante(estudianteId, estudianteRequest) {
                    navController.popBackStack()
                }
            },
            submitText = "Actualizar Estudiante"
        )
    }
}