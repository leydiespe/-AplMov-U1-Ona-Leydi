package com.mesaya.app.domain.usecase

import com.mesaya.app.domain.model.Reserva
import com.mesaya.app.domain.repository.ReservasRepository
import java.time.LocalDateTime
import java.util.UUID

/**
 * Caso de uso: Crear una nueva reserva.
 * Genera el ID automáticamente con UUID.
 * No importa ninguna clase de Android — es Kotlin puro.
 */
class CrearReserva(private val repository: ReservasRepository) {

    operator fun invoke(nombre: String, fechaHora: LocalDateTime, personas: Int) {
        val nuevaReserva = Reserva(
            id = UUID.randomUUID().toString(),
            nombre = nombre,
            fechaHora = fechaHora,
            personas = personas
        )
        repository.agregarReserva(nuevaReserva)
    }
}
