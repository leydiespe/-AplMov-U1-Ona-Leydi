package com.mesaya.app.domain.usecase

import com.mesaya.app.domain.model.Reserva
import com.mesaya.app.domain.repository.ReservasRepository

/**
 * Caso de uso: Obtener la lista de reservas activas (no canceladas).
 * No importa ninguna clase de Android — es Kotlin puro.
 */
class ObtenerReservas(private val repository: ReservasRepository) {

    operator fun invoke(): List<Reserva> {
        return repository.obtenerReservas().filter { !it.cancelada }
    }
}
