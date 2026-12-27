package com.mesaya.app

import com.mesaya.app.domain.model.Reserva
import com.mesaya.app.domain.repository.ReservasRepository

/**
 * Repositorio falso (fake) para pruebas unitarias.
 * No usa Android, Room ni red — solo una lista en memoria controlada por los tests.
 */
class FakeReservasRepository : ReservasRepository {

    private val reservas = mutableListOf<Reserva>()

    fun agregarDirecto(reserva: Reserva) = reservas.add(reserva)

    override fun obtenerReservas(): List<Reserva> = reservas.toList()

    override fun agregarReserva(reserva: Reserva) {
        reservas.add(reserva)
    }

    override fun cancelarReserva(id: String): Boolean {
        val index = reservas.indexOfFirst { it.id == id }
        if (index == -1) return false
        reservas[index] = reservas[index].copy(cancelada = true)
        return true
    }
}
