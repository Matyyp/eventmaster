package com.example.myapplication.data.repository

import com.example.myapplication.data.entities.CategoriaEntity
import com.example.myapplication.data.entities.EventoEntity
import com.example.myapplication.data.remote.ApiService
import javax.inject.Inject

interface EventRepository {
    suspend fun obtenerTodasCategorias(): List<CategoriaEntity>
    suspend fun insertarCategoria(categoria: CategoriaEntity): Boolean
    suspend fun obtenerEventos(): List<EventoEntity>
    suspend fun obtenerEventosPorCategoria(catNombre: String): List<EventoEntity>
    suspend fun insertarEvento(evento: EventoEntity): Boolean
}

class EventRepositoryImpl @Inject constructor(
    private val api: ApiService
) : EventRepository {

    override suspend fun obtenerTodasCategorias(): List<CategoriaEntity> {
        val response = api.obtenerCategorias()
        return if (response.isSuccessful) response.body() ?: emptyList()
        else emptyList()
    }

    override suspend fun insertarCategoria(categoria: CategoriaEntity): Boolean {
        val response = api.crearCategoria(categoria)
        return response.isSuccessful
    }

    override suspend fun obtenerEventos(): List<EventoEntity> {
        val response = api.obtenerEventos()
        return if (response.isSuccessful) response.body() ?: emptyList()
        else emptyList()
    }

    override suspend fun obtenerEventosPorCategoria(catNombre: String): List<EventoEntity> {
        val todos = obtenerEventos()
        return todos.filter { it.categoriaNombre == catNombre }
    }

    override suspend fun insertarEvento(evento: EventoEntity): Boolean {
        val response = api.crearEvento(evento)
        return response.isSuccessful
    }
}