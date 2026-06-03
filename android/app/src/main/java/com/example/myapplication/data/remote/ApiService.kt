package com.example.myapplication.data.remote

import com.example.myapplication.data.entities.CategoriaEntity
import com.example.myapplication.data.entities.EventoEntity
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    // Categorías
    @GET("categorias")
    suspend fun obtenerCategorias(): Response<List<CategoriaEntity>>

    @POST("categorias")
    suspend fun crearCategoria(@Body categoria: CategoriaEntity): Response<CategoriaEntity>

    @DELETE("categorias/{nombre}")
    suspend fun eliminarCategoria(@Path("nombre") nombre: String): Response<Unit>

    // Eventos
    @GET("eventos")
    suspend fun obtenerEventos(): Response<List<EventoEntity>>

    @POST("eventos")
    suspend fun crearEvento(@Body evento: EventoEntity): Response<EventoEntity>

    @GET("eventos/{id}")
    suspend fun obtenerEvento(@Path("id") id: Int): Response<EventoEntity>

    @DELETE("eventos/{id}")
    suspend fun eliminarEvento(@Path("id") id: Int): Response<Unit>
}