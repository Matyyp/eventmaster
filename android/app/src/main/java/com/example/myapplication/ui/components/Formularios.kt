package com.example.myapplication.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.myapplication.ui.theme.AzulClaroFondo
import com.example.myapplication.ui.theme.AzulOscuroBotones
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.myapplication.ui.viewmodel.EventViewModel

@Composable
fun FormCategoriaScreen(
    viewModel: EventViewModel = hiltViewModel(),
    navController: NavHostController
) {
    FormScaffold(
        titulo = "Nueva categoría",
        subtitulo = "Organiza tus eventos",
        icono = Icons.AutoMirrored.Filled.List,
        iconoColor = AzulClaroFondo,
        iconoColorContenido = AzulOscuroBotones,
        navController = navController
    ) {
        CampoTexto(
            label = "Nombre de la categoría",
            value = viewModel.nombreCategoria,
            onChange = { viewModel.nombreCategoria = it }
        )

        BotonesFormulario(
            onGuardar = {
                viewModel.addCategoria()
                navController.popBackStack()
            },
            onCancelar = { navController.popBackStack() },
            textoGuardar = "Guardar Categoría"
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormEventoScreen(
    viewModel: EventViewModel = hiltViewModel(),
    navController: NavHostController
) {
    var expanded by remember { mutableStateOf(false) }
    val listaCategorias by viewModel.categorias.collectAsStateWithLifecycle()

    var categoriaSeleccionada by remember {
        mutableStateOf("")
    }

    LaunchedEffect(listaCategorias) {
        if (categoriaSeleccionada.isEmpty() && listaCategorias.isNotEmpty()) {
            categoriaSeleccionada = listaCategorias[0].nombre
        }
    }

    FormScaffold(
        titulo = "Nuevo evento",
        subtitulo = "Completa los detalles",
        icono = Icons.Default.CalendarMonth,
        iconoColor = AzulClaroFondo,
        iconoColorContenido = AzulOscuroBotones,
        navController = navController
    ) {
        CampoTexto(
            label = "Título del evento",
            value = viewModel.tituloEvento,
            onChange = { viewModel.tituloEvento = it })
        Spacer(Modifier.height(20.dp))
        CampoTexto(
            label = "Descripción",
            value = viewModel.descEvento,
            onChange = { viewModel.descEvento = it },
            modifier = Modifier.height(120.dp),
            singleLine = false
        )
        Spacer(Modifier.height(20.dp))

        Text(
            "Selecciona Categoría",
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            color = AzulOscuroBotones
        )
        Spacer(Modifier.height(8.dp))

        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded },
            modifier = Modifier.fillMaxWidth()
        ) {
            OutlinedTextField(
                value = categoriaSeleccionada,
                onValueChange = {},
                readOnly = true,
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                modifier = Modifier.menuAnchor(MenuAnchorType.PrimaryNotEditable).fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = AzulOscuroBotones,
                    unfocusedBorderColor = Color(0xFFE0E6F9)
                )
            )
            ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                listaCategorias.forEach { cat ->
                    DropdownMenuItem(
                        text = { Text(cat.nombre) },
                        onClick = {
                            categoriaSeleccionada = cat.nombre
                            expanded = false
                        }
                    )
                }
            }
        }

        BotonesFormulario(
            onGuardar = {
                viewModel.addEvento(categoriaSeleccionada)
                navController.popBackStack()
            },
            onCancelar = { navController.popBackStack() },
            textoGuardar = "Crear Evento"
        )
    }
}
