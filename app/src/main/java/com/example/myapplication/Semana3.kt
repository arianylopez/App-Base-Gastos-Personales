package com.example.myapplication

import android.util.Log

enum class Estados {
    COMPLETADO,
    SIN_COMPLETAR,
    EN_PROCESO,
    PENDIENTE,
    CANCELADO
}

data class Tareas ( // Clase siempre con parentesis porque establecemos parametros a un objeto
    val titulo: String,
    val descripcion: String,
    val estado: Estados
)

val listaTareas = listOf<Tareas>(
    Tareas(
        "Estudiar",
        "Repasar contenidos bases",
        Estados.SIN_COMPLETAR
    ),
    Tareas(
        "Subir tarea",
        "Entregar en plataforma la actividad",
        Estados.COMPLETADO
    ),
    Tareas(
        "Revisar Android Studio",
        "Practicar en casa",
        Estados.SIN_COMPLETAR
    )
)

fun modificarEstado(estado: Estados): String {
    return when(estado){
        Estados.SIN_COMPLETAR -> "Sin Completar"
        Estados.COMPLETADO -> "Completado"
        Estados.EN_PROCESO -> "En Proceso"
        Estados.PENDIENTE -> "Pendiente"
        Estados.CANCELADO -> "Cancelado"
    }
}

/* fun mostrarListado() {
    listaTareas.forEach { tarea -> println(tarea.titulo) }
} */

fun mostrarListado() {
    // USO DE LAMBDA
    listaTareas.forEach {
        val nombreEstado = modificarEstado(it.estado)
        println("${it.titulo} - ${nombreEstado}")
    }
}

// App Gastos Personales
// - Se debe crear la clase Movimientos
// - Se debe crear el enum class para los tipos de Movimientos
// - Se debe crear al menos 5 movimientos
// - Mostrar ingresos, egresos y montos (incluyendo una descripcion)
// Archivo llamar desde el mainActivity
// - DEBEN CONECTAR CON LO AVANZADO EN LA CLASE ANTERIOR
// MOSTRANDO EN PANTALLA ESA INFORMACION