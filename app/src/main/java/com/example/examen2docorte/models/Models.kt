package com.example.examen2docorte.models

data class Puesto(
    val id: String = "",
    val nombre: String = "",
    val descripcion: String = "",
    val departamento: String = ""
)

data class Empleado(
    val id: String = "",
    val nombre: String = "",
    val apellido: String = "",
    val email: String = "",
    val puestoId: String = "",
    // Campo transitorio: se resuelve en el repositorio, NO se guarda en Firestore
    @Transient val puesto: Puesto? = null
)
