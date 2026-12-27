package com.mesaya.app.data

import com.mesaya.app.domain.model.Reserva
import com.mesaya.app.domain.repository.ReservasRepository
import java.time.LocalDateTime

/**
 * Implementación del repositorio usando una lista en memoria.
 * Esta clase SÍ puede conocer detalles de Android si fuera necesario
 * (Room, SharedPreferences, Retrofit), pero el dominio nunca lo sabe.
 *
 * Se cargan tres reservas de ejemplo al inicio para que la app no arranque vacía.
 */
class ReservasRepositoryImpl : ReservasRepository {

    private val reservas = mutableListOf(
        Reserva(
            id = "1",
            nombre = "Ana Torres",
            fechaHora = LocalDateTime.now().plusHours(5),
            personas = 2
        ),
        Reserva(
            id = "2",
            nombre = "Luis Pérez",
            fechaHora = LocalDateTime.now().plusHours(1),  // menos de 2h → no cancelable
            personas = 4
        ),
        Reserva(
            id = "3",
            nombre = "María Gómez",
            fechaHora = LocalDateTime.now().plusHours(10),
            personas = 6
        )
    )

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
