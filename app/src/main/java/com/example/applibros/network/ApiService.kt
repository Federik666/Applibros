package com.example.applibros.network

import com.example.applibros.model.Libro
import com.example.applibros.model.RespuestaLibros
import retrofit2.http.DELETE
import retrofit2.http.Path
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT

interface ApiService {

    @GET("libros")
    suspend fun getLibros(): RespuestaLibros

    @POST("libros")
    suspend fun crearLibro(
        @Body libro: Libro
    ): Libro

    @DELETE("libros/{id}")
    suspend fun eliminarLibro(
        @Path("id") id: Int
    )

    @PUT("libros/{id}")
    suspend fun actualizarLibro(
        @Path("id") id: Int,
        @Body libro: Libro
    ): Libro
}