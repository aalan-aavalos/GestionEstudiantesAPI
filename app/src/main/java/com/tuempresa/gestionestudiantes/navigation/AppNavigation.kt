package com.tuempresa.gestionestudiantes.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.tuempresa.gestionestudiantes.ui.screens.AgregarEstudianteScreen
import com.tuempresa.gestionestudiantes.ui.screens.EditarEstudianteScreen
import com.tuempresa.gestionestudiantes.ui.screens.ListaEstudiantesScreen
import com.tuempresa.gestionestudiantes.viewmodel.EstudianteViewModel

@Composable
fun AppNavigation(viewModel: EstudianteViewModel) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AppScreens.ListaEstudiantes.route
    ) {
        composable(AppScreens.ListaEstudiantes.route) {
            ListaEstudiantesScreen(
                navController = navController,
                viewModel = viewModel
            )
        }

        composable(AppScreens.AgregarEstudiante.route) {
            AgregarEstudianteScreen(
                navController = navController,
                viewModel = viewModel
            )
        }

        composable(
            route = AppScreens.EditarEstudiante.route,
            arguments = listOf(navArgument("estudianteId") { type = NavType.IntType })
        ) { backStackEntry ->
            val estudianteId = backStackEntry.arguments?.getInt("estudianteId") ?: 0
            EditarEstudianteScreen(
                navController = navController,
                viewModel = viewModel,
                estudianteId = estudianteId
            )
        }
    }
}