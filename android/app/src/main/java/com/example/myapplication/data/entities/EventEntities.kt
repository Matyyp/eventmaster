package com.example.myapplication.data.entities

import com.google.gson.annotations.SerializedName

data class CategoriaEntity(
    val nombre: String
)

data class EventoEntity(
    val id: Int = 0,
    val titulo: String,
    val descripcion: String,
    @SerializedName("categoria_nombre") val categoriaNombre: String,
    val prioridad: String = "Media",
    val completada: Boolean = false
)