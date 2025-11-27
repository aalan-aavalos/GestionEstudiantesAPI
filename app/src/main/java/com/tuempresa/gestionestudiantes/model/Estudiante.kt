package com.tuempresa.gestionestudiantes.model

import com.google.gson.annotations.SerializedName
import java.util.Date

data class Estudiante(
    @SerializedName("id")
    val id: Int = 0,

    @SerializedName("nombre")
    val nombre: String,

    @SerializedName("edad")
    val edad: Int,

    @SerializedName("carrera")
    val carrera: String,

    @SerializedName("promedio")
    val promedio: Double,

    @SerializedName("fecha_registro")
    val fechaRegistro: String = ""
)

data class EstudianteRequest(
    val nombre: String,
    val edad: Int,
    val carrera: String,
    val promedio: Double
)