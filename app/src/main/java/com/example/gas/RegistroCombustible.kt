package com.example.gas

data class RegistroCombustible(
    val tipo: String,
    val precio: Double,
    val fecha: String,
    val nota: String = ""
)