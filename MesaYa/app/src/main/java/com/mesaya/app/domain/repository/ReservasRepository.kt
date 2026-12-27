package com.mesaya.app.domain.repository

import com.mesaya.app.domain.model.Reserva

/**
 * Contrato del repositorio definido en el dominio.
 * La capa de datos implementa esta interfaz.
 * El dominio nunca sabe cómo se guardan los datos (memoria, Room, API).
 */
interface ReservasRepository {
    fun obtenerReservas(): List<Reserva>
    fun agregarReserva(reserva: Reserva)
    fun cancelarReserva(id: String): Boolean
}
