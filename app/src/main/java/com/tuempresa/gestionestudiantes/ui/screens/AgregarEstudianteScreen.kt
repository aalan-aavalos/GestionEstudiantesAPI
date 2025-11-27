package com.tuempresa.gestionestudiantes.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.tuempresa.gestionestudiantes.model.EstudianteRequest
import com.tuempresa.gestionestudiantes.viewmodel.EstudianteViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AgregarEstudianteScreen(
    navController: NavController,
    viewModel: EstudianteViewModel
) {
    var nombre by remember { mutableStateOf("") }
    var edad by remember { mutableStateOf("") }
    var carrera by remember { mutableStateOf("") }
    var promedio by remember { mutableStateOf("") }

    val isLoading by viewModel.isLoading.collectAsState()
    val errorMessage by viewModel.errorMessage.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.clearError()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Agregar Estudiante") },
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
                val estudianteRequest = EstudianteRequest(
                    nombre = nombre,
                    edad = edad.toIntOrNull() ?: 0,
                    carrera = carrera,
                    promedio = promedio.toDoubleOrNull() ?: 0.0
                )
                viewModel.crearEstudiante(estudianteRequest) {
                    navController.popBackStack()
                }
            },
            submitText = "Agregar Estudiante"
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormularioEstudiante(
    modifier: Modifier = Modifier,
    nombre: String,
    onNombreChange: (String) -> Unit,
    edad: String,
    onEdadChange: (String) -> Unit,
    carrera: String,
    onCarreraChange: (String) -> Unit,
    promedio: String,
    onPromedioChange: (String) -> Unit,
    isLoading: Boolean,
    errorMessage: String?,
    onClearError: () -> Unit,
    onSubmit: () -> Unit,
    submitText: String
) {
    Box(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            // Mostrar mensaje de error
            errorMessage?.let { message ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer
                    )
                ) {
                    Text(
                        text = message,
                        modifier = Modifier.padding(16.dp),
                        color = MaterialTheme.colorScheme.onErrorContainer
                    )
                }
            }

            OutlinedTextField(
                value = nombre,
                onValueChange = {
                    onNombreChange(it)
                    if (errorMessage != null) onClearError()
                },
                label = { Text("Nombre completo *") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                isError = nombre.isBlank()
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = edad,
                onValueChange = {
                    if (it.all { char -> char.isDigit() }) {
                        onEdadChange(it)
                        if (errorMessage != null) onClearError()
                    }
                },
                label = { Text("Edad *") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                isError = edad.toIntOrNull() == null || (edad.toIntOrNull() ?: 0) < 15 || (edad.toIntOrNull() ?: 0) > 100
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = carrera,
                onValueChange = {
                    onCarreraChange(it)
                    if (errorMessage != null) onClearError()
                },
                label = { Text("Carrera *") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                isError = carrera.isBlank()
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = promedio,
                onValueChange = {
                    if (it.isEmpty() || it.toDoubleOrNull() != null) {
                        onPromedioChange(it)
                        if (errorMessage != null) onClearError()
                    }
                },
                label = { Text("Promedio *") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                isError = promedio.toDoubleOrNull() == null || (promedio.toDoubleOrNull() ?: 0.0) < 0 || (promedio.toDoubleOrNull() ?: 0.0) > 100
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = onSubmit,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                enabled = !isLoading && nombre.isNotBlank() && edad.isNotBlank() &&
                        carrera.isNotBlank() && promedio.isNotBlank() &&
                        edad.toIntOrNull()?.let { it in 15..100 } == true &&
                        promedio.toDoubleOrNull()?.let { it in 0.0..100.0 } == true
            ) {
                if (isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.height(20.dp),
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                } else {
                    Text(submitText)
                }
            }
        }
    }
}