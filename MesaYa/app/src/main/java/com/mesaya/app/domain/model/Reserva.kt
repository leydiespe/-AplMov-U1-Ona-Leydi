package com.mesaya.app.domain.model

import java.time.LocalDateTime

/**
 * Entidad principal del dominio.
 * No importa ninguna clase de Android — es Kotlin puro.
 *
 * @param id         Identificador único de la reserva
 * @param nombre     Nombre del cliente que reserva
 * @param fechaHora  Fecha y hora exacta de la reserva
 * @param personas   Número de personas en la mesa
 * @param cancelada  Indica si la reserva ya fue cancelada
 */
data class Reserva(
    val id: String,
    val nombre: String,
    val fechaHora: LocalDateTime,
    val personas: Int,
    val cancelada: Boolean = false
)
