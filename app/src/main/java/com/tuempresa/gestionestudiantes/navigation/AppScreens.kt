package com.tuempresa.gestionestudiantes.navigation

sealed class AppScreens(val route: String) {
    object ListaEstudiantes : AppScreens("lista_estudiantes")
    object AgregarEstudiante : AppScreens("agregar_estudiante")
    object EditarEstudiante : AppScreens("editar_estudiante/{estudianteId}") {
        fun createRoute(estudianteId: Int) = "editar_estudiante/$estudianteId"
    }
}