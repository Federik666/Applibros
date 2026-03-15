package com.example.applibros.model

data class RespuestaLibros(
    val success: Boolean,
    val data: List<Libro>
)