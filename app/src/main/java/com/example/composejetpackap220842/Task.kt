package com.example.composejetpackap220842

/**
 * Representa una tarea individual en nuestra lista.
 * 
 * @param id Identificador único para cada tarea (importante para optimizar listas en Compose)
 * @param description El texto de la tarea
 * @param isCompleted Estado de la tarea
 */
data class Task(
    val id: Int,
    val description: String,
    var isCompleted: Boolean = false
)
