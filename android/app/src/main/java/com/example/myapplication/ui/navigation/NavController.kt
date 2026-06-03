package com.example.myapplication.ui.navigation

import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.myapplication.ui.viewmodel.EventViewModel
import com.example.myapplication.ui.components.FormCategoriaScreen
import com.example.myapplication.ui.components.FormEventoScreen
import com.example.myapplication.ui.screens.DetalleScreen
import com.example.myapplication.ui.screens.EventosPorCategoriaScreen
import com.example.myapplication.ui.screens.HomeScreen
import kotlinx.serialization.Serializable

@Serializable
object Home

@Serializable
object FormCategoria

@Serializable
object FormEvento

@Serializable
data class EventosCategoria(val nombreCategoria: String)

@Serializable
data class DetalleEvento(val titulo: String, val descripcion: String, val categoria: String)

@SuppressLint("ViewModelConstructorInComposable")
@Composable
fun Navigation() {
    val navController = rememberNavController()
    val viewModel: EventViewModel = hiltViewModel()

    NavHost(navController = navController, startDestination = Home) {
        composable<Home> {
            HomeScreen(viewModel = viewModel, navController = navController)
        }
        composable<FormCategoria> {
            FormCategoriaScreen(viewModel = viewModel, navController = navController)
        }
        composable<FormEvento> {
            FormEventoScreen(viewModel = viewModel, navController = navController)
        }
        composable<EventosCategoria> { backStackEntry ->
            val route: EventosCategoria = backStackEntry.toRoute()
            EventosPorCategoriaScreen(
                categoria = route.nombreCategoria,
                viewModel = viewModel,
                navController = navController
            )
        }
        composable<DetalleEvento> { backStackEntry ->
            val route: DetalleEvento = backStackEntry.toRoute()
            DetalleScreen(
                titulo = route.titulo,
                descripcion = route.descripcion,
                categoria = route.categoria,
                navController = navController
            )
        }
    }
}
