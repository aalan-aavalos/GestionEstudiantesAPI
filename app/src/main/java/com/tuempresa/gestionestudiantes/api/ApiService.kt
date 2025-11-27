package com.tuempresa.gestionestudiantes.api

import com.tuempresa.gestionestudiantes.model.Estudiante
import com.tuempresa.gestionestudiantes.model.EstudianteRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ApiService {
    @GET("estudiantes/")
    suspend fun getEstudiantes(): Response<List<Estudiante>>

    @GET("estudiantes/{id}")
    suspend fun getEstudiante(@Path("id") id: Int): Response<Estudiante>

    @POST("estudiantes/")
    suspend fun createEstudiante(@Body estudiante: EstudianteRequest): Response<Estudiante>

    @PUT("estudiantes/{id}")
    suspend fun updateEstudiante(
        @Path("id") id: Int,
        @Body estudiante: EstudianteRequest
    ): Response<Estudiante>

    @DELETE("estudiantes/{id}")
    suspend fun deleteEstudiante(@Path("id") id: Int): Response<Void>
}