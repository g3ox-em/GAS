package com.example.gas

import android.content.Context
import java.io.File

object ArchivoHelper {
    private const val NOMBRE = "GAS.txt"
    private const val SEPARADOR = "|"

    fun guardarRegistro(context: Context, registro: RegistroCombustible) {
        val archivo = File(context.filesDir, NOMBRE)
        val linea =
            "${registro.tipo}$SEPARADOR${registro.precio}$SEPARADOR${registro.fecha}$SEPARADOR${registro.nota}\n"
        archivo.appendText(linea)
    }

    fun leerRegistros(context: Context): List<RegistroCombustible> {
        val archivo = File(context.filesDir, NOMBRE)
        if (!archivo.exists()) return emptyList()

        val registros = mutableListOf<RegistroCombustible>()
        archivo.forEachLine { linea ->
            val partes = linea.split(SEPARADOR)
            if (partes.size >= 3) {
                registros.add(
                    RegistroCombustible(
                        tipo = partes[0],
                        precio = partes[1].toDoubleOrNull() ?: 0.0,
                        fecha = partes[2],
                        nota = if (partes.size > 3) partes[3] else ""
                    )
                )
            }
        }
        return registros.reversed()
    }

    fun ultimoPrecio(context: Context, tipo: String): RegistroCombustible? {
        return leerRegistros(context).firstOrNull { it.tipo == tipo }
    }

}