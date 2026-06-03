package com.example.myapplication.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.entities.CategoriaEntity
import com.example.myapplication.data.entities.EventoEntity
import com.example.myapplication.data.repository.EventRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EventViewModel @Inject constructor(
    private val repository: EventRepository
) : ViewModel() {

    private val _categorias = MutableStateFlow<List<CategoriaEntity>>(emptyList())
    val categorias: StateFlow<List<CategoriaEntity>> = _categorias

    private val _eventos = MutableStateFlow<List<EventoEntity>>(emptyList())
    val eventos: StateFlow<List<EventoEntity>> = _eventos

    var nombreCategoria by mutableStateOf("")
    var tituloEvento by mutableStateOf("")
    var descEvento by mutableStateOf("")

    init {
        cargarCategorias()
        cargarEventos()
    }

    fun cargarCategorias() {
        viewModelScope.launch {
            _categorias.value = repository.obtenerTodasCategorias()
        }
    }

    fun cargarEventos() {
        viewModelScope.launch {
            _eventos.value = repository.obtenerEventos()
        }
    }

    fun addCategoria() {
        if (nombreCategoria.isNotEmpty()) {
            viewModelScope.launch {
                repository.insertarCategoria(CategoriaEntity(nombreCategoria))
                nombreCategoria = ""
                cargarCategorias()
            }
        }
    }

    fun addEvento(catSeleccionada: String) {
        if (tituloEvento.isNotEmpty() && descEvento.isNotEmpty()) {
            viewModelScope.launch {
                repository.insertarEvento(
                    EventoEntity(
                        titulo = tituloEvento,
                        descripcion = descEvento,
                        categoriaNombre = catSeleccionada
                    )
                )
                tituloEvento = ""
                descEvento = ""
                cargarEventos()
            }
        }
    }

    fun getEventosPorCategoria(catNombre: String): List<EventoEntity> {
        return _eventos.value.filter { it.categoriaNombre == catNombre }
    }
}