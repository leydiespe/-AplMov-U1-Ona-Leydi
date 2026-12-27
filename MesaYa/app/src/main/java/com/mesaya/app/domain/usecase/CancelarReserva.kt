package com.mesaya.app.domain.usecase

import com.mesaya.app.domain.repository.ReservasRepository
import java.time.LocalDateTime
import java.time.temporal.ChronoUnit

/**
 * Caso de uso: Cancelar una reserva.
 *
 * REGLA DE NEGOCIO (pedida por la tarea):
 * Solo se puede cancelar si faltan MÁS DE DOS HORAS para la reserva.
 *
 * No importa ninguna clase de Android — es Kotlin puro.
 */
class CancelarReserva(private val repository: ReservasRepository) {

    /**
     * @param id      ID de la reserva a cancelar
     * @param ahora   Momento actual (inyectado para facilitar pruebas unitarias)
     * @return        true si se canceló, false si no cumple la regla o no existe
     */
    operator fun invoke(id: String, ahora: LocalDateTime = LocalDateTime.now()): Result {
        val reservas = repository.obtenerReservas()
        val reserva = reservas.find { it.id == id }
            ?: return Result.NoEncontrada

        if (reserva.cancelada) return Result.YaCancelada

        val horasRestantes = ChronoUnit.HOURS.between(ahora, reserva.fechaHora)
        if (horasRestantes <= 2) return Result.FueraDeTiempo

        repository.cancelarReserva(id)
        return Result.Exitoso
    }

    sealed class Result {
        object Exitoso       : Result()
        object NoEncontrada  : Result()
        object YaCancelada   : Result()
        object FueraDeTiempo : Result()  // faltan 2 horas o menos
    }
}
